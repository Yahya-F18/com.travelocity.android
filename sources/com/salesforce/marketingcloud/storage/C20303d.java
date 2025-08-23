package com.salesforce.marketingcloud.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.util.C20349e;
import com.salesforce.marketingcloud.util.C20354j;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;

/* renamed from: com.salesforce.marketingcloud.storage.d */
/* loaded from: classes11.dex */
public class C20303d {

    /* renamed from: c */
    private final Context f69444c;

    /* renamed from: d */
    private final SharedPreferences f69445d;

    /* renamed from: e */
    final File f69446e;

    /* renamed from: f */
    private final String f69447f;

    /* renamed from: g */
    private final C20163l f69448g;

    /* renamed from: h */
    private String f69449h;

    /* renamed from: a */
    final Object f69442a = new Object();

    /* renamed from: b */
    private final Object f69443b = new Object();

    /* renamed from: i */
    private boolean f69450i = false;

    /* renamed from: com.salesforce.marketingcloud.storage.d$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            C20303d.this.m58752b();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.storage.d$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69452b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, String str2) {
            super(str, objArr);
            this.f69452b = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            FileOutputStream fileOutputStream;
            synchronized (C20303d.this.f69442a) {
                FileOutputStream fileOutputStream2 = null;
                FileOutputStream fileOutputStream3 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(C20303d.this.f69446e);
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream2;
                    }
                } catch (Exception unused) {
                }
                try {
                    try {
                        String str = this.f69452b;
                        fileOutputStream.write(str != null ? str.getBytes(C20354j.f69697b) : new byte[0]);
                        String str2 = AbstractC20339l.f69615f;
                        C20144g.m57934d(str2, "Gdpr mode [%s] written to file.", this.f69452b);
                        fileOutputStream2 = str2;
                    } catch (Exception unused2) {
                        fileOutputStream3 = fileOutputStream;
                        C20144g.m57927b(AbstractC20339l.f69615f, "Failed to write gdpr mode to file: ", C20303d.this.f69446e.getAbsolutePath());
                        fileOutputStream = fileOutputStream3;
                        fileOutputStream2 = fileOutputStream3;
                        C20349e.m59047a(fileOutputStream);
                    } catch (Throwable th5) {
                        th = th5;
                        C20349e.m59047a(fileOutputStream);
                        throw th;
                    }
                    C20349e.m59047a(fileOutputStream);
                } finally {
                }
            }
        }
    }

    public C20303d(Context context, SharedPreferences sharedPreferences, String str, C20163l c20163l) {
        this.f69444c = context;
        this.f69445d = sharedPreferences;
        this.f69448g = c20163l;
        String str2 = str + "_SFMC_PrivacyMode";
        this.f69447f = str2;
        this.f69446e = new File(context.getNoBackupFilesDir(), str2);
        m58750c();
    }

    /* renamed from: a */
    private void m58749a() throws InterruptedException {
        while (!this.f69450i) {
            try {
                this.f69443b.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: c */
    private void m58750c() {
        synchronized (this.f69443b) {
            this.f69450i = false;
        }
        new a("gdpr_file_load").start();
    }

    /* renamed from: b */
    public void m58752b() throws Throwable {
        synchronized (this.f69443b) {
            try {
                if (this.f69450i) {
                    return;
                }
                String string = null;
                if (this.f69446e.exists()) {
                    String strM58748a = m58748a(this.f69446e);
                    if (!TextUtils.isEmpty(strM58748a)) {
                        string = strM58748a;
                    }
                } else {
                    String str = AbstractC20339l.f69615f;
                    C20144g.m57923a(str, "Checking SharedPreferences for gdpr mode", new Object[0]);
                    string = this.f69445d.getString("cc_state", null);
                    if (string != null) {
                        this.f69445d.edit().remove("cc_state").apply();
                    } else {
                        C20144g.m57923a(str, "Checking pre-lollipop location for gdpr mode", new Object[0]);
                        File file = new File(this.f69444c.getFilesDir(), this.f69447f);
                        if (file.exists()) {
                            string = m58748a(file);
                            C20349e.m59053b(file);
                        }
                    }
                    m58754c(string);
                }
                synchronized (this.f69443b) {
                    this.f69449h = string;
                    this.f69450i = true;
                    this.f69443b.notifyAll();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public String m58751a(String str) {
        synchronized (this.f69443b) {
            m58749a();
            String str2 = this.f69449h;
            if (str2 != null) {
                str = str2;
            }
        }
        return str;
    }

    /* renamed from: b */
    public void m58753b(String str) {
        synchronized (this.f69443b) {
            C20144g.m57934d(AbstractC20339l.f69615f, "Updating gdpr mode: %s", str);
            this.f69449h = str;
            m58754c(str);
        }
    }

    /* renamed from: c */
    public void m58754c(String str) {
        this.f69448g.m58122b().execute(new b("storing_gdpr", new Object[0], str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* renamed from: a */
    private static String m58748a(@NonNull File file) throws Throwable {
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
                    C20144g.m57927b(AbstractC20339l.f69615f, "Failed to read gdpr mode from file: ", file.getAbsolutePath());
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
}
