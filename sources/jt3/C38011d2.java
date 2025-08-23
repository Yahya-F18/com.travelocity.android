package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p002a0.C0006b;
import pt3.C60979c;
import st3.C69718i;
import st3.InterfaceC69715f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableMergeWithMaybe.java */
/* renamed from: jt3.d2 */
/* loaded from: classes11.dex */
public final class C38011d2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80844l<? extends T> f146377e;

    /* compiled from: ObservableMergeWithMaybe.java */
    /* renamed from: jt3.d2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -4592979584110982903L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146378d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f146379e = new AtomicReference<>();

        /* renamed from: f */
        public final C89855a<T> f146380f = new C89855a<>(this);

        /* renamed from: g */
        public final C60979c f146381g = new C60979c();

        /* renamed from: h */
        public volatile InterfaceC69715f<T> f146382h;

        /* renamed from: i */
        public T f146383i;

        /* renamed from: j */
        public volatile boolean f146384j;

        /* renamed from: k */
        public volatile boolean f146385k;

        /* renamed from: l */
        public volatile int f146386l;

        /* compiled from: ObservableMergeWithMaybe.java */
        /* renamed from: jt3.d2$a$a, reason: collision with other inner class name */
        public static final class C89855a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80843k<T> {
            private static final long serialVersionUID = -2935427570954647017L;

            /* renamed from: d */
            public final a<T> f146387d;

            public C89855a(a<T> aVar) {
                this.f146387d = aVar;
            }

            @Override // ws3.InterfaceC80843k
            public void onComplete() {
                this.f146387d.m114022d();
            }

            @Override // ws3.InterfaceC80843k
            public void onError(Throwable th4) {
                this.f146387d.m114023e(th4);
            }

            @Override // ws3.InterfaceC80843k
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80843k
            public void onSuccess(T t14) {
                this.f146387d.m114024f(t14);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146378d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114019a() {
            if (getAndIncrement() == 0) {
                m114020b();
            }
        }

        /* renamed from: b */
        public void m114020b() {
            InterfaceC80856x<? super T> interfaceC80856x = this.f146378d;
            int iAddAndGet = 1;
            while (!this.f146384j) {
                if (this.f146381g.get() != null) {
                    this.f146383i = null;
                    this.f146382h = null;
                    this.f146381g.m190441g(interfaceC80856x);
                    return;
                }
                int i14 = this.f146386l;
                if (i14 == 1) {
                    T t14 = this.f146383i;
                    this.f146383i = null;
                    this.f146386l = 2;
                    interfaceC80856x.onNext(t14);
                    i14 = 2;
                }
                boolean z14 = this.f146385k;
                InterfaceC69715f<T> interfaceC69715f = this.f146382h;
                C0006b c0006bPoll = interfaceC69715f != null ? interfaceC69715f.poll() : null;
                boolean z15 = c0006bPoll == null;
                if (z14 && z15 && i14 == 2) {
                    this.f146382h = null;
                    interfaceC80856x.onComplete();
                    return;
                } else if (z15) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    interfaceC80856x.onNext(c0006bPoll);
                }
            }
            this.f146383i = null;
            this.f146382h = null;
        }

        /* renamed from: c */
        public InterfaceC69715f<T> m114021c() {
            InterfaceC69715f<T> interfaceC69715f = this.f146382h;
            if (interfaceC69715f != null) {
                return interfaceC69715f;
            }
            C69718i c69718i = new C69718i(AbstractC80849q.bufferSize());
            this.f146382h = c69718i;
            return c69718i;
        }

        /* renamed from: d */
        public void m114022d() {
            this.f146386l = 2;
            m114019a();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146384j = true;
            EnumC5403c.m25104a(this.f146379e);
            EnumC5403c.m25104a(this.f146380f);
            this.f146381g.m190438d();
            if (getAndIncrement() == 0) {
                this.f146382h = null;
                this.f146383i = null;
            }
        }

        /* renamed from: e */
        public void m114023e(Throwable th4) {
            if (this.f146381g.m190437c(th4)) {
                EnumC5403c.m25104a(this.f146379e);
                m114019a();
            }
        }

        /* renamed from: f */
        public void m114024f(T t14) {
            if (compareAndSet(0, 1)) {
                this.f146378d.onNext(t14);
                this.f146386l = 2;
            } else {
                this.f146383i = t14;
                this.f146386l = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m114020b();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146379e.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146385k = true;
            m114019a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146381g.m190437c(th4)) {
                EnumC5403c.m25104a(this.f146380f);
                m114019a();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (compareAndSet(0, 1)) {
                this.f146378d.onNext(t14);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m114021c().offer(t14);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m114020b();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146379e, interfaceC83962c);
        }
    }

    public C38011d2(AbstractC80849q<T> abstractC80849q, InterfaceC80844l<? extends T> interfaceC80844l) {
        super(abstractC80849q);
        this.f146377e = interfaceC80844l;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        this.f146232d.subscribe(aVar);
        this.f146377e.mo255813a(aVar.f146380f);
    }
}
