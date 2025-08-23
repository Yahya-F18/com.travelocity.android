package com.salesforce.marketingcloud.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.UUID;

/* renamed from: com.salesforce.marketingcloud.util.c */
/* loaded from: classes11.dex */
public final class C20347c {

    /* renamed from: a */
    private static final String f69634a = C20144g.m57918a("DeviceData");

    /* renamed from: b */
    private static final String f69635b = "SFMCDeviceUUID";

    /* renamed from: c */
    static volatile String f69636c;

    private C20347c() {
    }

    /* renamed from: a */
    private static String m58999a() {
        return C20354j.m59069a(String.format(Locale.ENGLISH, "%s%d", UUID.randomUUID().toString(), Long.valueOf(System.currentTimeMillis())));
    }

    /* renamed from: b */
    private static String m59004b(@NonNull Context context, String str) throws Throwable {
        File file = new File(context.getNoBackupFilesDir(), f69635b);
        String strM59002a = file.exists() ? m59002a(file) : null;
        if (!TextUtils.isEmpty(strM59002a)) {
            return strM59002a;
        }
        String str2 = f69634a;
        C20144g.m57923a(str2, "Checking SharedPreferences for deviceId", new Object[0]);
        String strM59000a = m59000a(context);
        if (TextUtils.isEmpty(strM59000a)) {
            C20144g.m57923a(str2, "Checking pre-lollipop location for deviceId", new Object[0]);
            File file2 = new File(context.getFilesDir(), f69635b);
            if (file2.exists()) {
                strM59000a = m59002a(file2);
                C20349e.m59053b(file2);
            }
        }
        if (TextUtils.isEmpty(strM59000a)) {
            Object[] objArr = new Object[0];
            if (str != null) {
                C20144g.m57923a(str2, "Using registrationId as deviceId", objArr);
            } else {
                C20144g.m57923a(str2, "Generating/Storing new deviceId", objArr);
                str = m58999a();
            }
        } else {
            str = strM59000a;
        }
        m59003a(file, str);
        return str;
    }

    @NonNull
    /* renamed from: a */
    public static String m59001a(@NonNull Context context, String str) {
        if (f69636c == null) {
            synchronized (C20347c.class) {
                f69636c = m59004b(context, str);
            }
        }
        return f69636c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* renamed from: a */
    private static String m59002a(@NonNull File file) throws Throwable {
        ?? fileInputStream;
        Closeable closeable;
        String line = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                line = new BufferedReader(new InputStreamReader((InputStream) fileInputStream, C20354j.f69697b)).readLine();
                closeable = fileInputStream;
            } catch (Exception unused) {
                try {
                    C20144g.m57927b(f69634a, "Failed to read device id from file: ", file.getAbsolutePath());
                    closeable = fileInputStream;
                    C20349e.m59047a(closeable);
                    return line;
                } catch (Throwable th4) {
                    th = th4;
                    line = fileInputStream;
                    fileInputStream = line;
                    C20349e.m59047a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                C20349e.m59047a((Closeable) fileInputStream);
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = 0;
        } catch (Throwable th6) {
            th = th6;
            fileInputStream = line;
            C20349e.m59047a((Closeable) fileInputStream);
            throw th;
        }
        C20349e.m59047a(closeable);
        return line;
    }

    /* renamed from: a */
    private static String m59000a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("_et_default_shared_preferences", 0);
        String string = sharedPreferences.getString("id", null);
        if (string != null) {
            sharedPreferences.edit().remove("id").apply();
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* renamed from: a */
    private static void m59003a(File file, String str) throws Throwable {
        ?? fileOutputStream;
        ?? r14;
        Charset charset = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = charset;
            }
        } catch (Exception unused) {
        }
        try {
            charset = C20354j.f69697b;
            fileOutputStream.write(str.getBytes(charset));
            r14 = fileOutputStream;
        } catch (Exception unused2) {
            charset = fileOutputStream;
            C20144g.m57927b(f69634a, "Failed to write device id to file: ", file.getAbsolutePath());
            r14 = charset;
            C20349e.m59047a((Closeable) r14);
        } catch (Throwable th5) {
            th = th5;
            C20349e.m59047a((Closeable) fileOutputStream);
            throw th;
        }
        C20349e.m59047a((Closeable) r14);
    }
}
