package jt3;

import at3.EnumC5403c;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableCount.java */
/* renamed from: jt3.z */
/* loaded from: classes11.dex */
public final class C38133z<T> extends AbstractC37990a<T, Long> {

    /* compiled from: ObservableCount.java */
    /* renamed from: jt3.z$a */
    public static final class a implements InterfaceC80856x<Object>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super Long> f147491d;

        /* renamed from: e */
        public InterfaceC83962c f147492e;

        /* renamed from: f */
        public long f147493f;

        public a(InterfaceC80856x<? super Long> interfaceC80856x) {
            this.f147491d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147492e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147492e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147491d.onNext(Long.valueOf(this.f147493f));
            this.f147491d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147491d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            this.f147493f++;
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147492e, interfaceC83962c)) {
                this.f147492e = interfaceC83962c;
                this.f147491d.onSubscribe(this);
            }
        }
    }

    public C38133z(InterfaceC80854v<T> interfaceC80854v) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Long> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x));
    }
}
