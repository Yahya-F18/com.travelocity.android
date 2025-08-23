package et3;

import tt3.C74134a;
import ws3.InterfaceC80856x;

/* compiled from: DeferredScalarDisposable.java */
/* renamed from: et3.l */
/* loaded from: classes11.dex */
public class C25671l<T> extends AbstractC25662c<T> {
    private static final long serialVersionUID = -5502432239815349361L;

    /* renamed from: d */
    public final InterfaceC80856x<? super T> f92780d;

    /* renamed from: e */
    public T f92781e;

    public C25671l(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f92780d = interfaceC80856x;
    }

    /* renamed from: a */
    public final void m76286a() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.f92780d.onComplete();
    }

    @Override // st3.InterfaceC69712c
    /* renamed from: b */
    public final int mo25117b(int i14) {
        if ((i14 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    /* renamed from: c */
    public final void m76287c(T t14) {
        int i14 = get();
        if ((i14 & 54) != 0) {
            return;
        }
        InterfaceC80856x<? super T> interfaceC80856x = this.f92780d;
        if (i14 == 8) {
            this.f92781e = t14;
            lazySet(16);
            interfaceC80856x.onNext(null);
        } else {
            lazySet(2);
            interfaceC80856x.onNext(t14);
        }
        if (get() != 4) {
            interfaceC80856x.onComplete();
        }
    }

    @Override // st3.InterfaceC69716g
    public final void clear() {
        lazySet(32);
        this.f92781e = null;
    }

    /* renamed from: d */
    public final void m76288d(Throwable th4) {
        if ((get() & 54) != 0) {
            C74134a.m233755t(th4);
        } else {
            lazySet(2);
            this.f92780d.onError(th4);
        }
    }

    public void dispose() {
        set(4);
        this.f92781e = null;
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // st3.InterfaceC69716g
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // st3.InterfaceC69716g
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t14 = this.f92781e;
        this.f92781e = null;
        lazySet(32);
        return t14;
    }
}
