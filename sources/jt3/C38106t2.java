package jt3;

import at3.C5406f;
import java.util.concurrent.atomic.AtomicInteger;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88515e;

/* compiled from: ObservableRepeatUntil.java */
/* renamed from: jt3.t2 */
/* loaded from: classes11.dex */
public final class C38106t2<T> extends AbstractC37990a<T, T> {

    /* compiled from: ObservableRepeatUntil.java */
    /* renamed from: jt3.t2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -7098360935104053232L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147216d;

        /* renamed from: e */
        public final C5406f f147217e;

        /* renamed from: f */
        public final InterfaceC80854v<? extends T> f147218f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88515e interfaceC88515e, C5406f c5406f, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f147216d = interfaceC80856x;
            this.f147217e = c5406f;
            this.f147218f = interfaceC80854v;
        }

        /* renamed from: a */
        public void m114185a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.f147218f.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            try {
                throw null;
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147216d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147216d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147216d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147217e.m25122a(interfaceC83962c);
        }
    }

    public C38106t2(AbstractC80849q<T> abstractC80849q, InterfaceC88515e interfaceC88515e) {
        super(abstractC80849q);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C5406f c5406f = new C5406f();
        interfaceC80856x.onSubscribe(c5406f);
        new a(interfaceC80856x, null, c5406f, this.f146232d).m114185a();
    }
}
