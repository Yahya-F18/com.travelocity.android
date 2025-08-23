package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTake.java */
/* renamed from: jt3.r3 */
/* loaded from: classes11.dex */
public final class C38096r3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f147135e;

    /* compiled from: ObservableTake.java */
    /* renamed from: jt3.r3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147136d;

        /* renamed from: e */
        public boolean f147137e;

        /* renamed from: f */
        public InterfaceC83962c f147138f;

        /* renamed from: g */
        public long f147139g;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14) {
            this.f147136d = interfaceC80856x;
            this.f147139g = j14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147138f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147138f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147137e) {
                return;
            }
            this.f147137e = true;
            this.f147138f.dispose();
            this.f147136d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147137e) {
                C74134a.m233755t(th4);
                return;
            }
            this.f147137e = true;
            this.f147138f.dispose();
            this.f147136d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147137e) {
                return;
            }
            long j14 = this.f147139g;
            long j15 = j14 - 1;
            this.f147139g = j15;
            if (j14 > 0) {
                boolean z14 = j15 == 0;
                this.f147136d.onNext(t14);
                if (z14) {
                    onComplete();
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147138f, interfaceC83962c)) {
                this.f147138f = interfaceC83962c;
                if (this.f147139g != 0) {
                    this.f147136d.onSubscribe(this);
                    return;
                }
                this.f147137e = true;
                interfaceC83962c.dispose();
                EnumC5404d.m25113p(this.f147136d);
            }
        }
    }

    public C38096r3(InterfaceC80854v<T> interfaceC80854v, long j14) {
        super(interfaceC80854v);
        this.f147135e = j14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147135e));
    }
}
