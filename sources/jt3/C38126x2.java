package jt3;

import at3.C5406f;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableRetryPredicate.java */
/* renamed from: jt3.x2 */
/* loaded from: classes11.dex */
public final class C38126x2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88527q<? super Throwable> f147442e;

    /* renamed from: f */
    public final long f147443f;

    /* compiled from: ObservableRetryPredicate.java */
    /* renamed from: jt3.x2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -7098360935104053232L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147444d;

        /* renamed from: e */
        public final C5406f f147445e;

        /* renamed from: f */
        public final InterfaceC80854v<? extends T> f147446f;

        /* renamed from: g */
        public final InterfaceC88527q<? super Throwable> f147447g;

        /* renamed from: h */
        public long f147448h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, InterfaceC88527q<? super Throwable> interfaceC88527q, C5406f c5406f, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f147444d = interfaceC80856x;
            this.f147445e = c5406f;
            this.f147446f = interfaceC80854v;
            this.f147447g = interfaceC88527q;
            this.f147448h = j14;
        }

        /* renamed from: a */
        public void m114246a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f147445e.isDisposed()) {
                    this.f147446f.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147444d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            long j14 = this.f147448h;
            if (j14 != Long.MAX_VALUE) {
                this.f147448h = j14 - 1;
            }
            if (j14 == 0) {
                this.f147444d.onError(th4);
                return;
            }
            try {
                if (this.f147447g.test(th4)) {
                    m114246a();
                } else {
                    this.f147444d.onError(th4);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f147444d.onError(new CompositeException(th4, th5));
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147444d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147445e.m25122a(interfaceC83962c);
        }
    }

    public C38126x2(AbstractC80849q<T> abstractC80849q, long j14, InterfaceC88527q<? super Throwable> interfaceC88527q) {
        super(abstractC80849q);
        this.f147442e = interfaceC88527q;
        this.f147443f = j14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C5406f c5406f = new C5406f();
        interfaceC80856x.onSubscribe(c5406f);
        new a(interfaceC80856x, this.f147443f, this.f147442e, c5406f, this.f146232d).m114246a();
    }
}
