package jt3;

import at3.EnumC5404d;
import pt3.C60986j;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableError.java */
/* renamed from: jt3.t0 */
/* loaded from: classes11.dex */
public final class C38104t0<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC88528r<? extends Throwable> f147206d;

    public C38104t0(InterfaceC88528r<? extends Throwable> interfaceC88528r) {
        this.f147206d = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        try {
            th = (Throwable) C60986j.m190455c(this.f147206d.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th4) {
            th = th4;
            C86095a.m270326b(th);
        }
        EnumC5404d.m25115r(th, interfaceC80856x);
    }
}
