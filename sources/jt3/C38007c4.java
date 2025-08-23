package jt3;

import at3.C5406f;
import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60986j;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTimeoutTimed.java */
/* renamed from: jt3.c4 */
/* loaded from: classes11.dex */
public final class C38007c4<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f146332e;

    /* renamed from: f */
    public final TimeUnit f146333f;

    /* renamed from: g */
    public final AbstractC80857y f146334g;

    /* renamed from: h */
    public final InterfaceC80854v<? extends T> f146335h;

    /* compiled from: ObservableTimeoutTimed.java */
    /* renamed from: jt3.c4$a */
    public static final class a<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146336d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f146337e;

        public a(InterfaceC80856x<? super T> interfaceC80856x, AtomicReference<InterfaceC83962c> atomicReference) {
            this.f146336d = interfaceC80856x;
            this.f146337e = atomicReference;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146336d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146336d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146336d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25106p(this.f146337e, interfaceC83962c);
        }
    }

    /* compiled from: ObservableTimeoutTimed.java */
    /* renamed from: jt3.c4$b */
    public static final class b<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c, d {
        private static final long serialVersionUID = 3764492702657003550L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146338d;

        /* renamed from: e */
        public final long f146339e;

        /* renamed from: f */
        public final TimeUnit f146340f;

        /* renamed from: g */
        public final AbstractC80857y.c f146341g;

        /* renamed from: h */
        public final C5406f f146342h = new C5406f();

        /* renamed from: i */
        public final AtomicLong f146343i = new AtomicLong();

        /* renamed from: j */
        public final AtomicReference<InterfaceC83962c> f146344j = new AtomicReference<>();

        /* renamed from: k */
        public InterfaceC80854v<? extends T> f146345k;

        public b(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y.c cVar, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f146338d = interfaceC80856x;
            this.f146339e = j14;
            this.f146340f = timeUnit;
            this.f146341g = cVar;
            this.f146345k = interfaceC80854v;
        }

        @Override // jt3.C38007c4.d
        /* renamed from: b */
        public void mo114005b(long j14) {
            if (this.f146343i.compareAndSet(j14, Long.MAX_VALUE)) {
                EnumC5403c.m25104a(this.f146344j);
                InterfaceC80854v<? extends T> interfaceC80854v = this.f146345k;
                this.f146345k = null;
                interfaceC80854v.subscribe(new a(this.f146338d, this));
                this.f146341g.dispose();
            }
        }

        /* renamed from: c */
        public void m114014c(long j14) {
            this.f146342h.m25122a(this.f146341g.mo84793c(new e(j14, this), this.f146339e, this.f146340f));
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146344j);
            EnumC5403c.m25104a(this);
            this.f146341g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146343i.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f146342h.dispose();
                this.f146338d.onComplete();
                this.f146341g.dispose();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146343i.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146342h.dispose();
            this.f146338d.onError(th4);
            this.f146341g.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            long j14 = this.f146343i.get();
            if (j14 != Long.MAX_VALUE) {
                long j15 = 1 + j14;
                if (this.f146343i.compareAndSet(j14, j15)) {
                    this.f146342h.get().dispose();
                    this.f146338d.onNext(t14);
                    m114014c(j15);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146344j, interfaceC83962c);
        }
    }

    /* compiled from: ObservableTimeoutTimed.java */
    /* renamed from: jt3.c4$c */
    public static final class c<T> extends AtomicLong implements InterfaceC80856x<T>, InterfaceC83962c, d {
        private static final long serialVersionUID = 3764492702657003550L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146346d;

        /* renamed from: e */
        public final long f146347e;

        /* renamed from: f */
        public final TimeUnit f146348f;

        /* renamed from: g */
        public final AbstractC80857y.c f146349g;

        /* renamed from: h */
        public final C5406f f146350h = new C5406f();

        /* renamed from: i */
        public final AtomicReference<InterfaceC83962c> f146351i = new AtomicReference<>();

        public c(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y.c cVar) {
            this.f146346d = interfaceC80856x;
            this.f146347e = j14;
            this.f146348f = timeUnit;
            this.f146349g = cVar;
        }

        @Override // jt3.C38007c4.d
        /* renamed from: b */
        public void mo114005b(long j14) {
            if (compareAndSet(j14, Long.MAX_VALUE)) {
                EnumC5403c.m25104a(this.f146351i);
                this.f146346d.onError(new TimeoutException(C60986j.m190458f(this.f146347e, this.f146348f)));
                this.f146349g.dispose();
            }
        }

        /* renamed from: c */
        public void m114015c(long j14) {
            this.f146350h.m25122a(this.f146349g.mo84793c(new e(j14, this), this.f146347e, this.f146348f));
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146351i);
            this.f146349g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146351i.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f146350h.dispose();
                this.f146346d.onComplete();
                this.f146349g.dispose();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146350h.dispose();
            this.f146346d.onError(th4);
            this.f146349g.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            long j14 = get();
            if (j14 != Long.MAX_VALUE) {
                long j15 = 1 + j14;
                if (compareAndSet(j14, j15)) {
                    this.f146350h.get().dispose();
                    this.f146346d.onNext(t14);
                    m114015c(j15);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146351i, interfaceC83962c);
        }
    }

    /* compiled from: ObservableTimeoutTimed.java */
    /* renamed from: jt3.c4$d */
    public interface d {
        /* renamed from: b */
        void mo114005b(long j14);
    }

    /* compiled from: ObservableTimeoutTimed.java */
    /* renamed from: jt3.c4$e */
    public static final class e implements Runnable {

        /* renamed from: d */
        public final d f146352d;

        /* renamed from: e */
        public final long f146353e;

        public e(long j14, d dVar) {
            this.f146353e = j14;
            this.f146352d = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f146352d.mo114005b(this.f146353e);
        }
    }

    public C38007c4(AbstractC80849q<T> abstractC80849q, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC80854v<? extends T> interfaceC80854v) {
        super(abstractC80849q);
        this.f146332e = j14;
        this.f146333f = timeUnit;
        this.f146334g = abstractC80857y;
        this.f146335h = interfaceC80854v;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        if (this.f146335h == null) {
            c cVar = new c(interfaceC80856x, this.f146332e, this.f146333f, this.f146334g.mo84788c());
            interfaceC80856x.onSubscribe(cVar);
            cVar.m114015c(0L);
            this.f146232d.subscribe(cVar);
            return;
        }
        b bVar = new b(interfaceC80856x, this.f146332e, this.f146333f, this.f146334g.mo84788c(), this.f146335h);
        interfaceC80856x.onSubscribe(bVar);
        bVar.m114014c(0L);
        this.f146232d.subscribe(bVar);
    }
}
