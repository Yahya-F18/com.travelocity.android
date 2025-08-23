package io.ably.lib.http;

import com.expedia.bookings.utils.Constants;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.ably.lib.http.HttpAuth;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.rest.Auth;
import io.ably.lib.transport.Defaults;
import io.ably.lib.transport.Hosts;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.Param;
import io.ably.lib.types.ProxyOptions;
import io.ably.lib.util.Log;
import io.ably.lib.util.PlatformAgentProvider;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class HttpCore {
    private static final String TAG;
    private final Auth auth;
    final Hosts hosts;
    final ClientOptions options;
    private final PlatformAgentProvider platformAgentProvider;
    public final int port;
    private Proxy proxy;
    private HttpAuth proxyAuth;
    private final ProxyOptions proxyOptions;
    public final String scheme;

    public static class AuthRequiredException extends AblyException {
        private static final long serialVersionUID = 1;
        public Map<HttpAuth.Type, String> authChallenge;
        public boolean expired;
        public Map<HttpAuth.Type, String> proxyAuthChallenge;

        public AuthRequiredException(Throwable th4, ErrorInfo errorInfo) {
            super(th4, errorInfo);
        }
    }

    public interface BodyHandler<T> {
        T[] handleResponseBody(String str, byte[] bArr) throws AblyException;
    }

    public interface RequestBody {
        String getContentType();

        byte[] getEncoded();
    }

    public static class Response {
        public byte[] body;
        public int contentLength;
        public String contentType;
        public Map<String, List<String>> headers;
        public int statusCode;
        public String statusLine;

        public List<String> getHeaderFields(String str) {
            Map<String, List<String>> map = this.headers;
            if (map == null) {
                return null;
            }
            return map.get(str.toLowerCase(Locale.ROOT));
        }
    }

    public interface ResponseHandler<T> {
        T handleResponse(Response response, ErrorInfo errorInfo) throws AblyException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    static {
        int i14;
        boolean z14;
        Field field = 0;
        try {
            field = Class.forName("android.os.Build$VERSION").getField("SDK_INT");
            i14 = field.getInt(field);
            z14 = field;
        } catch (Exception unused) {
            i14 = 0;
            z14 = field;
        }
        if (z14 && i14 < 8) {
            System.setProperty("httpCore.keepAlive", "false");
        }
        TAG = HttpCore.class.getName();
    }

    public HttpCore(ClientOptions clientOptions, Auth auth, PlatformAgentProvider platformAgentProvider) throws AblyException {
        this.proxy = Proxy.NO_PROXY;
        this.options = clientOptions;
        this.auth = auth;
        this.platformAgentProvider = platformAgentProvider;
        this.scheme = clientOptions.tls ? Constants.HTTPS_PREFIX : "http://";
        this.port = Defaults.getPort(clientOptions);
        this.hosts = new Hosts(clientOptions.restHost, Defaults.HOST_REST, clientOptions);
        ProxyOptions proxyOptions = clientOptions.proxy;
        this.proxyOptions = proxyOptions;
        if (proxyOptions != null) {
            String str = proxyOptions.host;
            if (str == null) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Unable to configure proxy without proxy host", 40000, 400));
            }
            int i14 = proxyOptions.port;
            if (i14 == 0) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Unable to configure proxy without proxy port", 40000, 400));
            }
            this.proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i14));
            String str2 = proxyOptions.username;
            if (str2 != null) {
                String str3 = proxyOptions.password;
                if (str3 == null) {
                    throw AblyException.fromErrorInfo(new ErrorInfo("Unable to configure proxy without proxy password", 40000, 400));
                }
                this.proxyAuth = new HttpAuth(str2, str3, proxyOptions.prefAuthType);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T handleResponse(java.net.HttpURLConnection r7, boolean r8, io.ably.lib.http.HttpCore.Response r9, io.ably.lib.http.HttpCore.ResponseHandler<T> r10) throws io.ably.lib.types.AblyException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ably.lib.http.HttpCore.handleResponse(java.net.HttpURLConnection, boolean, io.ably.lib.http.HttpCore$Response, io.ably.lib.http.HttpCore$ResponseHandler):java.lang.Object");
    }

    private byte[] prepareRequestBody(RequestBody requestBody, HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.setDoOutput(true);
        byte[] encoded = requestBody.getEncoded();
        int length = encoded.length;
        httpURLConnection.setFixedLengthStreamingMode(length);
        httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, requestBody.getContentType());
        httpURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_LENGTH, Integer.toString(length));
        return encoded;
    }

    private byte[] readInputStream(InputStream inputStream, int i14) throws IOException {
        if (inputStream == null) {
            throw new NullPointerException("inputStream == null");
        }
        int i15 = 0;
        if (i14 == -1) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = inputStream.read(bArr);
                if (i16 <= -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i16);
            }
        } else {
            byte[] bArr2 = new byte[i14];
            while (true) {
                int i17 = inputStream.read(bArr2, i15, i14 - i15);
                if (i17 <= -1) {
                    return bArr2;
                }
                i15 += i17;
            }
        }
    }

    private Response readResponse(HttpURLConnection httpURLConnection) throws IOException {
        InputStream errorStream;
        Response response = new Response();
        response.statusCode = httpURLConnection.getResponseCode();
        response.statusLine = httpURLConnection.getResponseMessage();
        Log.m104750v(TAG, "HTTP response:");
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        response.headers = new HashMap(headerFields.size(), 1.0f);
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            if (entry.getKey() != null) {
                response.headers.put(entry.getKey().toLowerCase(Locale.ROOT), entry.getValue());
                if (Log.level <= 2) {
                    for (String str : entry.getValue()) {
                        Log.m104750v(TAG, entry.getKey() + ": " + str);
                    }
                }
            }
        }
        if (response.statusCode != 204) {
            response.contentType = httpURLConnection.getContentType();
            response.contentLength = httpURLConnection.getContentLength();
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (Throwable unused) {
                errorStream = null;
            }
            if (errorStream == null) {
                errorStream = httpURLConnection.getErrorStream();
            }
            try {
                response.body = readInputStream(errorStream, response.contentLength);
                Log.m104750v(TAG, System.lineSeparator() + new String(response.body));
            } catch (NullPointerException unused2) {
                if (errorStream != null) {
                }
            } catch (Throwable th4) {
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th4;
            }
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (IOException unused4) {
                }
            }
        }
        return response;
    }

    private void writeRequestBody(byte[] bArr, HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getOutputStream().write(bArr);
    }

    public void authorize(boolean z14) throws AblyException {
        this.auth.assertAuthorizationHeader(z14);
    }

    public String getPreferredHost() {
        return this.hosts.getPreferredHost();
    }

    public String getPrimaryHost() {
        return this.hosts.getPrimaryHost();
    }

    public Proxy getProxy(URL url) {
        return getProxy(url.getHost());
    }

    public <T> T httpExecute(URL url, Proxy proxy, String str, Param[] paramArr, RequestBody requestBody, boolean z14, ResponseHandler<T> responseHandler) throws Throwable {
        Throwable th4;
        IOException iOException;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection(proxy)));
            } catch (IOException e14) {
                iOException = e14;
            }
        } catch (Throwable th5) {
            th4 = th5;
        }
        try {
            T t14 = (T) httpExecute(httpURLConnection, str, paramArr, requestBody, z14, (proxy == Proxy.NO_PROXY || this.proxyAuth == null) ? false : true, responseHandler);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return t14;
        } catch (IOException e15) {
            iOException = e15;
            httpURLConnection2 = httpURLConnection;
            throw AblyException.fromThrowable(iOException);
        } catch (Throwable th6) {
            th4 = th6;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 == null) {
                throw th4;
            }
            httpURLConnection2.disconnect();
            throw th4;
        }
    }

    public <T> T httpExecuteWithRetry(URL url, String str, Param[] paramArr, RequestBody requestBody, ResponseHandler<T> responseHandler, boolean z14) throws AblyException {
        HttpAuth httpAuth;
        if (z14) {
            authorize(false);
        }
        boolean z15 = true;
        boolean z16 = true;
        while (true) {
            try {
                return (T) this.httpExecute(url, this.getProxy(url), str, paramArr, requestBody, true, (ResponseHandler) responseHandler);
            } catch (AuthRequiredException e14) {
                if (e14.authChallenge != null && z14 && e14.expired && z15) {
                    this.authorize(true);
                    z15 = false;
                } else {
                    Map<HttpAuth.Type, String> map = e14.proxyAuthChallenge;
                    if (map == null || !z16 || (httpAuth = this.proxyAuth) == null) {
                        throw e14;
                    }
                    httpAuth.processAuthenticateHeaders(map);
                    z16 = false;
                }
            }
        }
        throw e14;
    }

    public void setPreferredHost(String str) {
        this.hosts.setPreferredHost(str, false);
    }

    private Proxy getProxy(String str) {
        String[] strArr;
        ProxyOptions proxyOptions = this.proxyOptions;
        if (proxyOptions != null && (strArr = proxyOptions.nonProxyHosts) != null) {
            for (String str2 : strArr) {
                if (str.matches(str2)) {
                    return null;
                }
            }
        }
        return this.proxy;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T httpExecute(java.net.HttpURLConnection r17, java.lang.String r18, io.ably.lib.types.Param[] r19, io.ably.lib.http.HttpCore.RequestBody r20, boolean r21, boolean r22, io.ably.lib.http.HttpCore.ResponseHandler<T> r23) throws java.net.ProtocolException, io.ably.lib.types.AblyException {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ably.lib.http.HttpCore.httpExecute(java.net.HttpURLConnection, java.lang.String, io.ably.lib.types.Param[], io.ably.lib.http.HttpCore$RequestBody, boolean, boolean, io.ably.lib.http.HttpCore$ResponseHandler):java.lang.Object");
    }
}
