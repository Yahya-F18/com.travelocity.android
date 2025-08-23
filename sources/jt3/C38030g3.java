package jt3;

import io.reactivex.rxjava3.observers.C35182f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableSerialized.java */
/* renamed from: jt3.g3 */
/* loaded from: classes11.dex */
public final class C38030g3<T> extends AbstractC37990a<T, T> {
    public C38030g3(AbstractC80849q<T> abstractC80849q) {
        super(abstractC80849q);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new C35182f(interfaceC80856x));
    }
}
