package et3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.InterfaceC80835c;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: CallbackCompletableObserver.java */
/* renamed from: et3.j */
/* loaded from: classes11.dex */
public final class C25669j extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c, InterfaceC83962c {
    private static final long serialVersionUID = -4361286194466301354L;

    /* renamed from: d */
    public final InterfaceC88517g<? super Throwable> f92776d;

    /* renamed from: e */
    public final InterfaceC88511a f92777e;

    public C25669j(InterfaceC88517g<? super Throwable> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        this.f92776d = interfaceC88517g;
        this.f92777e = interfaceC88511a;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get() == EnumC5403c.DISPOSED;
    }

    @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
    public void onComplete() {
        try {
            this.f92777e.run();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
        lazySet(EnumC5403c.DISPOSED);
    }

    @Override // ws3.InterfaceC80835c
    public void onError(Throwable th4) {
        try {
            this.f92776d.accept(th4);
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(th5);
        }
        lazySet(EnumC5403c.DISPOSED);
    }

    @Override // ws3.InterfaceC80835c
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this, interfaceC83962c);
    }
}
