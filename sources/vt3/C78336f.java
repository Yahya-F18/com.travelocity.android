package vt3;

import at3.EnumC5404d;
import bt3.C7015b;
import et3.AbstractC25662c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60986j;
import st3.C69718i;
import st3.InterfaceC69716g;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: UnicastSubject.java */
/* renamed from: vt3.f */
/* loaded from: classes11.dex */
public final class C78336f<T> extends AbstractC78335e<T> {

    /* renamed from: d */
    public final C69718i<T> f320894d;

    /* renamed from: f */
    public final AtomicReference<Runnable> f320896f;

    /* renamed from: g */
    public final boolean f320897g;

    /* renamed from: h */
    public volatile boolean f320898h;

    /* renamed from: i */
    public volatile boolean f320899i;

    /* renamed from: j */
    public Throwable f320900j;

    /* renamed from: m */
    public boolean f320903m;

    /* renamed from: e */
    public final AtomicReference<InterfaceC80856x<? super T>> f320895e = new AtomicReference<>();

    /* renamed from: k */
    public final AtomicBoolean f320901k = new AtomicBoolean();

    /* renamed from: l */
    public final AbstractC25662c<T> f320902l = new a();

    /* compiled from: UnicastSubject.java */
    /* renamed from: vt3.f$a */
    public final class a extends AbstractC25662c<T> {
        private static final long serialVersionUID = 7926949470189395511L;

        public a() {
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 2) == 0) {
                return 0;
            }
            C78336f.this.f320903m = true;
            return 2;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            C78336f.this.f320894d.clear();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (C78336f.this.f320898h) {
                return;
            }
            C78336f.this.f320898h = true;
            C78336f.this.m246074d();
            C78336f.this.f320895e.lazySet(null);
            if (C78336f.this.f320902l.getAndIncrement() == 0) {
                C78336f.this.f320895e.lazySet(null);
                C78336f c78336f = C78336f.this;
                if (c78336f.f320903m) {
                    return;
                }
                c78336f.f320894d.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return C78336f.this.f320898h;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return C78336f.this.f320894d.isEmpty();
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            return C78336f.this.f320894d.poll();
        }
    }

    public C78336f(int i14, Runnable runnable, boolean z14) {
        this.f320894d = new C69718i<>(i14);
        this.f320896f = new AtomicReference<>(runnable);
        this.f320897g = z14;
    }

    /* renamed from: b */
    public static <T> C78336f<T> m246072b() {
        return new C78336f<>(AbstractC80849q.bufferSize(), null, true);
    }

    /* renamed from: c */
    public static <T> C78336f<T> m246073c(int i14, Runnable runnable) {
        C7015b.m29942b(i14, "capacityHint");
        Objects.requireNonNull(runnable, "onTerminate");
        return new C78336f<>(i14, runnable, true);
    }

    /* renamed from: d */
    public void m246074d() {
        Runnable runnable = this.f320896f.get();
        if (runnable == null || !C76896e1.m240924a(this.f320896f, runnable, null)) {
            return;
        }
        runnable.run();
    }

    /* renamed from: e */
    public void m246075e() {
        if (this.f320902l.getAndIncrement() != 0) {
            return;
        }
        InterfaceC80856x<? super T> interfaceC80856x = this.f320895e.get();
        int iAddAndGet = 1;
        while (interfaceC80856x == null) {
            iAddAndGet = this.f320902l.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                interfaceC80856x = this.f320895e.get();
            }
        }
        if (this.f320903m) {
            m246076f(interfaceC80856x);
        } else {
            m246077g(interfaceC80856x);
        }
    }

    /* renamed from: f */
    public void m246076f(InterfaceC80856x<? super T> interfaceC80856x) {
        C69718i<T> c69718i = this.f320894d;
        boolean z14 = this.f320897g;
        int iAddAndGet = 1;
        while (!this.f320898h) {
            boolean z15 = this.f320899i;
            if (!z14 && z15 && m246079j(c69718i, interfaceC80856x)) {
                return;
            }
            interfaceC80856x.onNext(null);
            if (z15) {
                m246078h(interfaceC80856x);
                return;
            } else {
                iAddAndGet = this.f320902l.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f320895e.lazySet(null);
    }

    /* renamed from: g */
    public void m246077g(InterfaceC80856x<? super T> interfaceC80856x) {
        C69718i<T> c69718i = this.f320894d;
        boolean z14 = this.f320897g;
        boolean z15 = true;
        int iAddAndGet = 1;
        while (!this.f320898h) {
            boolean z16 = this.f320899i;
            T tPoll = this.f320894d.poll();
            boolean z17 = tPoll == null;
            if (z16) {
                if (!z14 && z15) {
                    if (m246079j(c69718i, interfaceC80856x)) {
                        return;
                    } else {
                        z15 = false;
                    }
                }
                if (z17) {
                    m246078h(interfaceC80856x);
                    return;
                }
            }
            if (z17) {
                iAddAndGet = this.f320902l.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                interfaceC80856x.onNext(tPoll);
            }
        }
        this.f320895e.lazySet(null);
        c69718i.clear();
    }

    /* renamed from: h */
    public void m246078h(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f320895e.lazySet(null);
        Throwable th4 = this.f320900j;
        if (th4 != null) {
            interfaceC80856x.onError(th4);
        } else {
            interfaceC80856x.onComplete();
        }
    }

    /* renamed from: j */
    public boolean m246079j(InterfaceC69716g<T> interfaceC69716g, InterfaceC80856x<? super T> interfaceC80856x) {
        Throwable th4 = this.f320900j;
        if (th4 == null) {
            return false;
        }
        this.f320895e.lazySet(null);
        interfaceC69716g.clear();
        interfaceC80856x.onError(th4);
        return true;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f320899i || this.f320898h) {
            return;
        }
        this.f320899i = true;
        m246074d();
        m246075e();
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        C60986j.m190455c(th4, "onError called with a null Throwable.");
        if (this.f320899i || this.f320898h) {
            C74134a.m233755t(th4);
            return;
        }
        this.f320900j = th4;
        this.f320899i = true;
        m246074d();
        m246075e();
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        C60986j.m190455c(t14, "onNext called with a null value.");
        if (this.f320899i || this.f320898h) {
            return;
        }
        this.f320894d.offer(t14);
        m246075e();
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (this.f320899i || this.f320898h) {
            interfaceC83962c.dispose();
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        if (this.f320901k.get() || !this.f320901k.compareAndSet(false, true)) {
            EnumC5404d.m25115r(new IllegalStateException("Only a single observer allowed."), interfaceC80856x);
            return;
        }
        interfaceC80856x.onSubscribe(this.f320902l);
        this.f320895e.lazySet(interfaceC80856x);
        if (this.f320898h) {
            this.f320895e.lazySet(null);
        } else {
            m246075e();
        }
    }
}
