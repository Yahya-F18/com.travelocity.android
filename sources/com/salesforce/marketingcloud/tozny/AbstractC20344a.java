package com.salesforce.marketingcloud.tozny;

import android.os.Build;
import android.os.Process;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* renamed from: com.salesforce.marketingcloud.tozny.a */
/* loaded from: classes11.dex */
public abstract class AbstractC20344a {

    /* renamed from: a */
    public static final byte[] f69630a;

    static {
        StringBuilder sb4 = new StringBuilder();
        String str = Build.FINGERPRINT;
        if (str != null) {
            sb4.append(str);
        }
        String str2 = null;
        try {
            str2 = (String) Build.class.getField("SERIAL").get(null);
        } catch (Exception unused) {
        }
        if (str2 != null) {
            sb4.append(str2);
        }
        try {
            f69630a = sb4.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused2) {
            throw new RuntimeException("UTF-8 encoding not supported");
        }
    }

    /* renamed from: b */
    public static byte[] m58995b() throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeLong(System.currentTimeMillis());
            dataOutputStream.writeLong(System.nanoTime());
            dataOutputStream.writeInt(Process.myPid());
            dataOutputStream.writeInt(Process.myUid());
            dataOutputStream.write(f69630a);
            dataOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e14) {
            throw new SecurityException("Failed to generate seed", e14);
        }
    }

    /* renamed from: a */
    public static void m58994a() {
    }
}
