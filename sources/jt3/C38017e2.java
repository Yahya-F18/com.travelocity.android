package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p002a0.C0006b;
import pt3.C60979c;
import st3.C69718i;
import st3.InterfaceC69715f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableMergeWithSingle.java */
/* renamed from: jt3.e2 */
/* loaded from: classes11.dex */
public final class C38017e2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80834b0<? extends T> f146413e;

    /* compiled from: ObservableMergeWithSingle.java */
    /* renamed from: jt3.e2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -4592979584110982903L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146414d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f146415e = new AtomicReference<>();

        /* renamed from: f */
        public final C89856a<T> f146416f = new C89856a<>(this);

        /* renamed from: g */
        public final C60979c f146417g = new C60979c();

        /* renamed from: h */
        public volatile InterfaceC69715f<T> f146418h;

        /* renamed from: i */
        public T f146419i;

        /* renamed from: j */
        public volatile boolean f146420j;

        /* renamed from: k */
        public volatile boolean f146421k;

        /* renamed from: l */
        public volatile int f146422l;

        /* compiled from: ObservableMergeWithSingle.java */
        /* renamed from: jt3.e2$a$a, reason: collision with other inner class name */
        public static final class C89856a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<T> {
            private static final long serialVersionUID = -2935427570954647017L;

            /* renamed from: d */
            public final a<T> f146423d;

            public C89856a(a<T> aVar) {
                this.f146423d = aVar;
            }

            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable th4) {
                this.f146423d.m114033d(th4);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(T t14) {
                this.f146423d.m114034e(t14);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146414d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114030a() {
            if (getAndIncrement() == 0) {
                m114031b();
            }
        }

        /* renamed from: b */
        public void m114031b() {
            InterfaceC80856x<? super T> interfaceC80856x = this.f146414d;
            int iAddAndGet = 1;
            while (!this.f146420j) {
                if (this.f146417g.get() != null) {
                    this.f146419i = null;
                    this.f146418h = null;
                    this.f146417g.m190441g(interfaceC80856x);
                    return;
                }
                int i14 = this.f146422l;
                if (i14 == 1) {
                    T t14 = this.f146419i;
                    this.f146419i = null;
                    this.f146422l = 2;
                    interfaceC80856x.onNext(t14);
                    i14 = 2;
                }
                boolean z14 = this.f146421k;
                InterfaceC69715f<T> interfaceC69715f = this.f146418h;
                C0006b c0006bPoll = interfaceC69715f != null ? interfaceC69715f.poll() : null;
                boolean z15 = c0006bPoll == null;
                if (z14 && z15 && i14 == 2) {
                    this.f146418h = null;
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
            this.f146419i = null;
            this.f146418h = null;
        }

        /* renamed from: c */
        public InterfaceC69715f<T> m114032c() {
            InterfaceC69715f<T> interfaceC69715f = this.f146418h;
            if (interfaceC69715f != null) {
                return interfaceC69715f;
            }
            C69718i c69718i = new C69718i(AbstractC80849q.bufferSize());
            this.f146418h = c69718i;
            return c69718i;
        }

        /* renamed from: d */
        public void m114033d(Throwable th4) {
            if (this.f146417g.m190437c(th4)) {
                EnumC5403c.m25104a(this.f146415e);
                m114030a();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146420j = true;
            EnumC5403c.m25104a(this.f146415e);
            EnumC5403c.m25104a(this.f146416f);
            this.f146417g.m190438d();
            if (getAndIncrement() == 0) {
                this.f146418h = null;
                this.f146419i = null;
            }
        }

        /* renamed from: e */
        public void m114034e(T t14) {
            if (compareAndSet(0, 1)) {
                this.f146414d.onNext(t14);
                this.f146422l = 2;
            } else {
                this.f146419i = t14;
                this.f146422l = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m114031b();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146415e.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146421k = true;
            m114030a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146417g.m190437c(th4)) {
                EnumC5403c.m25104a(this.f146416f);
                m114030a();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (compareAndSet(0, 1)) {
                this.f146414d.onNext(t14);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m114032c().offer(t14);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m114031b();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146415e, interfaceC83962c);
        }
    }

    public C38017e2(AbstractC80849q<T> abstractC80849q, InterfaceC80834b0<? extends T> interfaceC80834b0) {
        super(abstractC80849q);
        this.f146413e = interfaceC80834b0;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        this.f146232d.subscribe(aVar);
        this.f146413e.mo255791a(aVar.f146416f);
    }
}
