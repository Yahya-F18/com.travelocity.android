package et3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: LambdaObserver.java */
/* renamed from: et3.s */
/* loaded from: classes11.dex */
public final class C25678s<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {
    private static final long serialVersionUID = -7251123623727029452L;

    /* renamed from: d */
    public final InterfaceC88517g<? super T> f92799d;

    /* renamed from: e */
    public final InterfaceC88517g<? super Throwable> f92800e;

    /* renamed from: f */
    public final InterfaceC88511a f92801f;

    /* renamed from: g */
    public final InterfaceC88517g<? super InterfaceC83962c> f92802g;

    public C25678s(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a, InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g3) {
        this.f92799d = interfaceC88517g;
        this.f92800e = interfaceC88517g2;
        this.f92801f = interfaceC88511a;
        this.f92802g = interfaceC88517g3;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get() == EnumC5403c.DISPOSED;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(EnumC5403c.DISPOSED);
        try {
            this.f92801f.run();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (isDisposed()) {
            C74134a.m233755t(th4);
            return;
        }
        lazySet(EnumC5403c.DISPOSED);
        try {
            this.f92800e.accept(th4);
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(new CompositeException(th4, th5));
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (isDisposed()) {
            return;
        }
        try {
            this.f92799d.accept(t14);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            get().dispose();
            onError(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (EnumC5403c.m25109s(this, interfaceC83962c)) {
            try {
                this.f92802g.accept(this);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                interfaceC83962c.dispose();
                onError(th4);
            }
        }
    }
}
