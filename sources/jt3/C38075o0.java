package jt3;

import et3.C25673n;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableDoOnLifecycle.java */
/* renamed from: jt3.o0 */
/* loaded from: classes11.dex */
public final class C38075o0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88517g<? super InterfaceC83962c> f146941e;

    /* renamed from: f */
    public final InterfaceC88511a f146942f;

    public C38075o0(AbstractC80849q<T> abstractC80849q, InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        super(abstractC80849q);
        this.f146941e = interfaceC88517g;
        this.f146942f = interfaceC88511a;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new C25673n(interfaceC80856x, this.f146941e, this.f146942f));
    }
}
