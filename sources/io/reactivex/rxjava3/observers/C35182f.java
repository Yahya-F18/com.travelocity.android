package io.reactivex.rxjava3.observers;

import at3.EnumC5403c;
import pt3.C60977a;
import pt3.C60986j;
import pt3.EnumC60989m;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: SerializedObserver.java */
/* renamed from: io.reactivex.rxjava3.observers.f */
/* loaded from: classes11.dex */
public final class C35182f<T> implements InterfaceC80856x<T>, InterfaceC83962c {

    /* renamed from: d */
    public final InterfaceC80856x<? super T> f134195d;

    /* renamed from: e */
    public final boolean f134196e;

    /* renamed from: f */
    public InterfaceC83962c f134197f;

    /* renamed from: g */
    public boolean f134198g;

    /* renamed from: h */
    public C60977a<Object> f134199h;

    /* renamed from: i */
    public volatile boolean f134200i;

    public C35182f(InterfaceC80856x<? super T> interfaceC80856x) {
        this(interfaceC80856x, false);
    }

    /* renamed from: a */
    public void m105291a() {
        C60977a<Object> c60977a;
        do {
            synchronized (this) {
                try {
                    c60977a = this.f134199h;
                    if (c60977a == null) {
                        this.f134198g = false;
                        return;
                    }
                    this.f134199h = null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        } while (!c60977a.m190427a(this.f134195d));
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        this.f134200i = true;
        this.f134197f.dispose();
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f134197f.isDisposed();
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f134200i) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f134200i) {
                    return;
                }
                if (!this.f134198g) {
                    this.f134200i = true;
                    this.f134198g = true;
                    this.f134195d.onComplete();
                } else {
                    C60977a<Object> c60977a = this.f134199h;
                    if (c60977a == null) {
                        c60977a = new C60977a<>(4);
                        this.f134199h = c60977a;
                    }
                    c60977a.m190428b(EnumC60989m.m190470i());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (this.f134200i) {
            C74134a.m233755t(th4);
            return;
        }
        synchronized (this) {
            try {
                boolean z14 = true;
                if (!this.f134200i) {
                    if (this.f134198g) {
                        this.f134200i = true;
                        C60977a<Object> c60977a = this.f134199h;
                        if (c60977a == null) {
                            c60977a = new C60977a<>(4);
                            this.f134199h = c60977a;
                        }
                        Object objM190472m = EnumC60989m.m190472m(th4);
                        if (this.f134196e) {
                            c60977a.m190428b(objM190472m);
                        } else {
                            c60977a.m190430d(objM190472m);
                        }
                        return;
                    }
                    this.f134200i = true;
                    this.f134198g = true;
                    z14 = false;
                }
                if (z14) {
                    C74134a.m233755t(th4);
                } else {
                    this.f134195d.onError(th4);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f134200i) {
            return;
        }
        if (t14 == null) {
            this.f134197f.dispose();
            onError(C60986j.m190454b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f134200i) {
                    return;
                }
                if (!this.f134198g) {
                    this.f134198g = true;
                    this.f134195d.onNext(t14);
                    m105291a();
                } else {
                    C60977a<Object> c60977a = this.f134199h;
                    if (c60977a == null) {
                        c60977a = new C60977a<>(4);
                        this.f134199h = c60977a;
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
        if (EnumC5403c.m25111u(this.f134197f, interfaceC83962c)) {
            this.f134197f = interfaceC83962c;
            this.f134195d.onSubscribe(this);
        }
    }

    public C35182f(InterfaceC80856x<? super T> interfaceC80856x, boolean z14) {
        this.f134195d = interfaceC80856x;
        this.f134196e = z14;
    }
}
