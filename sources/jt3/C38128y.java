package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80849q;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableConcatWithSingle.java */
/* renamed from: jt3.y */
/* loaded from: classes11.dex */
public final class C38128y<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80834b0<? extends T> f147454e;

    /* compiled from: ObservableConcatWithSingle.java */
    /* renamed from: jt3.y$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC80832a0<T>, InterfaceC83962c {
        private static final long serialVersionUID = -1953724749712440952L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147455d;

        /* renamed from: e */
        public InterfaceC80834b0<? extends T> f147456e;

        /* renamed from: f */
        public boolean f147457f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80834b0<? extends T> interfaceC80834b0) {
            this.f147455d = interfaceC80856x;
            this.f147456e = interfaceC80834b0;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147457f = true;
            EnumC5403c.m25106p(this, null);
            InterfaceC80834b0<? extends T> interfaceC80834b0 = this.f147456e;
            this.f147456e = null;
            interfaceC80834b0.mo255791a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147455d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147455d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (!EnumC5403c.m25109s(this, interfaceC83962c) || this.f147457f) {
                return;
            }
            this.f147455d.onSubscribe(this);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f147455d.onNext(t14);
            this.f147455d.onComplete();
        }
    }

    public C38128y(AbstractC80849q<T> abstractC80849q, InterfaceC80834b0<? extends T> interfaceC80834b0) {
        super(abstractC80849q);
        this.f147454e = interfaceC80834b0;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147454e));
    }
}
