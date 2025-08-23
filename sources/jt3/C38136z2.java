package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableSampleTimed.java */
/* renamed from: jt3.z2 */
/* loaded from: classes11.dex */
public final class C38136z2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f147508e;

    /* renamed from: f */
    public final TimeUnit f147509f;

    /* renamed from: g */
    public final AbstractC80857y f147510g;

    /* renamed from: h */
    public final InterfaceC88517g<? super T> f147511h;

    /* renamed from: i */
    public final boolean f147512i;

    /* compiled from: ObservableSampleTimed.java */
    /* renamed from: jt3.z2$a */
    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        /* renamed from: k */
        public final AtomicInteger f147513k;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
            super(interfaceC80856x, j14, timeUnit, abstractC80857y, interfaceC88517g);
            this.f147513k = new AtomicInteger(1);
        }

        @Override // jt3.C38136z2.c
        /* renamed from: b */
        public void mo114264b() {
            m114266c();
            if (this.f147513k.decrementAndGet() == 0) {
                this.f147514d.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f147513k.incrementAndGet() == 2) {
                m114266c();
                if (this.f147513k.decrementAndGet() == 0) {
                    this.f147514d.onComplete();
                }
            }
        }
    }

    /* compiled from: ObservableSampleTimed.java */
    /* renamed from: jt3.z2$b */
    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        public b(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
            super(interfaceC80856x, j14, timeUnit, abstractC80857y, interfaceC88517g);
        }

        @Override // jt3.C38136z2.c
        /* renamed from: b */
        public void mo114264b() {
            this.f147514d.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            m114266c();
        }
    }

    /* compiled from: ObservableSampleTimed.java */
    /* renamed from: jt3.z2$c */
    public static abstract class c<T> extends AtomicReference<T> implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147514d;

        /* renamed from: e */
        public final long f147515e;

        /* renamed from: f */
        public final TimeUnit f147516f;

        /* renamed from: g */
        public final AbstractC80857y f147517g;

        /* renamed from: h */
        public final InterfaceC88517g<? super T> f147518h;

        /* renamed from: i */
        public final AtomicReference<InterfaceC83962c> f147519i = new AtomicReference<>();

        /* renamed from: j */
        public InterfaceC83962c f147520j;

        public c(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
            this.f147514d = interfaceC80856x;
            this.f147515e = j14;
            this.f147516f = timeUnit;
            this.f147517g = abstractC80857y;
            this.f147518h = interfaceC88517g;
        }

        /* renamed from: a */
        public void m114265a() {
            EnumC5403c.m25104a(this.f147519i);
        }

        /* renamed from: b */
        public abstract void mo114264b();

        /* renamed from: c */
        public void m114266c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f147514d.onNext(andSet);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            m114265a();
            this.f147520j.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147520j.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            m114265a();
            mo114264b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            m114265a();
            this.f147514d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            InterfaceC88517g<? super T> interfaceC88517g;
            T andSet = getAndSet(t14);
            if (andSet == null || (interfaceC88517g = this.f147518h) == null) {
                return;
            }
            try {
                interfaceC88517g.accept(andSet);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                m114265a();
                this.f147520j.dispose();
                this.f147514d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147520j, interfaceC83962c)) {
                this.f147520j = interfaceC83962c;
                this.f147514d.onSubscribe(this);
                AbstractC80857y abstractC80857y = this.f147517g;
                long j14 = this.f147515e;
                EnumC5403c.m25106p(this.f147519i, abstractC80857y.mo166884g(this, j14, j14, this.f147516f));
            }
        }
    }

    public C38136z2(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, InterfaceC88517g<? super T> interfaceC88517g) {
        super(interfaceC80854v);
        this.f147508e = j14;
        this.f147509f = timeUnit;
        this.f147510g = abstractC80857y;
        this.f147512i = z14;
        this.f147511h = interfaceC88517g;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C35182f c35182f = new C35182f(interfaceC80856x);
        if (this.f147512i) {
            this.f146232d.subscribe(new a(c35182f, this.f147508e, this.f147509f, this.f147510g, this.f147511h));
        } else {
            this.f146232d.subscribe(new b(c35182f, this.f147508e, this.f147509f, this.f147510g, this.f147511h));
        }
    }
}
