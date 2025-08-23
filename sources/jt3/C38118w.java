package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableConcatWithCompletable.java */
/* renamed from: jt3.w */
/* loaded from: classes11.dex */
public final class C38118w<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80836d f147392e;

    /* compiled from: ObservableConcatWithCompletable.java */
    /* renamed from: jt3.w$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC80835c, InterfaceC83962c {
        private static final long serialVersionUID = -1953724749712440952L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147393d;

        /* renamed from: e */
        public InterfaceC80836d f147394e;

        /* renamed from: f */
        public boolean f147395f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80836d interfaceC80836d) {
            this.f147393d = interfaceC80856x;
            this.f147394e = interfaceC80836d;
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
            if (this.f147395f) {
                this.f147393d.onComplete();
                return;
            }
            this.f147395f = true;
            EnumC5403c.m25106p(this, null);
            InterfaceC80836d interfaceC80836d = this.f147394e;
            this.f147394e = null;
            interfaceC80836d.mo255785a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147393d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147393d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (!EnumC5403c.m25109s(this, interfaceC83962c) || this.f147395f) {
                return;
            }
            this.f147393d.onSubscribe(this);
        }
    }

    public C38118w(AbstractC80849q<T> abstractC80849q, InterfaceC80836d interfaceC80836d) {
        super(abstractC80849q);
        this.f147392e = interfaceC80836d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147392e));
    }
}
