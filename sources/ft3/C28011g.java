package ft3;

import jt3.C38016e1;
import ws3.AbstractC80849q;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80856x;

/* compiled from: CompletableToObservable.java */
/* renamed from: ft3.g */
/* loaded from: classes11.dex */
public final class C28011g<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80836d f103826d;

    public C28011g(InterfaceC80836d interfaceC80836d) {
        this.f103826d = interfaceC80836d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f103826d.mo255785a(new C38016e1.a(interfaceC80856x));
    }
}
