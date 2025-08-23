package com.iovation.mobile.android;

import android.content.Context;
import com.iovation.mobile.android.FraudForceConfiguration;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.Deflater;
import okhttp3.internal.http2.Http2;
import oq3.C58250b;
import pq3.C60884h;
import pq3.C60886j;
import pq3.InterfaceC60879c;
import pq3.InterfaceC60885i;
import sq3.C69598a;

/* loaded from: classes11.dex */
public class FraudForceManager {

    /* renamed from: a */
    public static FraudForceManager f64770a;

    /* renamed from: a */
    public static void m55075a(Formatter formatter, String str) {
        try {
            formatter.format("%04x", Integer.valueOf(str.getBytes("UTF-8").length));
            formatter.format("%s", str);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    public static FraudForceManager getInstance() {
        if (f64770a == null) {
            f64770a = new FraudForceManager();
        }
        return f64770a;
    }

    public String getBlackbox(Context context) {
        String strM55074a = "";
        StringBuilder sb4 = new StringBuilder("");
        C58250b c58250bM182215a = C58250b.m182215a();
        if (c58250bM182215a.f231720a == null) {
            c58250bM182215a.f231720a = new FraudForceConfiguration.Builder().build();
        }
        HashMap map = new HashMap();
        List<InterfaceC60885i> list = C60884h.f242403a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((ArrayList) C60884h.f242403a).iterator();
        String str = "";
        while (it.hasNext()) {
            InterfaceC60885i interfaceC60885i = (InterfaceC60885i) it.next();
            try {
                interfaceC60885i.mo55079b(context, C60884h.f242405c);
            } catch (Throwable th4) {
                str = str + interfaceC60885i.mo55076a() + ":" + th4.getClass().getSimpleName() + ",";
                th4.printStackTrace();
            }
        }
        Iterator it4 = ((ArrayList) C60884h.f242404b).iterator();
        while (it4.hasNext()) {
            InterfaceC60879c interfaceC60879c = (InterfaceC60879c) it4.next();
            try {
                interfaceC60879c.mo55079b(context, C60884h.f242405c);
            } catch (Throwable th5) {
                str = str + interfaceC60879c.mo55076a() + ":" + th5.getClass().getSimpleName() + ",";
                th5.printStackTrace();
            }
        }
        if (!str.equals("")) {
            C60884h.f242405c.f242406a.put("EXCPT", str);
        }
        C60884h.f242405c.f242406a.put("BBRT", Double.toString((System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0d));
        for (Map.Entry<String, String> entry : C60884h.f242405c.f242406a.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null && value.length() > 0) {
                map.put(key, value);
            }
        }
        StringBuilder sb5 = new StringBuilder();
        Formatter formatter = new Formatter(sb5);
        formatter.format("%04x", Integer.valueOf(map.size()));
        for (Map.Entry entry2 : map.entrySet()) {
            m55075a(formatter, (String) entry2.getKey());
            m55075a(formatter, (String) entry2.getValue());
        }
        String string = sb5.toString();
        if (string != null) {
            try {
                strM55074a = m55074a(string);
            } catch (IOException unused) {
            }
        }
        sb4.append(strM55074a);
        return sb4.toString();
    }

    public void initialize(Context context) throws FileNotFoundException {
        C58250b.m182215a().f231720a = new FraudForceConfiguration.Builder().build();
        C60884h.m190257a(context);
    }

    public void refresh(Context context) {
        List<InterfaceC60885i> list = C60884h.f242403a;
        C60884h.f242405c = new C60886j();
        Iterator it = ((ArrayList) C60884h.f242404b).iterator();
        while (it.hasNext()) {
            ((InterfaceC60879c) it.next()).mo190255a(context, C60884h.f242405c);
        }
    }

    /* renamed from: a */
    public static String m55074a(String str) throws IOException {
        String str2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write("0740".getBytes("utf-8"));
        byteArrayOutputStream.write(str.getBytes("utf-8"));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byte[] bArr = new byte[byteArray.length + (((byteArray.length / Http2.INITIAL_MAX_FRAME_SIZE) + 1) * 5) + 6];
        Deflater deflater = new Deflater(-1, true);
        deflater.setStrategy(0);
        deflater.setInput(byteArray);
        deflater.finish();
        deflater.deflate(bArr);
        int totalOut = deflater.getTotalOut();
        deflater.end();
        byte[] bArr2 = new byte[totalOut];
        System.arraycopy(bArr, 0, bArr2, 0, totalOut);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("0740");
        try {
            str2 = new String(C69598a.m217375a(C69598a.m217376b(bArr2)), "utf-8");
        } catch (Throwable unused) {
            str2 = "";
        }
        sb4.append(str2);
        return sb4.toString();
    }

    public void initialize(FraudForceConfiguration fraudForceConfiguration, Context context) throws FileNotFoundException {
        C58250b.m182215a().f231720a = fraudForceConfiguration;
        C60884h.m190257a(context);
    }
}
