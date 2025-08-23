package et3;

import at3.EnumC5403c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import pt3.EnumC60989m;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: BlockingObserver.java */
/* renamed from: et3.i */
/* loaded from: classes11.dex */
public final class C25668i<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {

    /* renamed from: e */
    public static final Object f92774e = new Object();
    private static final long serialVersionUID = -4875965440900746268L;

    /* renamed from: d */
    public final Queue<Object> f92775d;

    public C25668i(Queue<Object> queue) {
        this.f92775d = queue;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        if (EnumC5403c.m25104a(this)) {
            this.f92775d.offer(f92774e);
        }
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get() == EnumC5403c.DISPOSED;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        this.f92775d.offer(EnumC60989m.m190470i());
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        this.f92775d.offer(EnumC60989m.m190472m(th4));
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        this.f92775d.offer(EnumC60989m.m190477t(t14));
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this, interfaceC83962c);
    }
}
