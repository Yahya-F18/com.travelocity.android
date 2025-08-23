package jt3;

import ct3.C20655b;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableFromAction.java */
/* renamed from: jt3.b1 */
/* loaded from: classes11.dex */
public final class C37998b1<T> extends AbstractC80849q<T> implements InterfaceC88528r<T> {

    /* renamed from: d */
    public final InterfaceC88511a f146274d;

    public C37998b1(InterfaceC88511a interfaceC88511a) {
        this.f146274d = interfaceC88511a;
    }

    @Override // zs3.InterfaceC88528r
    public T get() throws Throwable {
        this.f146274d.run();
        return null;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C20655b c20655b = new C20655b();
        interfaceC80856x.onSubscribe(c20655b);
        if (c20655b.isDisposed()) {
            return;
        }
        try {
            this.f146274d.run();
            if (c20655b.isDisposed()) {
                return;
            }
            interfaceC80856x.onComplete();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (c20655b.isDisposed()) {
                C74134a.m233755t(th4);
            } else {
                interfaceC80856x.onError(th4);
            }
        }
    }
}
