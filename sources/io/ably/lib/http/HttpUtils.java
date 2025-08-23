package io.ably.lib.http;

import com.google.gson.AbstractC19433k;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.Param;
import io.ably.lib.util.Serialisation;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class HttpUtils {
    private static final String HEX = "0123456789ABCDEF";
    public static Map<String, String> mimeTypes;

    public static class ByteArrayRequestBody implements HttpCore.RequestBody {
        private final byte[] bytes;
        private final String contentType;

        public ByteArrayRequestBody(byte[] bArr, String str) {
            this.bytes = bArr;
            this.contentType = str;
        }

        @Override // io.ably.lib.http.HttpCore.RequestBody
        public String getContentType() {
            return this.contentType;
        }

        @Override // io.ably.lib.http.HttpCore.RequestBody
        public byte[] getEncoded() {
            return this.bytes;
        }
    }

    public static class FormRequestBody implements HttpCore.RequestBody {
        private Param[] formData;

        public FormRequestBody(Param[] paramArr) {
            this.formData = paramArr;
        }

        @Override // io.ably.lib.http.HttpCore.RequestBody
        public String getContentType() {
            return HttpConstants.ContentTypes.FORM_ENCODING;
        }

        @Override // io.ably.lib.http.HttpCore.RequestBody
        public byte[] getEncoded() {
            try {
                StringBuilder sb4 = new StringBuilder();
                for (int i14 = 0; i14 < this.formData.length; i14++) {
                    if (i14 != 0) {
                        sb4.append('&');
                    }
                    sb4.append(URLEncoder.encode(this.formData[i14].key, "UTF-8"));
                    sb4.append('=');
                    sb4.append(URLEncoder.encode(this.formData[i14].value, "UTF-8"));
                }
                return sb4.toString().getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                return new byte[0];
            }
        }
    }

    public static class JsonRequestBody implements HttpCore.RequestBody {
        private byte[] bytes;
        private final String jsonText;

        public JsonRequestBody(String str) {
            this.jsonText = str;
        }

        @Override // io.ably.lib.http.HttpCore.RequestBody
        public String getContentType() {
            return HttpConstants.ContentTypes.JSON;
        }

        @Override // io.ably.lib.http.HttpCore.RequestBody
        public byte[] getEncoded() {
            byte[] bArr = this.bytes;
            if (bArr != null) {
                return bArr;
            }
            byte[] bytes = this.jsonText.getBytes(Charset.forName("UTF-8"));
            this.bytes = bytes;
            return bytes;
        }

        public JsonRequestBody(Object obj) {
            this(Serialisation.gson.m53917x(obj));
        }
    }

    static {
        HashMap map = new HashMap();
        mimeTypes = map;
        map.put(TypeaheadConstants.RESPONSE_FORMAT, HttpConstants.ContentTypes.JSON);
        mimeTypes.put("xml", "application/xml");
        mimeTypes.put("html", "text/html");
        mimeTypes.put("msgpack", "application/x-msgpack");
    }

    private static void appendParams(StringBuilder sb4, Param[] paramArr) {
        if (paramArr == null || paramArr.length <= 0) {
            return;
        }
        sb4.append('?');
        sb4.append(paramArr[0].key);
        sb4.append('=');
        sb4.append(paramArr[0].value);
        for (int i14 = 1; i14 < paramArr.length; i14++) {
            sb4.append('&');
            sb4.append(paramArr[i14].key);
            sb4.append('=');
            sb4.append(paramArr[i14].value);
        }
    }

    public static URL buildURL(String str, String str2, int i14, String str3, Param[] paramArr) {
        StringBuilder sb4 = new StringBuilder(str);
        sb4.append(str2);
        sb4.append(':');
        sb4.append(i14);
        sb4.append(str3);
        appendParams(sb4, paramArr);
        try {
            return new URL(sb4.toString());
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public static Map<String, Param> decodeParams(String str) throws UnsupportedEncodingException {
        HashMap map = new HashMap();
        try {
            for (String str2 : str.split("&")) {
                int iIndexOf = str2.indexOf(61);
                String strDecode = URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8");
                map.put(strDecode, new Param(strDecode, URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8")));
            }
        } catch (UnsupportedEncodingException unused) {
        }
        return map;
    }

    public static Param[] defaultAcceptHeaders(boolean z14) {
        return z14 ? new Param[]{new Param(HttpConstants.Headers.ACCEPT, "application/x-msgpack,application/json")} : new Param[]{new Param(HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON)};
    }

    public static String encodeParams(String str, Param[] paramArr) {
        StringBuilder sb4 = new StringBuilder(str);
        if (paramArr != null && paramArr.length > 0) {
            int length = paramArr.length;
            boolean z14 = true;
            int i14 = 0;
            while (i14 < length) {
                Param param = paramArr[i14];
                sb4.append(z14 ? '?' : '&');
                sb4.append(param.key);
                sb4.append('=');
                sb4.append(encodeURIComponent(param.value));
                i14++;
                z14 = false;
            }
        }
        return sb4.toString();
    }

    public static String encodeURIComponent(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        StringBuilder sb4 = new StringBuilder(bytes.length);
        for (byte b14 : bytes) {
            if (b14 < 97 ? b14 < 65 ? b14 < 48 ? b14 == 45 || b14 == 46 : b14 <= 57 : b14 <= 90 || b14 == 95 : b14 <= 122 || b14 == 126) {
                sb4.append((char) b14);
            } else {
                sb4.append('%');
                sb4.append(HEX.charAt((b14 >> 4) & 15));
                sb4.append(HEX.charAt(b14 & 15));
            }
        }
        return sb4.toString();
    }

    public static Param[] flattenParams(Map<String, Param> map) {
        if (map != null) {
            return (Param[]) map.values().toArray(new Param[map.size()]);
        }
        return null;
    }

    public static String getParam(Param[] paramArr, String str) {
        if (paramArr == null) {
            return null;
        }
        for (Param param : paramArr) {
            if (str.equals(param.key)) {
                return param.value;
            }
        }
        return null;
    }

    public static Map<String, Param> indexParams(Param[] paramArr) {
        HashMap map = new HashMap();
        for (Param param : paramArr) {
            map.put(param.key, param);
        }
        return map;
    }

    public static Param[] mergeHeaders(Param[] paramArr, Param[] paramArr2) {
        HashMap map = new HashMap();
        if (paramArr != null) {
            for (Param param : paramArr) {
                map.put(param.key, param);
            }
        }
        if (paramArr2 != null) {
            for (Param param2 : paramArr2) {
                map.put(param2.key, param2);
            }
        }
        return (Param[]) map.values().toArray(new Param[map.size()]);
    }

    public static Map<String, Param> mergeParams(Map<String, Param> map, Map<String, Param> map2) {
        for (Param param : map2.values()) {
            map.put(param.key, param);
        }
        return map;
    }

    public static URL parseUrl(String str) throws AblyException {
        try {
            return new URL(str);
        } catch (MalformedURLException e14) {
            throw AblyException.fromThrowable(e14);
        }
    }

    public static HttpCore.RequestBody requestBodyFromGson(AbstractC19433k abstractC19433k, boolean z14) {
        return !z14 ? new JsonRequestBody(abstractC19433k) : new ByteArrayRequestBody(Serialisation.gsonToMsgpack(abstractC19433k), "application/x-msgpack");
    }

    public static Param[] toParamArray(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                arrayList.add(new Param(entry.getKey(), it.next()));
            }
        }
        return (Param[]) arrayList.toArray(new Param[arrayList.size()]);
    }

    public static String urlWithQueryStringRemoved(String str) throws AblyException {
        try {
            URI uri = new URI(str);
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e14) {
            throw AblyException.fromThrowable(e14);
        }
    }

    public static URL buildURL(String str, Param[] paramArr) {
        StringBuilder sb4 = new StringBuilder(str);
        appendParams(sb4, paramArr);
        try {
            return new URL(sb4.toString());
        } catch (MalformedURLException unused) {
            return null;
        }
    }
}
