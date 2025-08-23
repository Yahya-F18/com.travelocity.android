package jt3;

import java.util.concurrent.atomic.AtomicBoolean;
import vt3.AbstractC78335e;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableWindowSubscribeIntercept.java */
/* renamed from: jt3.l4 */
/* loaded from: classes11.dex */
public final class C38061l4<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final AbstractC78335e<T> f146734d;

    /* renamed from: e */
    public final AtomicBoolean f146735e = new AtomicBoolean();

    public C38061l4(AbstractC78335e<T> abstractC78335e) {
        this.f146734d = abstractC78335e;
    }

    /* renamed from: a */
    public boolean m114076a() {
        return !this.f146735e.get() && this.f146735e.compareAndSet(false, true);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146734d.subscribe(interfaceC80856x);
        this.f146735e.set(true);
    }
}
