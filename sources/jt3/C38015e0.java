package jt3;

import at3.EnumC5404d;
import java.util.Objects;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableDefer.java */
/* renamed from: jt3.e0 */
/* loaded from: classes11.dex */
public final class C38015e0<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC88528r<? extends InterfaceC80854v<? extends T>> f146409d;

    public C38015e0(InterfaceC88528r<? extends InterfaceC80854v<? extends T>> interfaceC88528r) {
        this.f146409d = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        try {
            InterfaceC80854v<? extends T> interfaceC80854v = this.f146409d.get();
            Objects.requireNonNull(interfaceC80854v, "The supplier returned a null ObservableSource");
            interfaceC80854v.subscribe(interfaceC80856x);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
