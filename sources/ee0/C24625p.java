package ee0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import xe0.C82587k;

/* compiled from: EngineResource.java */
/* renamed from: ee0.p */
/* loaded from: classes17.dex */
public class C24625p<Z> implements InterfaceC24630u<Z> {

    /* renamed from: d */
    public final boolean f87909d;

    /* renamed from: e */
    public final boolean f87910e;

    /* renamed from: f */
    public final InterfaceC24630u<Z> f87911f;

    /* renamed from: g */
    public final a f87912g;

    /* renamed from: h */
    public final InterfaceC8013e f87913h;

    /* renamed from: i */
    public int f87914i;

    /* renamed from: j */
    public boolean f87915j;

    /* compiled from: EngineResource.java */
    /* renamed from: ee0.p$a */
    public interface a {
        /* renamed from: a */
        void mo72792a(InterfaceC8013e interfaceC8013e, C24625p<?> c24625p);
    }

    public C24625p(InterfaceC24630u<Z> interfaceC24630u, boolean z14, boolean z15, InterfaceC8013e interfaceC8013e, a aVar) {
        this.f87911f = (InterfaceC24630u) C82587k.m260876d(interfaceC24630u);
        this.f87909d = z14;
        this.f87910e = z15;
        this.f87913h = interfaceC8013e;
        this.f87912g = (a) C82587k.m260876d(aVar);
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public synchronized void mo72830a() {
        if (this.f87914i > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f87915j) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f87915j = true;
        if (this.f87910e) {
            this.f87911f.mo72830a();
        }
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<Z> mo72831b() {
        return this.f87911f.mo72831b();
    }

    /* renamed from: c */
    public synchronized void m72832c() {
        if (this.f87915j) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f87914i++;
    }

    /* renamed from: d */
    public InterfaceC24630u<Z> m72833d() {
        return this.f87911f;
    }

    /* renamed from: e */
    public boolean m72834e() {
        return this.f87909d;
    }

    /* renamed from: f */
    public void m72835f() {
        boolean z14;
        synchronized (this) {
            int i14 = this.f87914i;
            if (i14 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z14 = true;
            int i15 = i14 - 1;
            this.f87914i = i15;
            if (i15 != 0) {
                z14 = false;
            }
        }
        if (z14) {
            this.f87912g.mo72792a(this.f87913h, this);
        }
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    public Z get() {
        return this.f87911f.get();
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return this.f87911f.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f87909d + ", listener=" + this.f87912g + ", key=" + this.f87913h + ", acquired=" + this.f87914i + ", isRecycled=" + this.f87915j + ", resource=" + this.f87911f + '}';
    }
}
