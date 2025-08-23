package jt3;

import at3.C5406f;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88514d;

/* compiled from: ObservableRetryBiPredicate.java */
/* renamed from: jt3.w2 */
/* loaded from: classes11.dex */
public final class C38121w2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88514d<? super Integer, ? super Throwable> f147410e;

    /* compiled from: ObservableRetryBiPredicate.java */
    /* renamed from: jt3.w2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -7098360935104053232L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147411d;

        /* renamed from: e */
        public final C5406f f147412e;

        /* renamed from: f */
        public final InterfaceC80854v<? extends T> f147413f;

        /* renamed from: g */
        public final InterfaceC88514d<? super Integer, ? super Throwable> f147414g;

        /* renamed from: h */
        public int f147415h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88514d<? super Integer, ? super Throwable> interfaceC88514d, C5406f c5406f, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f147411d = interfaceC80856x;
            this.f147412e = c5406f;
            this.f147413f = interfaceC80854v;
            this.f147414g = interfaceC88514d;
        }

        /* renamed from: a */
        public void m114243a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f147412e.isDisposed()) {
                    this.f147413f.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147411d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            try {
                InterfaceC88514d<? super Integer, ? super Throwable> interfaceC88514d = this.f147414g;
                int i14 = this.f147415h + 1;
                this.f147415h = i14;
                if (interfaceC88514d.test(Integer.valueOf(i14), th4)) {
                    m114243a();
                } else {
                    this.f147411d.onError(th4);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f147411d.onError(new CompositeException(th4, th5));
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147411d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147412e.m25122a(interfaceC83962c);
        }
    }

    public C38121w2(AbstractC80849q<T> abstractC80849q, InterfaceC88514d<? super Integer, ? super Throwable> interfaceC88514d) {
        super(abstractC80849q);
        this.f147410e = interfaceC88514d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C5406f c5406f = new C5406f();
        interfaceC80856x.onSubscribe(c5406f);
        new a(interfaceC80856x, this.f147410e, c5406f, this.f146232d).m114243a();
    }
}
