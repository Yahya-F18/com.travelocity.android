package jt3;

import at3.EnumC5403c;
import ct3.InterfaceC20656c;
import tt3.C74134a;
import ws3.AbstractC80842j;
import ws3.AbstractC80849q;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableElementAtMaybe.java */
/* renamed from: jt3.q0 */
/* loaded from: classes11.dex */
public final class C38087q0<T> extends AbstractC80842j<T> implements InterfaceC20656c<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147037d;

    /* renamed from: e */
    public final long f147038e;

    /* compiled from: ObservableElementAtMaybe.java */
    /* renamed from: jt3.q0$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80843k<? super T> f147039d;

        /* renamed from: e */
        public final long f147040e;

        /* renamed from: f */
        public InterfaceC83962c f147041f;

        /* renamed from: g */
        public long f147042g;

        /* renamed from: h */
        public boolean f147043h;

        public a(InterfaceC80843k<? super T> interfaceC80843k, long j14) {
            this.f147039d = interfaceC80843k;
            this.f147040e = j14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147041f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147041f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147043h) {
                return;
            }
            this.f147043h = true;
            this.f147039d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147043h) {
                C74134a.m233755t(th4);
            } else {
                this.f147043h = true;
                this.f147039d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147043h) {
                return;
            }
            long j14 = this.f147042g;
            if (j14 != this.f147040e) {
                this.f147042g = j14 + 1;
                return;
            }
            this.f147043h = true;
            this.f147041f.dispose();
            this.f147039d.onSuccess(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147041f, interfaceC83962c)) {
                this.f147041f = interfaceC83962c;
                this.f147039d.onSubscribe(this);
            }
        }
    }

    public C38087q0(InterfaceC80854v<T> interfaceC80854v, long j14) {
        this.f147037d = interfaceC80854v;
        this.f147038e = j14;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<T> mo60559b() {
        return C74134a.m233751p(new C38081p0(this.f147037d, this.f147038e, null, false));
    }

    @Override // ws3.AbstractC80842j
    /* renamed from: e */
    public void mo97938e(InterfaceC80843k<? super T> interfaceC80843k) {
        this.f147037d.subscribe(new a(interfaceC80843k, this.f147038e));
    }
}
