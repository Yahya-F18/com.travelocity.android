package jt3;

import et3.C25671l;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import pt3.C60986j;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import ys3.C86095a;

/* compiled from: ObservableFromFuture.java */
/* renamed from: jt3.f1 */
/* loaded from: classes11.dex */
public final class C38022f1<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final Future<? extends T> f146466d;

    /* renamed from: e */
    public final long f146467e;

    /* renamed from: f */
    public final TimeUnit f146468f;

    public C38022f1(Future<? extends T> future, long j14, TimeUnit timeUnit) {
        this.f146466d = future;
        this.f146467e = j14;
        this.f146468f = timeUnit;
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
            TimeUnit timeUnit = this.f146468f;
            c25671l.m76287c(C60986j.m190455c(timeUnit != null ? this.f146466d.get(this.f146467e, timeUnit) : this.f146466d.get(), "Future returned a null value."));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (c25671l.isDisposed()) {
                return;
            }
            interfaceC80856x.onError(th4);
        }
    }
}
