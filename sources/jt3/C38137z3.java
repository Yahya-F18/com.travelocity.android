package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableThrottleLatest.java */
/* renamed from: jt3.z3 */
/* loaded from: classes11.dex */
public final class C38137z3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f147521e;

    /* renamed from: f */
    public final TimeUnit f147522f;

    /* renamed from: g */
    public final AbstractC80857y f147523g;

    /* renamed from: h */
    public final boolean f147524h;

    /* renamed from: i */
    public final InterfaceC88517g<? super T> f147525i;

    /* compiled from: ObservableThrottleLatest.java */
    /* renamed from: jt3.z3$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = -8296689127439125014L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147526d;

        /* renamed from: e */
        public final long f147527e;

        /* renamed from: f */
        public final TimeUnit f147528f;

        /* renamed from: g */
        public final AbstractC80857y.c f147529g;

        /* renamed from: h */
        public final boolean f147530h;

        /* renamed from: i */
        public final AtomicReference<T> f147531i = new AtomicReference<>();

        /* renamed from: j */
        public final InterfaceC88517g<? super T> f147532j;

        /* renamed from: k */
        public InterfaceC83962c f147533k;

        /* renamed from: l */
        public volatile boolean f147534l;

        /* renamed from: m */
        public Throwable f147535m;

        /* renamed from: n */
        public volatile boolean f147536n;

        /* renamed from: o */
        public volatile boolean f147537o;

        /* renamed from: p */
        public boolean f147538p;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y.c cVar, boolean z14, InterfaceC88517g<? super T> interfaceC88517g) {
            this.f147526d = interfaceC80856x;
            this.f147527e = j14;
            this.f147528f = timeUnit;
            this.f147529g = cVar;
            this.f147530h = z14;
            this.f147532j = interfaceC88517g;
        }

        /* renamed from: a */
        public void m114267a() {
            if (this.f147532j == null) {
                this.f147531i.lazySet(null);
                return;
            }
            T andSet = this.f147531i.getAndSet(null);
            if (andSet != null) {
                try {
                    this.f147532j.accept(andSet);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    C74134a.m233755t(th4);
                }
            }
        }

        /* renamed from: b */
        public void m114268b() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f147531i;
            InterfaceC80856x<? super T> interfaceC80856x = this.f147526d;
            int iAddAndGet = 1;
            while (!this.f147536n) {
                boolean z14 = this.f147534l;
                Throwable compositeException = this.f147535m;
                if (z14 && compositeException != null) {
                    if (this.f147532j != null) {
                        T andSet = atomicReference.getAndSet(null);
                        if (andSet != null) {
                            try {
                                this.f147532j.accept(andSet);
                            } catch (Throwable th4) {
                                C86095a.m270326b(th4);
                                compositeException = new CompositeException(compositeException, th4);
                            }
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    interfaceC80856x.onError(compositeException);
                    this.f147529g.dispose();
                    return;
                }
                boolean z15 = atomicReference.get() == null;
                if (z14) {
                    if (!z15) {
                        T andSet2 = atomicReference.getAndSet(null);
                        if (this.f147530h) {
                            interfaceC80856x.onNext(andSet2);
                        } else {
                            InterfaceC88517g<? super T> interfaceC88517g = this.f147532j;
                            if (interfaceC88517g != null) {
                                try {
                                    interfaceC88517g.accept(andSet2);
                                } catch (Throwable th5) {
                                    C86095a.m270326b(th5);
                                    interfaceC80856x.onError(th5);
                                    this.f147529g.dispose();
                                    return;
                                }
                            }
                        }
                    }
                    interfaceC80856x.onComplete();
                    this.f147529g.dispose();
                    return;
                }
                if (z15) {
                    if (this.f147537o) {
                        this.f147538p = false;
                        this.f147537o = false;
                    }
                } else if (!this.f147538p || this.f147537o) {
                    interfaceC80856x.onNext(atomicReference.getAndSet(null));
                    this.f147537o = false;
                    this.f147538p = true;
                    this.f147529g.mo84793c(this, this.f147527e, this.f147528f);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            m114267a();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147536n = true;
            this.f147533k.dispose();
            this.f147529g.dispose();
            if (getAndIncrement() == 0) {
                m114267a();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147536n;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147534l = true;
            m114268b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147535m = th4;
            this.f147534l = true;
            m114268b();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            T andSet = this.f147531i.getAndSet(t14);
            InterfaceC88517g<? super T> interfaceC88517g = this.f147532j;
            if (interfaceC88517g != null && andSet != null) {
                try {
                    interfaceC88517g.accept(andSet);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f147533k.dispose();
                    this.f147535m = th4;
                    this.f147534l = true;
                }
            }
            m114268b();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147533k, interfaceC83962c)) {
                this.f147533k = interfaceC83962c;
                this.f147526d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f147537o = true;
            m114268b();
        }
    }

    public C38137z3(AbstractC80849q<T> abstractC80849q, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, InterfaceC88517g<? super T> interfaceC88517g) {
        super(abstractC80849q);
        this.f147521e = j14;
        this.f147522f = timeUnit;
        this.f147523g = abstractC80857y;
        this.f147524h = z14;
        this.f147525i = interfaceC88517g;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147521e, this.f147522f, this.f147523g.mo84788c(), this.f147524h, this.f147525i));
    }
}
