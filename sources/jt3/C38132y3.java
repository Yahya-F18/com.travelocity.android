package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableThrottleFirstTimed.java */
/* renamed from: jt3.y3 */
/* loaded from: classes11.dex */
public final class C38132y3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f147480e;

    /* renamed from: f */
    public final TimeUnit f147481f;

    /* renamed from: g */
    public final AbstractC80857y f147482g;

    /* renamed from: h */
    public final InterfaceC88517g<? super T> f147483h;

    /* compiled from: ObservableThrottleFirstTimed.java */
    /* renamed from: jt3.y3$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 786994795061867455L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147484d;

        /* renamed from: e */
        public final long f147485e;

        /* renamed from: f */
        public final TimeUnit f147486f;

        /* renamed from: g */
        public final AbstractC80857y.c f147487g;

        /* renamed from: h */
        public final InterfaceC88517g<? super T> f147488h;

        /* renamed from: i */
        public InterfaceC83962c f147489i;

        /* renamed from: j */
        public volatile boolean f147490j;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y.c cVar, InterfaceC88517g<? super T> interfaceC88517g) {
            this.f147484d = interfaceC80856x;
            this.f147485e = j14;
            this.f147486f = timeUnit;
            this.f147487g = cVar;
            this.f147488h = interfaceC88517g;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147489i.dispose();
            this.f147487g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147487g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147484d.onComplete();
            this.f147487g.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147484d.onError(th4);
            this.f147487g.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (!this.f147490j) {
                this.f147490j = true;
                this.f147484d.onNext(t14);
                InterfaceC83962c interfaceC83962c = get();
                if (interfaceC83962c != null) {
                    interfaceC83962c.dispose();
                }
                EnumC5403c.m25106p(this, this.f147487g.mo84793c(this, this.f147485e, this.f147486f));
                return;
            }
            InterfaceC88517g<? super T> interfaceC88517g = this.f147488h;
            if (interfaceC88517g != null) {
                try {
                    interfaceC88517g.accept(t14);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f147489i.dispose();
                    this.f147484d.onError(th4);
                    this.f147487g.dispose();
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147489i, interfaceC83962c)) {
                this.f147489i = interfaceC83962c;
                this.f147484d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f147490j = false;
        }
    }

    public C38132y3(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
        super(interfaceC80854v);
        this.f147480e = j14;
        this.f147481f = timeUnit;
        this.f147482g = abstractC80857y;
        this.f147483h = interfaceC88517g;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(new C35182f(interfaceC80856x), this.f147480e, this.f147481f, this.f147482g.mo84788c(), this.f147483h));
    }
}
