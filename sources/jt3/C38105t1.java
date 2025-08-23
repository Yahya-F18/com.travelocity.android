package jt3;

import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import mt3.C53202p;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableIntervalRange.java */
/* renamed from: jt3.t1 */
/* loaded from: classes11.dex */
public final class C38105t1 extends AbstractC80849q<Long> {

    /* renamed from: d */
    public final AbstractC80857y f147207d;

    /* renamed from: e */
    public final long f147208e;

    /* renamed from: f */
    public final long f147209f;

    /* renamed from: g */
    public final long f147210g;

    /* renamed from: h */
    public final long f147211h;

    /* renamed from: i */
    public final TimeUnit f147212i;

    /* compiled from: ObservableIntervalRange.java */
    /* renamed from: jt3.t1$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;

        /* renamed from: d */
        public final InterfaceC80856x<? super Long> f147213d;

        /* renamed from: e */
        public final long f147214e;

        /* renamed from: f */
        public long f147215f;

        public a(InterfaceC80856x<? super Long> interfaceC80856x, long j14, long j15) {
            this.f147213d = interfaceC80856x;
            this.f147215f = j14;
            this.f147214e = j15;
        }

        /* renamed from: a */
        public void m114184a(InterfaceC83962c interfaceC83962c) {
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
            if (isDisposed()) {
                return;
            }
            long j14 = this.f147215f;
            this.f147213d.onNext(Long.valueOf(j14));
            if (j14 != this.f147214e) {
                this.f147215f = j14 + 1;
                return;
            }
            if (!isDisposed()) {
                this.f147213d.onComplete();
            }
            EnumC5403c.m25104a(this);
        }
    }

    public C38105t1(long j14, long j15, long j16, long j17, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        this.f147210g = j16;
        this.f147211h = j17;
        this.f147212i = timeUnit;
        this.f147207d = abstractC80857y;
        this.f147208e = j14;
        this.f147209f = j15;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Long> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f147208e, this.f147209f);
        interfaceC80856x.onSubscribe(aVar);
        AbstractC80857y abstractC80857y = this.f147207d;
        if (!(abstractC80857y instanceof C53202p)) {
            aVar.m114184a(abstractC80857y.mo166884g(aVar, this.f147210g, this.f147211h, this.f147212i));
            return;
        }
        AbstractC80857y.c cVarMo84788c = abstractC80857y.mo84788c();
        aVar.m114184a(cVarMo84788c);
        cVarMo84788c.m255831d(aVar, this.f147210g, this.f147211h, this.f147212i);
    }
}
