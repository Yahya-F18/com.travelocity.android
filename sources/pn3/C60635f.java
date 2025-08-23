package pn3;

import java.io.File;
import tn3.C73795g;

/* compiled from: LogFileManager.java */
/* renamed from: pn3.f */
/* loaded from: classes10.dex */
public class C60635f {

    /* renamed from: c */
    public static final b f241044c = new b();

    /* renamed from: a */
    public final C73795g f241045a;

    /* renamed from: b */
    public InterfaceC60633d f241046b;

    public C60635f(C73795g c73795g) {
        this.f241045a = c73795g;
        this.f241046b = f241044c;
    }

    /* renamed from: a */
    public void m189336a() {
        this.f241046b.mo189327b();
    }

    /* renamed from: b */
    public byte[] m189337b() {
        return this.f241046b.mo189326a();
    }

    /* renamed from: c */
    public String m189338c() {
        return this.f241046b.mo189330e();
    }

    /* renamed from: d */
    public final File m189339d(String str) {
        return this.f241045a.m232736q(str, "userlog");
    }

    /* renamed from: e */
    public final void m189340e(String str) {
        this.f241046b.mo189329d();
        this.f241046b = f241044c;
        if (str == null) {
            return;
        }
        m189341f(m189339d(str), 65536);
    }

    /* renamed from: f */
    public void m189341f(File file, int i14) {
        this.f241046b = new C60638i(file, i14);
    }

    /* renamed from: g */
    public void m189342g(long j14, String str) {
        this.f241046b.mo189328c(j14, str);
    }

    public C60635f(C73795g c73795g, String str) {
        this(c73795g);
        m189340e(str);
    }

    /* compiled from: LogFileManager.java */
    /* renamed from: pn3.f$b */
    public static final class b implements InterfaceC60633d {
        public b() {
        }

        @Override // pn3.InterfaceC60633d
        /* renamed from: a */
        public byte[] mo189326a() {
            return null;
        }

        @Override // pn3.InterfaceC60633d
        /* renamed from: e */
        public String mo189330e() {
            return null;
        }

        @Override // pn3.InterfaceC60633d
        /* renamed from: b */
        public void mo189327b() {
        }

        @Override // pn3.InterfaceC60633d
        /* renamed from: d */
        public void mo189329d() {
        }

        @Override // pn3.InterfaceC60633d
        /* renamed from: c */
        public void mo189328c(long j14, String str) {
        }
    }
}
