package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p002a0.InterfaceC0005a;
import pt3.C60979c;
import pt3.EnumC60985i;
import st3.C69718i;
import st3.InterfaceC69711b;
import st3.InterfaceC69716g;
import tt3.C74134a;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableConcatMapScheduler.java */
/* renamed from: jt3.v */
/* loaded from: classes11.dex */
public final class C38113v<T, U> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147289e;

    /* renamed from: f */
    public final int f147290f;

    /* renamed from: g */
    public final EnumC60985i f147291g;

    /* renamed from: h */
    public final AbstractC80857y f147292h;

    /* compiled from: ObservableConcatMapScheduler.java */
    /* renamed from: jt3.v$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = -6951100001833242599L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147293d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f147294e;

        /* renamed from: f */
        public final int f147295f;

        /* renamed from: g */
        public final C60979c f147296g = new C60979c();

        /* renamed from: h */
        public final C89864a<R> f147297h;

        /* renamed from: i */
        public final boolean f147298i;

        /* renamed from: j */
        public final AbstractC80857y.c f147299j;

        /* renamed from: k */
        public InterfaceC69716g<T> f147300k;

        /* renamed from: l */
        public InterfaceC83962c f147301l;

        /* renamed from: m */
        public volatile boolean f147302m;

        /* renamed from: n */
        public volatile boolean f147303n;

        /* renamed from: o */
        public volatile boolean f147304o;

        /* renamed from: p */
        public int f147305p;

        /* compiled from: ObservableConcatMapScheduler.java */
        /* renamed from: jt3.v$a$a, reason: collision with other inner class name */
        public static final class C89864a<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<R> {
            private static final long serialVersionUID = 2620149119579502636L;

            /* renamed from: d */
            public final InterfaceC80856x<? super R> f147306d;

            /* renamed from: e */
            public final a<?, R> f147307e;

            public C89864a(InterfaceC80856x<? super R> interfaceC80856x, a<?, R> aVar) {
                this.f147306d = interfaceC80856x;
                this.f147307e = aVar;
            }

            /* renamed from: a */
            public void m114199a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                a<?, R> aVar = this.f147307e;
                aVar.f147302m = false;
                aVar.m114198a();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                a<?, R> aVar = this.f147307e;
                if (aVar.f147296g.m190437c(th4)) {
                    if (!aVar.f147298i) {
                        aVar.f147301l.dispose();
                    }
                    aVar.f147302m = false;
                    aVar.m114198a();
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(R r14) {
                this.f147306d.onNext(r14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, boolean z14, AbstractC80857y.c cVar) {
            this.f147293d = interfaceC80856x;
            this.f147294e = interfaceC88525o;
            this.f147295f = i14;
            this.f147298i = z14;
            this.f147297h = new C89864a<>(interfaceC80856x, this);
            this.f147299j = cVar;
        }

        /* renamed from: a */
        public void m114198a() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f147299j.mo166886b(this);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147304o = true;
            this.f147301l.dispose();
            this.f147297h.m114199a();
            this.f147299j.dispose();
            this.f147296g.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147304o;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147303n = true;
            m114198a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147296g.m190437c(th4)) {
                this.f147303n = true;
                m114198a();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147305p == 0) {
                this.f147300k.offer(t14);
            }
            m114198a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147301l, interfaceC83962c)) {
                this.f147301l = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(3);
                    if (iMo25117b == 1) {
                        this.f147305p = iMo25117b;
                        this.f147300k = interfaceC69711b;
                        this.f147303n = true;
                        this.f147293d.onSubscribe(this);
                        m114198a();
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f147305p = iMo25117b;
                        this.f147300k = interfaceC69711b;
                        this.f147293d.onSubscribe(this);
                        return;
                    }
                }
                this.f147300k = new C69718i(this.f147295f);
                this.f147293d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC80856x<? super R> interfaceC80856x = this.f147293d;
            InterfaceC69716g<T> interfaceC69716g = this.f147300k;
            C60979c c60979c = this.f147296g;
            while (true) {
                if (!this.f147302m) {
                    if (this.f147304o) {
                        interfaceC69716g.clear();
                        return;
                    }
                    if (!this.f147298i && c60979c.get() != null) {
                        interfaceC69716g.clear();
                        this.f147304o = true;
                        c60979c.m190441g(interfaceC80856x);
                        this.f147299j.dispose();
                        return;
                    }
                    boolean z14 = this.f147303n;
                    try {
                        T tPoll = interfaceC69716g.poll();
                        boolean z15 = tPoll == null;
                        if (z14 && z15) {
                            this.f147304o = true;
                            c60979c.m190441g(interfaceC80856x);
                            this.f147299j.dispose();
                            return;
                        }
                        if (!z15) {
                            try {
                                InterfaceC80854v<? extends R> interfaceC80854vApply = this.f147294e.apply(tPoll);
                                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                                InterfaceC80854v<? extends R> interfaceC80854v = interfaceC80854vApply;
                                if (interfaceC80854v instanceof InterfaceC88528r) {
                                    try {
                                        InterfaceC0005a.c cVar = (Object) ((InterfaceC88528r) interfaceC80854v).get();
                                        if (cVar != null && !this.f147304o) {
                                            interfaceC80856x.onNext(cVar);
                                        }
                                    } catch (Throwable th4) {
                                        C86095a.m270326b(th4);
                                        c60979c.m190437c(th4);
                                    }
                                } else {
                                    this.f147302m = true;
                                    interfaceC80854v.subscribe(this.f147297h);
                                }
                            } catch (Throwable th5) {
                                C86095a.m270326b(th5);
                                this.f147304o = true;
                                this.f147301l.dispose();
                                interfaceC69716g.clear();
                                c60979c.m190437c(th5);
                                c60979c.m190441g(interfaceC80856x);
                                this.f147299j.dispose();
                                return;
                            }
                        }
                    } catch (Throwable th6) {
                        C86095a.m270326b(th6);
                        this.f147304o = true;
                        this.f147301l.dispose();
                        c60979c.m190437c(th6);
                        c60979c.m190441g(interfaceC80856x);
                        this.f147299j.dispose();
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    /* compiled from: ObservableConcatMapScheduler.java */
    /* renamed from: jt3.v$b */
    public static final class b<T, U> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 8828587559905699186L;

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f147308d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147309e;

        /* renamed from: f */
        public final a<U> f147310f;

        /* renamed from: g */
        public final int f147311g;

        /* renamed from: h */
        public final AbstractC80857y.c f147312h;

        /* renamed from: i */
        public InterfaceC69716g<T> f147313i;

        /* renamed from: j */
        public InterfaceC83962c f147314j;

        /* renamed from: k */
        public volatile boolean f147315k;

        /* renamed from: l */
        public volatile boolean f147316l;

        /* renamed from: m */
        public volatile boolean f147317m;

        /* renamed from: n */
        public int f147318n;

        /* compiled from: ObservableConcatMapScheduler.java */
        /* renamed from: jt3.v$b$a */
        public static final class a<U> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<U> {
            private static final long serialVersionUID = -7449079488798789337L;

            /* renamed from: d */
            public final InterfaceC80856x<? super U> f147319d;

            /* renamed from: e */
            public final b<?, ?> f147320e;

            public a(InterfaceC80856x<? super U> interfaceC80856x, b<?, ?> bVar) {
                this.f147319d = interfaceC80856x;
                this.f147320e = bVar;
            }

            /* renamed from: a */
            public void m114202a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                this.f147320e.m114201b();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                this.f147320e.dispose();
                this.f147319d.onError(th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(U u14) {
                this.f147319d.onNext(u14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }
        }

        public b(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, int i14, AbstractC80857y.c cVar) {
            this.f147308d = interfaceC80856x;
            this.f147309e = interfaceC88525o;
            this.f147311g = i14;
            this.f147310f = new a<>(interfaceC80856x, this);
            this.f147312h = cVar;
        }

        /* renamed from: a */
        public void m114200a() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f147312h.mo166886b(this);
        }

        /* renamed from: b */
        public void m114201b() {
            this.f147315k = false;
            m114200a();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147316l = true;
            this.f147310f.m114202a();
            this.f147314j.dispose();
            this.f147312h.dispose();
            if (getAndIncrement() == 0) {
                this.f147313i.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147316l;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147317m) {
                return;
            }
            this.f147317m = true;
            m114200a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147317m) {
                C74134a.m233755t(th4);
                return;
            }
            this.f147317m = true;
            dispose();
            this.f147308d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147317m) {
                return;
            }
            if (this.f147318n == 0) {
                this.f147313i.offer(t14);
            }
            m114200a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147314j, interfaceC83962c)) {
                this.f147314j = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(3);
                    if (iMo25117b == 1) {
                        this.f147318n = iMo25117b;
                        this.f147313i = interfaceC69711b;
                        this.f147317m = true;
                        this.f147308d.onSubscribe(this);
                        m114200a();
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f147318n = iMo25117b;
                        this.f147313i = interfaceC69711b;
                        this.f147308d.onSubscribe(this);
                        return;
                    }
                }
                this.f147313i = new C69718i(this.f147311g);
                this.f147308d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.f147316l) {
                if (!this.f147315k) {
                    boolean z14 = this.f147317m;
                    try {
                        T tPoll = this.f147313i.poll();
                        boolean z15 = tPoll == null;
                        if (z14 && z15) {
                            this.f147316l = true;
                            this.f147308d.onComplete();
                            this.f147312h.dispose();
                            return;
                        } else if (!z15) {
                            try {
                                InterfaceC80854v<? extends U> interfaceC80854vApply = this.f147309e.apply(tPoll);
                                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                                InterfaceC80854v<? extends U> interfaceC80854v = interfaceC80854vApply;
                                this.f147315k = true;
                                interfaceC80854v.subscribe(this.f147310f);
                            } catch (Throwable th4) {
                                C86095a.m270326b(th4);
                                dispose();
                                this.f147313i.clear();
                                this.f147308d.onError(th4);
                                this.f147312h.dispose();
                                return;
                            }
                        }
                    } catch (Throwable th5) {
                        C86095a.m270326b(th5);
                        dispose();
                        this.f147313i.clear();
                        this.f147308d.onError(th5);
                        this.f147312h.dispose();
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f147313i.clear();
        }
    }

    public C38113v(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, int i14, EnumC60985i enumC60985i, AbstractC80857y abstractC80857y) {
        super(interfaceC80854v);
        this.f147289e = interfaceC88525o;
        this.f147291g = enumC60985i;
        this.f147290f = Math.max(8, i14);
        this.f147292h = abstractC80857y;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        if (this.f147291g == EnumC60985i.IMMEDIATE) {
            this.f146232d.subscribe(new b(new C35182f(interfaceC80856x), this.f147289e, this.f147290f, this.f147292h.mo84788c()));
        } else {
            this.f146232d.subscribe(new a(interfaceC80856x, this.f147289e, this.f147290f, this.f147291g == EnumC60985i.END, this.f147292h.mo84788c()));
        }
    }
}
