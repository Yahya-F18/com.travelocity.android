package et3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import xs3.InterfaceC83962c;
import xs3.InterfaceC83963d;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: AbstractDisposableAutoRelease.java */
/* renamed from: et3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC25660a extends AtomicReference<InterfaceC83962c> implements InterfaceC83962c {
    private static final long serialVersionUID = 8924480688481408726L;

    /* renamed from: d */
    public final AtomicReference<InterfaceC83963d> f92758d;

    /* renamed from: e */
    public final InterfaceC88517g<? super Throwable> f92759e;

    /* renamed from: f */
    public final InterfaceC88511a f92760f;

    public AbstractC25660a(InterfaceC83963d interfaceC83963d, InterfaceC88517g<? super Throwable> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        this.f92759e = interfaceC88517g;
        this.f92760f = interfaceC88511a;
        this.f92758d = new AtomicReference<>(interfaceC83963d);
    }

    /* renamed from: a */
    public final void m76278a() {
        InterfaceC83963d andSet = this.f92758d.getAndSet(null);
        if (andSet != null) {
            andSet.mo25120c(this);
        }
    }

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        EnumC5403c.m25104a(this);
        m76278a();
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return EnumC5403c.m25105b(get());
    }

    public final void onComplete() {
        InterfaceC83962c interfaceC83962c = get();
        EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
        if (interfaceC83962c != enumC5403c) {
            lazySet(enumC5403c);
            try {
                this.f92760f.run();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(th4);
            }
        }
        m76278a();
    }

    public final void onError(Throwable th4) {
        InterfaceC83962c interfaceC83962c = get();
        EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
        if (interfaceC83962c != enumC5403c) {
            lazySet(enumC5403c);
            try {
                this.f92759e.accept(th4);
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                C74134a.m233755t(new CompositeException(th4, th5));
            }
        } else {
            C74134a.m233755t(th4);
        }
        m76278a();
    }

    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this, interfaceC83962c);
    }
}
