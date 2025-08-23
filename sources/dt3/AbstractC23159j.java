package dt3;

import at3.EnumC5403c;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableStageObserver.java */
/* renamed from: dt3.j */
/* loaded from: classes11.dex */
public abstract class AbstractC23159j<T> extends CompletableFuture<T> implements InterfaceC80856x<T> {

    /* renamed from: d */
    public final AtomicReference<InterfaceC83962c> f80729d = new AtomicReference<>();

    /* renamed from: e */
    public T f80730e;

    /* renamed from: a */
    public final void m67817a() {
        this.f80730e = null;
        this.f80729d.lazySet(EnumC5403c.DISPOSED);
    }

    /* renamed from: b */
    public final void m67818b() {
        EnumC5403c.m25104a(this.f80729d);
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z14) {
        m67818b();
        return super.cancel(z14);
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean complete(T t14) {
        m67818b();
        return super.complete(t14);
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean completeExceptionally(Throwable th4) {
        m67818b();
        return super.completeExceptionally(th4);
    }

    @Override // ws3.InterfaceC80856x
    public final void onError(Throwable th4) {
        m67817a();
        if (completeExceptionally(th4)) {
            return;
        }
        C74134a.m233755t(th4);
    }

    @Override // ws3.InterfaceC80856x
    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this.f80729d, interfaceC83962c);
    }
}
