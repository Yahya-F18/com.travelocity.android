package jt3;

import at3.EnumC5404d;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableNever.java */
/* renamed from: jt3.f2 */
/* loaded from: classes11.dex */
public final class C38023f2 extends AbstractC80849q<Object> {

    /* renamed from: d */
    public static final AbstractC80849q<Object> f146469d = new C38023f2();

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Object> interfaceC80856x) {
        interfaceC80856x.onSubscribe(EnumC5404d.NEVER);
    }
}
