package jt3;

import jt3.C38000b3;
import st3.InterfaceC69714e;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableJust.java */
/* renamed from: jt3.v1 */
/* loaded from: classes11.dex */
public final class C38115v1<T> extends AbstractC80849q<T> implements InterfaceC69714e<T> {

    /* renamed from: d */
    public final T f147347d;

    public C38115v1(T t14) {
        this.f147347d = t14;
    }

    @Override // st3.InterfaceC69714e, zs3.InterfaceC88528r
    public T get() {
        return this.f147347d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C38000b3.a aVar = new C38000b3.a(interfaceC80856x, this.f147347d);
        interfaceC80856x.onSubscribe(aVar);
        aVar.run();
    }
}
