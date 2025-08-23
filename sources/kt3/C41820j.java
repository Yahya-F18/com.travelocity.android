package kt3;

import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import xs3.InterfaceC83962c;

/* compiled from: SingleJust.java */
/* renamed from: kt3.j */
/* loaded from: classes11.dex */
public final class C41820j<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final T f166059d;

    public C41820j(T t14) {
        this.f166059d = t14;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        interfaceC80832a0.onSubscribe(InterfaceC83962c.m264285i());
        interfaceC80832a0.onSuccess(this.f166059d);
    }
}
