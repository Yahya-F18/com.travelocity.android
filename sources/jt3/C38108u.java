package jt3;

import at3.EnumC5403c;
import et3.C25676q;
import et3.InterfaceC25677r;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import pt3.C60979c;
import pt3.EnumC60985i;
import st3.C69718i;
import st3.InterfaceC69711b;
import st3.InterfaceC69716g;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableConcatMapEager.java */
/* renamed from: jt3.u */
/* loaded from: classes11.dex */
public final class C38108u<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f147222e;

    /* renamed from: f */
    public final EnumC60985i f147223f;

    /* renamed from: g */
    public final int f147224g;

    /* renamed from: h */
    public final int f147225h;

    /* compiled from: ObservableConcatMapEager.java */
    /* renamed from: jt3.u$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, InterfaceC25677r<R> {
        private static final long serialVersionUID = 8080567949447303262L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147226d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f147227e;

        /* renamed from: f */
        public final int f147228f;

        /* renamed from: g */
        public final int f147229g;

        /* renamed from: h */
        public final EnumC60985i f147230h;

        /* renamed from: i */
        public final C60979c f147231i = new C60979c();

        /* renamed from: j */
        public final ArrayDeque<C25676q<R>> f147232j = new ArrayDeque<>();

        /* renamed from: k */
        public InterfaceC69716g<T> f147233k;

        /* renamed from: l */
        public InterfaceC83962c f147234l;

        /* renamed from: m */
        public volatile boolean f147235m;

        /* renamed from: n */
        public int f147236n;

        /* renamed from: o */
        public volatile boolean f147237o;

        /* renamed from: p */
        public C25676q<R> f147238p;

        /* renamed from: q */
        public int f147239q;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, int i15, EnumC60985i enumC60985i) {
            this.f147226d = interfaceC80856x;
            this.f147227e = interfaceC88525o;
            this.f147228f = i14;
            this.f147229g = i15;
            this.f147230h = enumC60985i;
        }

        @Override // et3.InterfaceC25677r
        /* renamed from: a */
        public void mo76292a(C25676q<R> c25676q, Throwable th4) {
            if (this.f147231i.m190437c(th4)) {
                if (this.f147230h == EnumC60985i.IMMEDIATE) {
                    this.f147234l.dispose();
                }
                c25676q.m76291c();
                mo76294c();
            }
        }

        @Override // et3.InterfaceC25677r
        /* renamed from: b */
        public void mo76293b(C25676q<R> c25676q) {
            c25676q.m76291c();
            mo76294c();
        }

        @Override // et3.InterfaceC25677r
        /* renamed from: c */
        public void mo76294c() {
            R rPoll;
            boolean z14;
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC69716g<T> interfaceC69716g = this.f147233k;
            ArrayDeque<C25676q<R>> arrayDeque = this.f147232j;
            InterfaceC80856x<? super R> interfaceC80856x = this.f147226d;
            EnumC60985i enumC60985i = this.f147230h;
            int iAddAndGet = 1;
            while (true) {
                int i14 = this.f147239q;
                while (i14 != this.f147228f) {
                    if (this.f147237o) {
                        interfaceC69716g.clear();
                        m114187e();
                        return;
                    }
                    if (enumC60985i == EnumC60985i.IMMEDIATE && this.f147231i.get() != null) {
                        interfaceC69716g.clear();
                        m114187e();
                        this.f147231i.m190441g(this.f147226d);
                        return;
                    }
                    try {
                        T tPoll = interfaceC69716g.poll();
                        if (tPoll == null) {
                            break;
                        }
                        InterfaceC80854v<? extends R> interfaceC80854vApply = this.f147227e.apply(tPoll);
                        Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                        InterfaceC80854v<? extends R> interfaceC80854v = interfaceC80854vApply;
                        C25676q<R> c25676q = new C25676q<>(this, this.f147229g);
                        arrayDeque.offer(c25676q);
                        interfaceC80854v.subscribe(c25676q);
                        i14++;
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f147234l.dispose();
                        interfaceC69716g.clear();
                        m114187e();
                        this.f147231i.m190437c(th4);
                        this.f147231i.m190441g(this.f147226d);
                        return;
                    }
                }
                this.f147239q = i14;
                if (this.f147237o) {
                    interfaceC69716g.clear();
                    m114187e();
                    return;
                }
                if (enumC60985i == EnumC60985i.IMMEDIATE && this.f147231i.get() != null) {
                    interfaceC69716g.clear();
                    m114187e();
                    this.f147231i.m190441g(this.f147226d);
                    return;
                }
                C25676q<R> c25676q2 = this.f147238p;
                if (c25676q2 == null) {
                    if (enumC60985i == EnumC60985i.BOUNDARY && this.f147231i.get() != null) {
                        interfaceC69716g.clear();
                        m114187e();
                        this.f147231i.m190441g(interfaceC80856x);
                        return;
                    }
                    boolean z15 = this.f147235m;
                    C25676q<R> c25676qPoll = arrayDeque.poll();
                    boolean z16 = c25676qPoll == null;
                    if (z15 && z16) {
                        if (this.f147231i.get() == null) {
                            interfaceC80856x.onComplete();
                            return;
                        }
                        interfaceC69716g.clear();
                        m114187e();
                        this.f147231i.m190441g(interfaceC80856x);
                        return;
                    }
                    if (!z16) {
                        this.f147238p = c25676qPoll;
                    }
                    c25676q2 = c25676qPoll;
                }
                if (c25676q2 != null) {
                    InterfaceC69716g<R> interfaceC69716gM76290b = c25676q2.m76290b();
                    while (!this.f147237o) {
                        boolean zM76289a = c25676q2.m76289a();
                        if (enumC60985i == EnumC60985i.IMMEDIATE && this.f147231i.get() != null) {
                            interfaceC69716g.clear();
                            m114187e();
                            this.f147231i.m190441g(interfaceC80856x);
                            return;
                        }
                        try {
                            rPoll = interfaceC69716gM76290b.poll();
                            z14 = rPoll == null;
                        } catch (Throwable th5) {
                            C86095a.m270326b(th5);
                            this.f147231i.m190437c(th5);
                            this.f147238p = null;
                            this.f147239q--;
                        }
                        if (zM76289a && z14) {
                            this.f147238p = null;
                            this.f147239q--;
                        } else if (!z14) {
                            interfaceC80856x.onNext(rPoll);
                        }
                    }
                    interfaceC69716g.clear();
                    m114187e();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // et3.InterfaceC25677r
        /* renamed from: d */
        public void mo76295d(C25676q<R> c25676q, R r14) {
            c25676q.m76290b().offer(r14);
            mo76294c();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147237o) {
                return;
            }
            this.f147237o = true;
            this.f147234l.dispose();
            this.f147231i.m190438d();
            m114188f();
        }

        /* renamed from: e */
        public void m114187e() {
            C25676q<R> c25676q = this.f147238p;
            if (c25676q != null) {
                c25676q.dispose();
            }
            while (true) {
                C25676q<R> c25676qPoll = this.f147232j.poll();
                if (c25676qPoll == null) {
                    return;
                } else {
                    c25676qPoll.dispose();
                }
            }
        }

        /* renamed from: f */
        public void m114188f() {
            if (getAndIncrement() == 0) {
                do {
                    this.f147233k.clear();
                    m114187e();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147237o;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147235m = true;
            mo76294c();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147231i.m190437c(th4)) {
                this.f147235m = true;
                mo76294c();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147236n == 0) {
                this.f147233k.offer(t14);
            }
            mo76294c();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147234l, interfaceC83962c)) {
                this.f147234l = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(3);
                    if (iMo25117b == 1) {
                        this.f147236n = iMo25117b;
                        this.f147233k = interfaceC69711b;
                        this.f147235m = true;
                        this.f147226d.onSubscribe(this);
                        mo76294c();
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f147236n = iMo25117b;
                        this.f147233k = interfaceC69711b;
                        this.f147226d.onSubscribe(this);
                        return;
                    }
                }
                this.f147233k = new C69718i(this.f147229g);
                this.f147226d.onSubscribe(this);
            }
        }
    }

    public C38108u(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, EnumC60985i enumC60985i, int i14, int i15) {
        super(interfaceC80854v);
        this.f147222e = interfaceC88525o;
        this.f147223f = enumC60985i;
        this.f147224g = i14;
        this.f147225h = i15;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147222e, this.f147224g, this.f147225h, this.f147223f));
    }
}
