package jt3;

import at3.EnumC5404d;
import java.util.Objects;
import jt3.C38083p2;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ys3.C86095a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88528r;

/* compiled from: ObservableReduceWithSingle.java */
/* renamed from: jt3.q2 */
/* loaded from: classes11.dex */
public final class C38089q2<T, R> extends AbstractC80858z<R> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147047d;

    /* renamed from: e */
    public final InterfaceC88528r<R> f147048e;

    /* renamed from: f */
    public final InterfaceC88513c<R, ? super T, R> f147049f;

    public C38089q2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88528r<R> interfaceC88528r, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        this.f147047d = interfaceC80854v;
        this.f147048e = interfaceC88528r;
        this.f147049f = interfaceC88513c;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super R> interfaceC80832a0) {
        try {
            R r14 = this.f147048e.get();
            Objects.requireNonNull(r14, "The seedSupplier returned a null value");
            this.f147047d.subscribe(new C38083p2.a(interfaceC80832a0, this.f147049f, r14));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25116s(th4, interfaceC80832a0);
        }
    }
}
