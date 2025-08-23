package kt3;

import at3.EnumC5404d;
import pt3.C60986j;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: SingleError.java */
/* renamed from: kt3.f */
/* loaded from: classes11.dex */
public final class C41816f<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC88528r<? extends Throwable> f166050d;

    public C41816f(InterfaceC88528r<? extends Throwable> interfaceC88528r) {
        this.f166050d = interfaceC88528r;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        try {
            th = (Throwable) C60986j.m190455c(this.f166050d.get(), "Supplier returned a null Throwable.");
        } catch (Throwable th4) {
            th = th4;
            C86095a.m270326b(th);
        }
        EnumC5404d.m25116s(th, interfaceC80832a0);
    }
}
