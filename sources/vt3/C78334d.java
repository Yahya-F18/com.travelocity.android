package vt3;

import pt3.C60977a;
import pt3.EnumC60989m;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: SerializedSubject.java */
/* renamed from: vt3.d */
/* loaded from: classes11.dex */
public final class C78334d<T> extends AbstractC78335e<T> implements C60977a.a<Object> {

    /* renamed from: d */
    public final AbstractC78335e<T> f320890d;

    /* renamed from: e */
    public boolean f320891e;

    /* renamed from: f */
    public C60977a<Object> f320892f;

    /* renamed from: g */
    public volatile boolean f320893g;

    public C78334d(AbstractC78335e<T> abstractC78335e) {
        this.f320890d = abstractC78335e;
    }

    /* renamed from: b */
    public void m246070b() {
        C60977a<Object> c60977a;
        while (true) {
            synchronized (this) {
                try {
                    c60977a = this.f320892f;
                    if (c60977a == null) {
                        this.f320891e = false;
                        return;
                    }
                    this.f320892f = null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            c60977a.m190429c(this);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f320893g) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f320893g) {
                    return;
                }
                this.f320893g = true;
                if (!this.f320891e) {
                    this.f320891e = true;
                    this.f320890d.onComplete();
                    return;
                }
                C60977a<Object> c60977a = this.f320892f;
                if (c60977a == null) {
                    c60977a = new C60977a<>(4);
                    this.f320892f = c60977a;
                }
                c60977a.m190428b(EnumC60989m.m190470i());
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (this.f320893g) {
            C74134a.m233755t(th4);
            return;
        }
        synchronized (this) {
            try {
                boolean z14 = true;
                if (!this.f320893g) {
                    this.f320893g = true;
                    if (this.f320891e) {
                        C60977a<Object> c60977a = this.f320892f;
                        if (c60977a == null) {
                            c60977a = new C60977a<>(4);
                            this.f320892f = c60977a;
                        }
                        c60977a.m190430d(EnumC60989m.m190472m(th4));
                        return;
                    }
                    this.f320891e = true;
                    z14 = false;
                }
                if (z14) {
                    C74134a.m233755t(th4);
                } else {
                    this.f320890d.onError(th4);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f320893g) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f320893g) {
                    return;
                }
                if (!this.f320891e) {
                    this.f320891e = true;
                    this.f320890d.onNext(t14);
                    m246070b();
                } else {
                    C60977a<Object> c60977a = this.f320892f;
                    if (c60977a == null) {
                        c60977a = new C60977a<>(4);
                        this.f320892f = c60977a;
                    }
                    c60977a.m190428b(EnumC60989m.m190477t(t14));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        boolean z14 = true;
        if (!this.f320893g) {
            synchronized (this) {
                try {
                    if (!this.f320893g) {
                        if (this.f320891e) {
                            C60977a<Object> c60977a = this.f320892f;
                            if (c60977a == null) {
                                c60977a = new C60977a<>(4);
                                this.f320892f = c60977a;
                            }
                            c60977a.m190428b(EnumC60989m.m190471l(interfaceC83962c));
                            return;
                        }
                        this.f320891e = true;
                        z14 = false;
                    }
                } finally {
                }
            }
        }
        if (z14) {
            interfaceC83962c.dispose();
        } else {
            this.f320890d.onSubscribe(interfaceC83962c);
            m246070b();
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f320890d.subscribe(interfaceC80856x);
    }

    @Override // pt3.C60977a.a, zs3.InterfaceC88527q
    public boolean test(Object obj) {
        return EnumC60989m.m190469b(obj, this.f320890d);
    }
}
