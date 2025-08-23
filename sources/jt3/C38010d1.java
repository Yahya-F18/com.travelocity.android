package jt3;

import et3.C25671l;
import java.util.concurrent.Callable;
import pt3.C60986j;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableFromCallable.java */
/* renamed from: jt3.d1 */
/* loaded from: classes11.dex */
public final class C38010d1<T> extends AbstractC80849q<T> implements InterfaceC88528r<T> {

    /* renamed from: d */
    public final Callable<? extends T> f146376d;

    public C38010d1(Callable<? extends T> callable) {
        this.f146376d = callable;
    }

    @Override // zs3.InterfaceC88528r
    public T get() throws Throwable {
        return (T) C60986j.m190455c(this.f146376d.call(), "The Callable returned a null value.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C25671l c25671l = new C25671l(interfaceC80856x);
        interfaceC80856x.onSubscribe(c25671l);
        if (c25671l.isDisposed()) {
            return;
        }
        try {
            c25671l.m76287c(C60986j.m190455c(this.f146376d.call(), "Callable returned a null value."));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (c25671l.isDisposed()) {
                C74134a.m233755t(th4);
            } else {
                interfaceC80856x.onError(th4);
            }
        }
    }
}
