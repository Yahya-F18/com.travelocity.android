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
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableConcatMap.java */
/* renamed from: jt3.t */
/* loaded from: classes11.dex */
public final class C38103t<T, U> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147177e;

    /* renamed from: f */
    public final int f147178f;

    /* renamed from: g */
    public final EnumC60985i f147179g;

    /* compiled from: ObservableConcatMap.java */
    /* renamed from: jt3.t$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -6951100001833242599L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147180d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f147181e;

        /* renamed from: f */
        public final int f147182f;

        /* renamed from: g */
        public final C60979c f147183g = new C60979c();

        /* renamed from: h */
        public final C89862a<R> f147184h;

        /* renamed from: i */
        public final boolean f147185i;

        /* renamed from: j */
        public InterfaceC69716g<T> f147186j;

        /* renamed from: k */
        public InterfaceC83962c f147187k;

        /* renamed from: l */
        public volatile boolean f147188l;

        /* renamed from: m */
        public volatile boolean f147189m;

        /* renamed from: n */
        public volatile boolean f147190n;

        /* renamed from: o */
        public int f147191o;

        /* compiled from: ObservableConcatMap.java */
        /* renamed from: jt3.t$a$a, reason: collision with other inner class name */
        public static final class C89862a<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<R> {
            private static final long serialVersionUID = 2620149119579502636L;

            /* renamed from: d */
            public final InterfaceC80856x<? super R> f147192d;

            /* renamed from: e */
            public final a<?, R> f147193e;

            public C89862a(InterfaceC80856x<? super R> interfaceC80856x, a<?, R> aVar) {
                this.f147192d = interfaceC80856x;
                this.f147193e = aVar;
            }

            /* renamed from: a */
            public void m114180a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                a<?, R> aVar = this.f147193e;
                aVar.f147188l = false;
                aVar.m114179a();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                a<?, R> aVar = this.f147193e;
                if (aVar.f147183g.m190437c(th4)) {
                    if (!aVar.f147185i) {
                        aVar.f147187k.dispose();
                    }
                    aVar.f147188l = false;
                    aVar.m114179a();
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(R r14) {
                this.f147192d.onNext(r14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, boolean z14) {
            this.f147180d = interfaceC80856x;
            this.f147181e = interfaceC88525o;
            this.f147182f = i14;
            this.f147185i = z14;
            this.f147184h = new C89862a<>(interfaceC80856x, this);
        }

        /* renamed from: a */
        public void m114179a() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super R> interfaceC80856x = this.f147180d;
            InterfaceC69716g<T> interfaceC69716g = this.f147186j;
            C60979c c60979c = this.f147183g;
            while (true) {
                if (!this.f147188l) {
                    if (this.f147190n) {
                        interfaceC69716g.clear();
                        return;
                    }
                    if (!this.f147185i && c60979c.get() != null) {
                        interfaceC69716g.clear();
                        this.f147190n = true;
                        c60979c.m190441g(interfaceC80856x);
                        return;
                    }
                    boolean z14 = this.f147189m;
                    try {
                        T tPoll = interfaceC69716g.poll();
                        boolean z15 = tPoll == null;
                        if (z14 && z15) {
                            this.f147190n = true;
                            c60979c.m190441g(interfaceC80856x);
                            return;
                        }
                        if (!z15) {
                            try {
                                InterfaceC80854v<? extends R> interfaceC80854vApply = this.f147181e.apply(tPoll);
                                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                                InterfaceC80854v<? extends R> interfaceC80854v = interfaceC80854vApply;
                                if (interfaceC80854v instanceof InterfaceC88528r) {
                                    try {
                                        InterfaceC0005a.c cVar = (Object) ((InterfaceC88528r) interfaceC80854v).get();
                                        if (cVar != null && !this.f147190n) {
                                            interfaceC80856x.onNext(cVar);
                                        }
                                    } catch (Throwable th4) {
                                        C86095a.m270326b(th4);
                                        c60979c.m190437c(th4);
                                    }
                                } else {
                                    this.f147188l = true;
                                    interfaceC80854v.subscribe(this.f147184h);
                                }
                            } catch (Throwable th5) {
                                C86095a.m270326b(th5);
                                this.f147190n = true;
                                this.f147187k.dispose();
                                interfaceC69716g.clear();
                                c60979c.m190437c(th5);
                                c60979c.m190441g(interfaceC80856x);
                                return;
                            }
                        }
                    } catch (Throwable th6) {
                        C86095a.m270326b(th6);
                        this.f147190n = true;
                        this.f147187k.dispose();
                        c60979c.m190437c(th6);
                        c60979c.m190441g(interfaceC80856x);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147190n = true;
            this.f147187k.dispose();
            this.f147184h.m114180a();
            this.f147183g.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147190n;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147189m = true;
            m114179a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147183g.m190437c(th4)) {
                this.f147189m = true;
                m114179a();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147191o == 0) {
                this.f147186j.offer(t14);
            }
            m114179a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147187k, interfaceC83962c)) {
                this.f147187k = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(3);
                    if (iMo25117b == 1) {
                        this.f147191o = iMo25117b;
                        this.f147186j = interfaceC69711b;
                        this.f147189m = true;
                        this.f147180d.onSubscribe(this);
                        m114179a();
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f147191o = iMo25117b;
                        this.f147186j = interfaceC69711b;
                        this.f147180d.onSubscribe(this);
                        return;
                    }
                }
                this.f147186j = new C69718i(this.f147182f);
                this.f147180d.onSubscribe(this);
            }
        }
    }

    /* compiled from: ObservableConcatMap.java */
    /* renamed from: jt3.t$b */
    public static final class b<T, U> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 8828587559905699186L;

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f147194d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147195e;

        /* renamed from: f */
        public final a<U> f147196f;

        /* renamed from: g */
        public final int f147197g;

        /* renamed from: h */
        public InterfaceC69716g<T> f147198h;

        /* renamed from: i */
        public InterfaceC83962c f147199i;

        /* renamed from: j */
        public volatile boolean f147200j;

        /* renamed from: k */
        public volatile boolean f147201k;

        /* renamed from: l */
        public volatile boolean f147202l;

        /* renamed from: m */
        public int f147203m;

        /* compiled from: ObservableConcatMap.java */
        /* renamed from: jt3.t$b$a */
        public static final class a<U> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<U> {
            private static final long serialVersionUID = -7449079488798789337L;

            /* renamed from: d */
            public final InterfaceC80856x<? super U> f147204d;

            /* renamed from: e */
            public final b<?, ?> f147205e;

            public a(InterfaceC80856x<? super U> interfaceC80856x, b<?, ?> bVar) {
                this.f147204d = interfaceC80856x;
                this.f147205e = bVar;
            }

            /* renamed from: a */
            public void m114183a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                this.f147205e.m114182b();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                this.f147205e.dispose();
                this.f147204d.onError(th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(U u14) {
                this.f147204d.onNext(u14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }
        }

        public b(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, int i14) {
            this.f147194d = interfaceC80856x;
            this.f147195e = interfaceC88525o;
            this.f147197g = i14;
            this.f147196f = new a<>(interfaceC80856x, this);
        }

        /* renamed from: a */
        public void m114181a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f147201k) {
                if (!this.f147200j) {
                    boolean z14 = this.f147202l;
                    try {
                        T tPoll = this.f147198h.poll();
                        boolean z15 = tPoll == null;
                        if (z14 && z15) {
                            this.f147201k = true;
                            this.f147194d.onComplete();
                            return;
                        }
                        if (!z15) {
                            try {
                                InterfaceC80854v<? extends U> interfaceC80854vApply = this.f147195e.apply(tPoll);
                                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                                InterfaceC80854v<? extends U> interfaceC80854v = interfaceC80854vApply;
                                this.f147200j = true;
                                interfaceC80854v.subscribe(this.f147196f);
                            } catch (Throwable th4) {
                                C86095a.m270326b(th4);
                                dispose();
                                this.f147198h.clear();
                                this.f147194d.onError(th4);
                                return;
                            }
                        }
                    } catch (Throwable th5) {
                        C86095a.m270326b(th5);
                        dispose();
                        this.f147198h.clear();
                        this.f147194d.onError(th5);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f147198h.clear();
        }

        /* renamed from: b */
        public void m114182b() {
            this.f147200j = false;
            m114181a();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147201k = true;
            this.f147196f.m114183a();
            this.f147199i.dispose();
            if (getAndIncrement() == 0) {
                this.f147198h.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147201k;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147202l) {
                return;
            }
            this.f147202l = true;
            m114181a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147202l) {
                C74134a.m233755t(th4);
                return;
            }
            this.f147202l = true;
            dispose();
            this.f147194d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147202l) {
                return;
            }
            if (this.f147203m == 0) {
                this.f147198h.offer(t14);
            }
            m114181a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147199i, interfaceC83962c)) {
                this.f147199i = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(3);
                    if (iMo25117b == 1) {
                        this.f147203m = iMo25117b;
                        this.f147198h = interfaceC69711b;
                        this.f147202l = true;
                        this.f147194d.onSubscribe(this);
                        m114181a();
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f147203m = iMo25117b;
                        this.f147198h = interfaceC69711b;
                        this.f147194d.onSubscribe(this);
                        return;
                    }
                }
                this.f147198h = new C69718i(this.f147197g);
                this.f147194d.onSubscribe(this);
            }
        }
    }

    public C38103t(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, int i14, EnumC60985i enumC60985i) {
        super(interfaceC80854v);
        this.f147177e = interfaceC88525o;
        this.f147179g = enumC60985i;
        this.f147178f = Math.max(8, i14);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        if (C38000b3.m114003b(this.f146232d, interfaceC80856x, this.f147177e)) {
            return;
        }
        if (this.f147179g == EnumC60985i.IMMEDIATE) {
            this.f146232d.subscribe(new b(new C35182f(interfaceC80856x), this.f147177e, this.f147178f));
        } else {
            this.f146232d.subscribe(new a(interfaceC80856x, this.f147177e, this.f147178f, this.f147179g == EnumC60985i.END));
        }
    }
}
