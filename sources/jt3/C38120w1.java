package jt3;

import at3.EnumC5403c;
import ws3.AbstractC80842j;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableLastMaybe.java */
/* renamed from: jt3.w1 */
/* loaded from: classes11.dex */
public final class C38120w1<T> extends AbstractC80842j<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147406d;

    /* compiled from: ObservableLastMaybe.java */
    /* renamed from: jt3.w1$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80843k<? super T> f147407d;

        /* renamed from: e */
        public InterfaceC83962c f147408e;

        /* renamed from: f */
        public T f147409f;

        public a(InterfaceC80843k<? super T> interfaceC80843k) {
            this.f147407d = interfaceC80843k;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147408e.dispose();
            this.f147408e = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147408e == EnumC5403c.DISPOSED;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147408e = EnumC5403c.DISPOSED;
            T t14 = this.f147409f;
            if (t14 == null) {
                this.f147407d.onComplete();
            } else {
                this.f147409f = null;
                this.f147407d.onSuccess(t14);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147408e = EnumC5403c.DISPOSED;
            this.f147409f = null;
            this.f147407d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147409f = t14;
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147408e, interfaceC83962c)) {
                this.f147408e = interfaceC83962c;
                this.f147407d.onSubscribe(this);
            }
        }
    }

    public C38120w1(InterfaceC80854v<T> interfaceC80854v) {
        this.f147406d = interfaceC80854v;
    }

    @Override // ws3.AbstractC80842j
    /* renamed from: e */
    public void mo97938e(InterfaceC80843k<? super T> interfaceC80843k) {
        this.f147406d.subscribe(new a(interfaceC80843k));
    }
}
