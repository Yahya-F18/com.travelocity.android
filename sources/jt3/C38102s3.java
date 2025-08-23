package jt3;

import at3.EnumC5403c;
import java.util.ArrayDeque;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTakeLast.java */
/* renamed from: jt3.s3 */
/* loaded from: classes11.dex */
public final class C38102s3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final int f147172e;

    /* compiled from: ObservableTakeLast.java */
    /* renamed from: jt3.s3$a */
    public static final class a<T> extends ArrayDeque<T> implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 7240042530241604978L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147173d;

        /* renamed from: e */
        public final int f147174e;

        /* renamed from: f */
        public InterfaceC83962c f147175f;

        /* renamed from: g */
        public volatile boolean f147176g;

        public a(InterfaceC80856x<? super T> interfaceC80856x, int i14) {
            this.f147173d = interfaceC80856x;
            this.f147174e = i14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147176g) {
                return;
            }
            this.f147176g = true;
            this.f147175f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147176g;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            InterfaceC80856x<? super T> interfaceC80856x = this.f147173d;
            while (!this.f147176g) {
                T tPoll = poll();
                if (tPoll == null) {
                    interfaceC80856x.onComplete();
                    return;
                }
                interfaceC80856x.onNext(tPoll);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147173d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147174e == size()) {
                poll();
            }
            offer(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147175f, interfaceC83962c)) {
                this.f147175f = interfaceC83962c;
                this.f147173d.onSubscribe(this);
            }
        }
    }

    public C38102s3(InterfaceC80854v<T> interfaceC80854v, int i14) {
        super(interfaceC80854v);
        this.f147172e = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147172e));
    }
}
