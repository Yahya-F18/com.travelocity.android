package jt3;

import at3.EnumC5403c;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableTakeUntilPredicate.java */
/* renamed from: jt3.w3 */
/* loaded from: classes11.dex */
public final class C38122w3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f147416e;

    /* compiled from: ObservableTakeUntilPredicate.java */
    /* renamed from: jt3.w3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147417d;

        /* renamed from: e */
        public final InterfaceC88527q<? super T> f147418e;

        /* renamed from: f */
        public InterfaceC83962c f147419f;

        /* renamed from: g */
        public boolean f147420g;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88527q<? super T> interfaceC88527q) {
            this.f147417d = interfaceC80856x;
            this.f147418e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147419f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147419f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147420g) {
                return;
            }
            this.f147420g = true;
            this.f147417d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147420g) {
                C74134a.m233755t(th4);
            } else {
                this.f147420g = true;
                this.f147417d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147420g) {
                return;
            }
            this.f147417d.onNext(t14);
            try {
                if (this.f147418e.test(t14)) {
                    this.f147420g = true;
                    this.f147419f.dispose();
                    this.f147417d.onComplete();
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147419f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147419f, interfaceC83962c)) {
                this.f147419f = interfaceC83962c;
                this.f147417d.onSubscribe(this);
            }
        }
    }

    public C38122w3(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        super(interfaceC80854v);
        this.f147416e = interfaceC88527q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147416e));
    }
}
