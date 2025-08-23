package et3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.InterfaceC80832a0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: ConsumerSingleObserver.java */
/* renamed from: et3.k */
/* loaded from: classes11.dex */
public final class C25670k<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<T>, InterfaceC83962c {
    private static final long serialVersionUID = -7012088219455310787L;

    /* renamed from: d */
    public final InterfaceC88517g<? super T> f92778d;

    /* renamed from: e */
    public final InterfaceC88517g<? super Throwable> f92779e;

    public C25670k(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2) {
        this.f92778d = interfaceC88517g;
        this.f92779e = interfaceC88517g2;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get() == EnumC5403c.DISPOSED;
    }

    @Override // ws3.InterfaceC80832a0
    public void onError(Throwable th4) {
        lazySet(EnumC5403c.DISPOSED);
        try {
            this.f92779e.accept(th4);
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(new CompositeException(th4, th5));
        }
    }

    @Override // ws3.InterfaceC80832a0
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this, interfaceC83962c);
    }

    @Override // ws3.InterfaceC80832a0
    public void onSuccess(T t14) {
        lazySet(EnumC5403c.DISPOSED);
        try {
            this.f92778d.accept(t14);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
    }
}
