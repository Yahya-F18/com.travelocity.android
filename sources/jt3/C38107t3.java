package jt3;

import at3.EnumC5403c;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTakeLastOne.java */
/* renamed from: jt3.t3 */
/* loaded from: classes11.dex */
public final class C38107t3<T> extends AbstractC37990a<T, T> {

    /* compiled from: ObservableTakeLastOne.java */
    /* renamed from: jt3.t3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147219d;

        /* renamed from: e */
        public InterfaceC83962c f147220e;

        /* renamed from: f */
        public T f147221f;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f147219d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114186a() {
            T t14 = this.f147221f;
            if (t14 != null) {
                this.f147221f = null;
                this.f147219d.onNext(t14);
            }
            this.f147219d.onComplete();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147221f = null;
            this.f147220e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147220e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            m114186a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147221f = null;
            this.f147219d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147221f = t14;
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147220e, interfaceC83962c)) {
                this.f147220e = interfaceC83962c;
                this.f147219d.onSubscribe(this);
            }
        }
    }

    public C38107t3(InterfaceC80854v<T> interfaceC80854v) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x));
    }
}
