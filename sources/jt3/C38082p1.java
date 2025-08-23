package jt3;

import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableIgnoreElements.java */
/* renamed from: jt3.p1 */
/* loaded from: classes11.dex */
public final class C38082p1<T> extends AbstractC37990a<T, T> {
    public C38082p1(InterfaceC80854v<T> interfaceC80854v) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x));
    }

    /* compiled from: ObservableIgnoreElements.java */
    /* renamed from: jt3.p1$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147000d;

        /* renamed from: e */
        public InterfaceC83962c f147001e;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f147000d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147001e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147001e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147000d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147000d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147001e = interfaceC83962c;
            this.f147000d.onSubscribe(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
        }
    }
}
