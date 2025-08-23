package com.salesforce.marketingcloud.media;

import com.salesforce.marketingcloud.util.C20348d;
import com.salesforce.marketingcloud.util.C20349e;
import com.salesforce.marketingcloud.util.C20354j;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.salesforce.marketingcloud.media.r */
/* loaded from: classes11.dex */
public class C20197r {

    /* renamed from: d */
    private static final int f68982d = 20971520;

    /* renamed from: a */
    private final File f68983a;

    /* renamed from: b */
    private final Object f68984b = new Object();

    /* renamed from: c */
    private C20348d f68985c;

    public C20197r(File file) {
        this.f68983a = file;
    }

    /* renamed from: b */
    private void m58303b() throws IOException {
        synchronized (this.f68984b) {
            try {
                if (this.f68985c == null) {
                    this.f68985c = C20348d.m59005a(this.f68983a, 0, 1, 20971520L);
                    this.f68984b.notifyAll();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    private static String m58304c(String str) {
        return C20354j.m59088f(str);
    }

    /* renamed from: a */
    public void m58306a() throws IOException {
        m58303b();
        this.f68985c.m59020c();
    }

    /* renamed from: a */
    public InputStream m58305a(String str) throws IOException {
        InputStream inputStreamM59043a;
        m58303b();
        String strM58304c = m58304c(str);
        synchronized (this.f68984b) {
            try {
                C20348d.e eVarM59018b = this.f68985c.m59018b(strM58304c);
                inputStreamM59043a = eVarM59018b != null ? eVarM59018b.m59043a(0) : null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return inputStreamM59043a;
    }

    /* renamed from: b */
    public void m58308b(String str) throws IOException {
        m58303b();
        this.f68985c.m59022d(m58304c(str));
    }

    /* renamed from: a */
    public void m58307a(String str, InputStream inputStream) throws IOException {
        m58303b();
        String strM58304c = m58304c(str);
        synchronized (this.f68984b) {
            try {
                C20348d.c cVarM59014a = this.f68985c.m59014a(strM58304c);
                try {
                    C20349e.m59051a(inputStream, cVarM59014a.m59035c(0));
                    cVarM59014a.m59036c();
                } finally {
                    C20349e.m59047a((Closeable) inputStream);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
