package ee0;

import androidx.annotation.NonNull;
import p397l3.InterfaceC42823f;
import xe0.C82587k;
import ye0.AbstractC85320c;
import ye0.C85318a;

/* compiled from: LockedResource.java */
/* renamed from: ee0.t */
/* loaded from: classes17.dex */
public final class C24629t<Z> implements InterfaceC24630u<Z>, C85318a.f {

    /* renamed from: h */
    public static final InterfaceC42823f<C24629t<?>> f87922h = C85318a.m268107d(20, new a());

    /* renamed from: d */
    public final AbstractC85320c f87923d = AbstractC85320c.m268118a();

    /* renamed from: e */
    public InterfaceC24630u<Z> f87924e;

    /* renamed from: f */
    public boolean f87925f;

    /* renamed from: g */
    public boolean f87926g;

    /* compiled from: LockedResource.java */
    /* renamed from: ee0.t$a */
    public class a implements C85318a.d<C24629t<?>> {
        @Override // ye0.C85318a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C24629t<?> create() {
            return new C24629t<>();
        }
    }

    @NonNull
    /* renamed from: d */
    public static <Z> C24629t<Z> m72842d(InterfaceC24630u<Z> interfaceC24630u) {
        C24629t<Z> c24629t = (C24629t) C82587k.m260876d(f87922h.mo135051a());
        c24629t.m72844c(interfaceC24630u);
        return c24629t;
    }

    /* renamed from: e */
    private void m72843e() {
        this.f87924e = null;
        f87922h.mo135052b(this);
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public synchronized void mo72830a() {
        this.f87923d.mo268120c();
        this.f87926g = true;
        if (!this.f87925f) {
            this.f87924e.mo72830a();
            m72843e();
        }
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<Z> mo72831b() {
        return this.f87924e.mo72831b();
    }

    /* renamed from: c */
    public final void m72844c(InterfaceC24630u<Z> interfaceC24630u) {
        this.f87926g = false;
        this.f87925f = true;
        this.f87924e = interfaceC24630u;
    }

    /* renamed from: f */
    public synchronized void m72845f() {
        this.f87923d.mo268120c();
        if (!this.f87925f) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f87925f = false;
        if (this.f87926g) {
            mo72830a();
        }
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    public Z get() {
        return this.f87924e.get();
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return this.f87924e.getSize();
    }

    @Override // ye0.C85318a.f
    @NonNull
    /* renamed from: i */
    public AbstractC85320c mo72756i() {
        return this.f87923d;
    }
}
