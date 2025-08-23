package jt3;

import at3.EnumC5403c;
import java.util.NoSuchElementException;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableLastSingle.java */
/* renamed from: jt3.x1 */
/* loaded from: classes11.dex */
public final class C38125x1<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147436d;

    /* renamed from: e */
    public final T f147437e;

    /* compiled from: ObservableLastSingle.java */
    /* renamed from: jt3.x1$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f147438d;

        /* renamed from: e */
        public final T f147439e;

        /* renamed from: f */
        public InterfaceC83962c f147440f;

        /* renamed from: g */
        public T f147441g;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, T t14) {
            this.f147438d = interfaceC80832a0;
            this.f147439e = t14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147440f.dispose();
            this.f147440f = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147440f == EnumC5403c.DISPOSED;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147440f = EnumC5403c.DISPOSED;
            T t14 = this.f147441g;
            if (t14 != null) {
                this.f147441g = null;
                this.f147438d.onSuccess(t14);
                return;
            }
            T t15 = this.f147439e;
            if (t15 != null) {
                this.f147438d.onSuccess(t15);
            } else {
                this.f147438d.onError(new NoSuchElementException());
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147440f = EnumC5403c.DISPOSED;
            this.f147441g = null;
            this.f147438d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147441g = t14;
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147440f, interfaceC83962c)) {
                this.f147440f = interfaceC83962c;
                this.f147438d.onSubscribe(this);
            }
        }
    }

    public C38125x1(InterfaceC80854v<T> interfaceC80854v, T t14) {
        this.f147436d = interfaceC80854v;
        this.f147437e = t14;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f147436d.subscribe(new a(interfaceC80832a0, this.f147437e));
    }
}
