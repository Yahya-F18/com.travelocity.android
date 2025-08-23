package jt3;

import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import mt3.C53202p;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableInterval.java */
/* renamed from: jt3.s1 */
/* loaded from: classes11.dex */
public final class C38100s1 extends AbstractC80849q<Long> {

    /* renamed from: d */
    public final AbstractC80857y f147161d;

    /* renamed from: e */
    public final long f147162e;

    /* renamed from: f */
    public final long f147163f;

    /* renamed from: g */
    public final TimeUnit f147164g;

    /* compiled from: ObservableInterval.java */
    /* renamed from: jt3.s1$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 346773832286157679L;

        /* renamed from: d */
        public final InterfaceC80856x<? super Long> f147165d;

        /* renamed from: e */
        public long f147166e;

        public a(InterfaceC80856x<? super Long> interfaceC80856x) {
            this.f147165d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114177a(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == EnumC5403c.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != EnumC5403c.DISPOSED) {
                InterfaceC80856x<? super Long> interfaceC80856x = this.f147165d;
                long j14 = this.f147166e;
                this.f147166e = 1 + j14;
                interfaceC80856x.onNext(Long.valueOf(j14));
            }
        }
    }

    public C38100s1(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        this.f147162e = j14;
        this.f147163f = j15;
        this.f147164g = timeUnit;
        this.f147161d = abstractC80857y;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Long> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        AbstractC80857y abstractC80857y = this.f147161d;
        if (!(abstractC80857y instanceof C53202p)) {
            aVar.m114177a(abstractC80857y.mo166884g(aVar, this.f147162e, this.f147163f, this.f147164g));
            return;
        }
        AbstractC80857y.c cVarMo84788c = abstractC80857y.mo84788c();
        aVar.m114177a(cVarMo84788c);
        cVarMo84788c.m255831d(aVar, this.f147162e, this.f147163f, this.f147164g);
    }
}
