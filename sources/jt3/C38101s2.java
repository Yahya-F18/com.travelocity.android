package jt3;

import at3.C5406f;
import java.util.concurrent.atomic.AtomicInteger;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableRepeat.java */
/* renamed from: jt3.s2 */
/* loaded from: classes11.dex */
public final class C38101s2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f147167e;

    /* compiled from: ObservableRepeat.java */
    /* renamed from: jt3.s2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -7098360935104053232L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147168d;

        /* renamed from: e */
        public final C5406f f147169e;

        /* renamed from: f */
        public final InterfaceC80854v<? extends T> f147170f;

        /* renamed from: g */
        public long f147171g;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, C5406f c5406f, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f147168d = interfaceC80856x;
            this.f147169e = c5406f;
            this.f147170f = interfaceC80854v;
            this.f147171g = j14;
        }

        /* renamed from: a */
        public void m114178a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f147169e.isDisposed()) {
                    this.f147170f.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            long j14 = this.f147171g;
            if (j14 != Long.MAX_VALUE) {
                this.f147171g = j14 - 1;
            }
            if (j14 != 0) {
                m114178a();
            } else {
                this.f147168d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147168d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147168d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147169e.m25122a(interfaceC83962c);
        }
    }

    public C38101s2(AbstractC80849q<T> abstractC80849q, long j14) {
        super(abstractC80849q);
        this.f147167e = j14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C5406f c5406f = new C5406f();
        interfaceC80856x.onSubscribe(c5406f);
        long j14 = this.f147167e;
        new a(interfaceC80856x, j14 != Long.MAX_VALUE ? j14 - 1 : Long.MAX_VALUE, c5406f, this.f146232d).m114178a();
    }
}
