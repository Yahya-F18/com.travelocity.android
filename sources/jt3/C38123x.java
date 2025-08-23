package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80849q;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableConcatWithMaybe.java */
/* renamed from: jt3.x */
/* loaded from: classes11.dex */
public final class C38123x<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80844l<? extends T> f147421e;

    /* compiled from: ObservableConcatWithMaybe.java */
    /* renamed from: jt3.x$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC80843k<T>, InterfaceC83962c {
        private static final long serialVersionUID = -1953724749712440952L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147422d;

        /* renamed from: e */
        public InterfaceC80844l<? extends T> f147423e;

        /* renamed from: f */
        public boolean f147424f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80844l<? extends T> interfaceC80844l) {
            this.f147422d = interfaceC80856x;
            this.f147423e = interfaceC80844l;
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
            if (this.f147424f) {
                this.f147422d.onComplete();
                return;
            }
            this.f147424f = true;
            EnumC5403c.m25106p(this, null);
            InterfaceC80844l<? extends T> interfaceC80844l = this.f147423e;
            this.f147423e = null;
            interfaceC80844l.mo255813a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147422d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147422d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (!EnumC5403c.m25109s(this, interfaceC83962c) || this.f147424f) {
                return;
            }
            this.f147422d.onSubscribe(this);
        }

        @Override // ws3.InterfaceC80843k
        public void onSuccess(T t14) {
            this.f147422d.onNext(t14);
            this.f147422d.onComplete();
        }
    }

    public C38123x(AbstractC80849q<T> abstractC80849q, InterfaceC80844l<? extends T> interfaceC80844l) {
        super(abstractC80849q);
        this.f147421e = interfaceC80844l;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147421e));
    }
}
