package jt3;

import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;

/* compiled from: ObservableFromUnsafeSource.java */
/* renamed from: jt3.k1 */
/* loaded from: classes11.dex */
public final class C38052k1<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146647d;

    public C38052k1(InterfaceC80854v<T> interfaceC80854v) {
        this.f146647d = interfaceC80854v;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146647d.subscribe(interfaceC80856x);
    }
}
