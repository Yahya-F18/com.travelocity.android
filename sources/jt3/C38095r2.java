package jt3;

import at3.C5406f;
import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rt3.AbstractC65979a;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: ObservableRefCount.java */
/* renamed from: jt3.r2 */
/* loaded from: classes11.dex */
public final class C38095r2<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final AbstractC65979a<T> f147120d;

    /* renamed from: e */
    public final int f147121e;

    /* renamed from: f */
    public final long f147122f;

    /* renamed from: g */
    public final TimeUnit f147123g;

    /* renamed from: h */
    public final AbstractC80857y f147124h;

    /* renamed from: i */
    public a f147125i;

    /* compiled from: ObservableRefCount.java */
    /* renamed from: jt3.r2$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements Runnable, InterfaceC88517g<InterfaceC83962c> {
        private static final long serialVersionUID = -4552101107598366241L;

        /* renamed from: d */
        public final C38095r2<?> f147126d;

        /* renamed from: e */
        public InterfaceC83962c f147127e;

        /* renamed from: f */
        public long f147128f;

        /* renamed from: g */
        public boolean f147129g;

        /* renamed from: h */
        public boolean f147130h;

        public a(C38095r2<?> c38095r2) {
            this.f147126d = c38095r2;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25106p(this, interfaceC83962c);
            synchronized (this.f147126d) {
                try {
                    if (this.f147130h) {
                        this.f147126d.f147120d.mo114060c();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f147126d.m114166c(this);
        }
    }

    /* compiled from: ObservableRefCount.java */
    /* renamed from: jt3.r2$b */
    public static final class b<T> extends AtomicBoolean implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -7419642935409022375L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147131d;

        /* renamed from: e */
        public final C38095r2<T> f147132e;

        /* renamed from: f */
        public final a f147133f;

        /* renamed from: g */
        public InterfaceC83962c f147134g;

        public b(InterfaceC80856x<? super T> interfaceC80856x, C38095r2<T> c38095r2, a aVar) {
            this.f147131d = interfaceC80856x;
            this.f147132e = c38095r2;
            this.f147133f = aVar;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147134g.dispose();
            if (compareAndSet(false, true)) {
                this.f147132e.m114164a(this.f147133f);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147134g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f147132e.m114165b(this.f147133f);
                this.f147131d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (!compareAndSet(false, true)) {
                C74134a.m233755t(th4);
            } else {
                this.f147132e.m114165b(this.f147133f);
                this.f147131d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147131d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147134g, interfaceC83962c)) {
                this.f147134g = interfaceC83962c;
                this.f147131d.onSubscribe(this);
            }
        }
    }

    public C38095r2(AbstractC65979a<T> abstractC65979a) {
        this(abstractC65979a, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    /* renamed from: a */
    public void m114164a(a aVar) {
        synchronized (this) {
            try {
                a aVar2 = this.f147125i;
                if (aVar2 != null && aVar2 == aVar) {
                    long j14 = aVar.f147128f - 1;
                    aVar.f147128f = j14;
                    if (j14 == 0 && aVar.f147129g) {
                        if (this.f147122f == 0) {
                            m114166c(aVar);
                            return;
                        }
                        C5406f c5406f = new C5406f();
                        aVar.f147127e = c5406f;
                        c5406f.m25122a(this.f147124h.mo84789f(aVar, this.f147122f, this.f147123g));
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public void m114165b(a aVar) {
        synchronized (this) {
            try {
                if (this.f147125i == aVar) {
                    InterfaceC83962c interfaceC83962c = aVar.f147127e;
                    if (interfaceC83962c != null) {
                        interfaceC83962c.dispose();
                        aVar.f147127e = null;
                    }
                    long j14 = aVar.f147128f - 1;
                    aVar.f147128f = j14;
                    if (j14 == 0) {
                        this.f147125i = null;
                        this.f147120d.mo114060c();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public void m114166c(a aVar) {
        synchronized (this) {
            try {
                if (aVar.f147128f == 0 && aVar == this.f147125i) {
                    this.f147125i = null;
                    InterfaceC83962c interfaceC83962c = aVar.get();
                    EnumC5403c.m25104a(aVar);
                    if (interfaceC83962c == null) {
                        aVar.f147130h = true;
                    } else {
                        this.f147120d.mo114060c();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar;
        boolean z14;
        InterfaceC83962c interfaceC83962c;
        synchronized (this) {
            try {
                aVar = this.f147125i;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f147125i = aVar;
                }
                long j14 = aVar.f147128f;
                if (j14 == 0 && (interfaceC83962c = aVar.f147127e) != null) {
                    interfaceC83962c.dispose();
                }
                long j15 = j14 + 1;
                aVar.f147128f = j15;
                if (aVar.f147129g || j15 != this.f147121e) {
                    z14 = false;
                } else {
                    z14 = true;
                    aVar.f147129g = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f147120d.subscribe(new b(interfaceC80856x, this, aVar));
        if (z14) {
            this.f147120d.mo114059a(aVar);
        }
    }

    public C38095r2(AbstractC65979a<T> abstractC65979a, int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        this.f147120d = abstractC65979a;
        this.f147121e = i14;
        this.f147122f = j14;
        this.f147123g = timeUnit;
        this.f147124h = abstractC80857y;
    }
}
