package io.reactivex.rxjava3.observers;

import at3.EnumC5403c;
import at3.EnumC5404d;
import io.reactivex.rxjava3.exceptions.CompositeException;
import pt3.C60986j;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: SafeObserver.java */
/* renamed from: io.reactivex.rxjava3.observers.e */
/* loaded from: classes11.dex */
public final class C35181e<T> implements InterfaceC80856x<T>, InterfaceC83962c {

    /* renamed from: d */
    public final InterfaceC80856x<? super T> f134192d;

    /* renamed from: e */
    public InterfaceC83962c f134193e;

    /* renamed from: f */
    public boolean f134194f;

    public C35181e(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f134192d = interfaceC80856x;
    }

    /* renamed from: a */
    public void m105289a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f134192d.onSubscribe(EnumC5404d.INSTANCE);
            try {
                this.f134192d.onError(nullPointerException);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(new CompositeException(nullPointerException, th4));
            }
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(new CompositeException(nullPointerException, th5));
        }
    }

    /* renamed from: b */
    public void m105290b() {
        this.f134194f = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f134192d.onSubscribe(EnumC5404d.INSTANCE);
            try {
                this.f134192d.onError(nullPointerException);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(new CompositeException(nullPointerException, th4));
            }
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(new CompositeException(nullPointerException, th5));
        }
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        this.f134193e.dispose();
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f134193e.isDisposed();
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f134194f) {
            return;
        }
        this.f134194f = true;
        if (this.f134193e == null) {
            m105289a();
            return;
        }
        try {
            this.f134192d.onComplete();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (this.f134194f) {
            C74134a.m233755t(th4);
            return;
        }
        this.f134194f = true;
        if (this.f134193e != null) {
            if (th4 == null) {
                th4 = C60986j.m190454b("onError called with a null Throwable.");
            }
            try {
                this.f134192d.onError(th4);
                return;
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                C74134a.m233755t(new CompositeException(th4, th5));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f134192d.onSubscribe(EnumC5404d.INSTANCE);
            try {
                this.f134192d.onError(new CompositeException(th4, nullPointerException));
            } catch (Throwable th6) {
                C86095a.m270326b(th6);
                C74134a.m233755t(new CompositeException(th4, nullPointerException, th6));
            }
        } catch (Throwable th7) {
            C86095a.m270326b(th7);
            C74134a.m233755t(new CompositeException(th4, nullPointerException, th7));
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f134194f) {
            return;
        }
        if (this.f134193e == null) {
            m105290b();
            return;
        }
        if (t14 == null) {
            NullPointerException nullPointerExceptionM190454b = C60986j.m190454b("onNext called with a null value.");
            try {
                this.f134193e.dispose();
                onError(nullPointerExceptionM190454b);
                return;
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                onError(new CompositeException(nullPointerExceptionM190454b, th4));
                return;
            }
        }
        try {
            this.f134192d.onNext(t14);
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            try {
                this.f134193e.dispose();
                onError(th5);
            } catch (Throwable th6) {
                C86095a.m270326b(th6);
                onError(new CompositeException(th5, th6));
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (EnumC5403c.m25111u(this.f134193e, interfaceC83962c)) {
            this.f134193e = interfaceC83962c;
            try {
                this.f134192d.onSubscribe(this);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f134194f = true;
                try {
                    interfaceC83962c.dispose();
                    C74134a.m233755t(th4);
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    C74134a.m233755t(new CompositeException(th4, th5));
                }
            }
        }
    }
}
