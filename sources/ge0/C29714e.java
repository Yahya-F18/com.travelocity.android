package ge0;

import ae0.C0675a;
import android.util.Log;
import ce0.InterfaceC8013e;
import ge0.InterfaceC29710a;
import java.io.File;
import java.io.IOException;

/* compiled from: DiskLruCacheWrapper.java */
/* renamed from: ge0.e */
/* loaded from: classes17.dex */
public class C29714e implements InterfaceC29710a {

    /* renamed from: b */
    public final File f110857b;

    /* renamed from: c */
    public final long f110858c;

    /* renamed from: e */
    public C0675a f110860e;

    /* renamed from: d */
    public final C29712c f110859d = new C29712c();

    /* renamed from: a */
    public final C29719j f110856a = new C29719j();

    @Deprecated
    public C29714e(File file, long j14) {
        this.f110857b = file;
        this.f110858c = j14;
    }

    /* renamed from: c */
    public static InterfaceC29710a m88598c(File file, long j14) {
        return new C29714e(file, j14);
    }

    @Override // ge0.InterfaceC29710a
    /* renamed from: a */
    public File mo88591a(InterfaceC8013e interfaceC8013e) throws Throwable {
        String strM88619b = this.f110856a.m88619b(interfaceC8013e);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strM88619b + " for for Key: " + interfaceC8013e);
        }
        try {
            C0675a.e eVarM2123A = m88599d().m2123A(strM88619b);
            if (eVarM2123A != null) {
                return eVarM2123A.m2157a(0);
            }
            return null;
        } catch (IOException e14) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e14);
            return null;
        }
    }

    @Override // ge0.InterfaceC29710a
    /* renamed from: b */
    public void mo88592b(InterfaceC8013e interfaceC8013e, InterfaceC29710a.b bVar) {
        String strM88619b = this.f110856a.m88619b(interfaceC8013e);
        this.f110859d.m88593a(strM88619b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strM88619b + " for for Key: " + interfaceC8013e);
            }
            try {
                C0675a c0675aM88599d = m88599d();
                if (c0675aM88599d.m2123A(strM88619b) == null) {
                    C0675a.c cVarM2134x = c0675aM88599d.m2134x(strM88619b);
                    if (cVarM2134x == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM88619b);
                    }
                    try {
                        if (bVar.mo72714a(cVarM2134x.m2142f(0))) {
                            cVarM2134x.m2141e();
                        }
                        cVarM2134x.m2140b();
                    } catch (Throwable th4) {
                        cVarM2134x.m2140b();
                        throw th4;
                    }
                }
            } catch (IOException e14) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e14);
                }
            }
        } finally {
            this.f110859d.m88594b(strM88619b);
        }
    }

    /* renamed from: d */
    public final synchronized C0675a m88599d() throws IOException {
        try {
            if (this.f110860e == null) {
                this.f110860e = C0675a.m2110J(this.f110857b, 1, 1, this.f110858c);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f110860e;
    }
}
