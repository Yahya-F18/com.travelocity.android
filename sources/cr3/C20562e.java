package cr3;

import cr3.InterfaceC20575r;
import fr3.C27929h;
import java.io.IOException;

/* compiled from: Call.java */
/* renamed from: cr3.e */
/* loaded from: classes11.dex */
public class C20562e {

    /* renamed from: a */
    public final C20576s f70676a;

    /* renamed from: b */
    public boolean f70677b;

    /* renamed from: c */
    public volatile boolean f70678c;

    /* renamed from: d */
    public C20578u f70679d;

    /* renamed from: e */
    public C27929h f70680e;

    /* compiled from: Call.java */
    /* renamed from: cr3.e$a */
    public class a implements InterfaceC20575r.a {

        /* renamed from: a */
        public final int f70681a;

        /* renamed from: b */
        public final C20578u f70682b;

        /* renamed from: c */
        public final boolean f70683c;

        public a(int i14, C20578u c20578u, boolean z14) {
            this.f70681a = i14;
            this.f70682b = c20578u;
            this.f70683c = z14;
        }

        @Override // cr3.InterfaceC20575r.a
        /* renamed from: a */
        public C20580w mo60113a(C20578u c20578u) throws IOException {
            if (this.f70681a >= C20562e.this.f70676a.m60266y().size()) {
                return C20562e.this.m60111c(c20578u, this.f70683c);
            }
            a aVar = C20562e.this.new a(this.f70681a + 1, c20578u, this.f70683c);
            InterfaceC20575r interfaceC20575r = C20562e.this.f70676a.m60266y().get(this.f70681a);
            C20580w c20580wM60237a = interfaceC20575r.m60237a(aVar);
            if (c20580wM60237a != null) {
                return c20580wM60237a;
            }
            throw new NullPointerException("application interceptor " + interfaceC20575r + " returned null");
        }
    }

    public C20562e(C20576s c20576s, C20578u c20578u) {
        this.f70676a = c20576s.m60245c();
        this.f70679d = c20578u;
    }

    /* renamed from: b */
    public C20580w m60110b() throws IOException {
        synchronized (this) {
            if (this.f70677b) {
                throw new IllegalStateException("Already Executed");
            }
            this.f70677b = true;
        }
        try {
            this.f70676a.m60253k().m60152a(this);
            C20580w c20580wM60112d = m60112d(false);
            if (c20580wM60112d != null) {
                return c20580wM60112d;
            }
            throw new IOException("Canceled");
        } finally {
            this.f70676a.m60253k().m60153b(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public cr3.C20580w m60111c(cr3.C20578u r21, boolean r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cr3.C20562e.m60111c(cr3.u, boolean):cr3.w");
    }

    /* renamed from: d */
    public final C20580w m60112d(boolean z14) throws IOException {
        return new a(0, this.f70679d, z14).mo60113a(this.f70679d);
    }
}
