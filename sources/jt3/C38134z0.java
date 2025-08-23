package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import p002a0.C0006b;
import pt3.C60979c;
import st3.C69718i;
import ws3.AbstractC80849q;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableFlatMapSingle.java */
/* renamed from: jt3.z0 */
/* loaded from: classes11.dex */
public final class C38134z0<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f147494e;

    /* renamed from: f */
    public final boolean f147495f;

    /* compiled from: ObservableFlatMapSingle.java */
    /* renamed from: jt3.z0$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 8600231336733376951L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147496d;

        /* renamed from: e */
        public final boolean f147497e;

        /* renamed from: i */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f147501i;

        /* renamed from: k */
        public InterfaceC83962c f147503k;

        /* renamed from: l */
        public volatile boolean f147504l;

        /* renamed from: f */
        public final C83961b f147498f = new C83961b();

        /* renamed from: h */
        public final C60979c f147500h = new C60979c();

        /* renamed from: g */
        public final AtomicInteger f147499g = new AtomicInteger(1);

        /* renamed from: j */
        public final AtomicReference<C69718i<R>> f147502j = new AtomicReference<>();

        /* compiled from: ObservableFlatMapSingle.java */
        /* renamed from: jt3.z0$a$a, reason: collision with other inner class name */
        public final class C89870a extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<R>, InterfaceC83962c {
            private static final long serialVersionUID = -502562646270949838L;

            public C89870a() {
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                EnumC5403c.m25104a(this);
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return EnumC5403c.m25105b(get());
            }

            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable th4) {
                a.this.m114262e(this, th4);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(R r14) {
                a.this.m114263f(this, r14);
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14) {
            this.f147496d = interfaceC80856x;
            this.f147501i = interfaceC88525o;
            this.f147497e = z14;
        }

        /* renamed from: a */
        public void m114258a() {
            C69718i<R> c69718i = this.f147502j.get();
            if (c69718i != null) {
                c69718i.clear();
            }
        }

        /* renamed from: b */
        public void m114259b() {
            if (getAndIncrement() == 0) {
                m114260c();
            }
        }

        /* renamed from: c */
        public void m114260c() {
            InterfaceC80856x<? super R> interfaceC80856x = this.f147496d;
            AtomicInteger atomicInteger = this.f147499g;
            AtomicReference<C69718i<R>> atomicReference = this.f147502j;
            int iAddAndGet = 1;
            while (!this.f147504l) {
                if (!this.f147497e && this.f147500h.get() != null) {
                    m114258a();
                    this.f147500h.m190441g(interfaceC80856x);
                    return;
                }
                boolean z14 = atomicInteger.get() == 0;
                C69718i<R> c69718i = atomicReference.get();
                C0006b c0006bPoll = c69718i != null ? c69718i.poll() : null;
                boolean z15 = c0006bPoll == null;
                if (z14 && z15) {
                    this.f147500h.m190441g(this.f147496d);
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
            m114258a();
        }

        /* renamed from: d */
        public C69718i<R> m114261d() {
            C69718i<R> c69718i = this.f147502j.get();
            if (c69718i != null) {
                return c69718i;
            }
            C69718i<R> c69718i2 = new C69718i<>(AbstractC80849q.bufferSize());
            return C76896e1.m240924a(this.f147502j, null, c69718i2) ? c69718i2 : this.f147502j.get();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147504l = true;
            this.f147503k.dispose();
            this.f147498f.dispose();
            this.f147500h.m190438d();
        }

        /* renamed from: e */
        public void m114262e(a<T, R>.C89870a c89870a, Throwable th4) {
            this.f147498f.mo25120c(c89870a);
            if (this.f147500h.m190437c(th4)) {
                if (!this.f147497e) {
                    this.f147503k.dispose();
                    this.f147498f.dispose();
                }
                this.f147499g.decrementAndGet();
                m114259b();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114263f(jt3.C38134z0.a<T, R>.C89870a r3, R r4) {
            /*
                r2 = this;
                xs3.b r0 = r2.f147498f
                r0.mo25120c(r3)
                int r3 = r2.get()
                if (r3 != 0) goto L42
                r3 = 0
                r0 = 1
                boolean r1 = r2.compareAndSet(r3, r0)
                if (r1 == 0) goto L42
                ws3.x<? super R> r1 = r2.f147496d
                r1.onNext(r4)
                java.util.concurrent.atomic.AtomicInteger r4 = r2.f147499g
                int r4 = r4.decrementAndGet()
                if (r4 != 0) goto L21
                r3 = r0
            L21:
                java.util.concurrent.atomic.AtomicReference<st3.i<R>> r4 = r2.f147502j
                java.lang.Object r4 = r4.get()
                st3.i r4 = (st3.C69718i) r4
                if (r3 == 0) goto L3b
                if (r4 == 0) goto L33
                boolean r3 = r4.isEmpty()
                if (r3 == 0) goto L3b
            L33:
                pt3.c r3 = r2.f147500h
                ws3.x<? super R> r2 = r2.f147496d
                r3.m190441g(r2)
                return
            L3b:
                int r3 = r2.decrementAndGet()
                if (r3 != 0) goto L57
                goto L56
            L42:
                st3.i r3 = r2.m114261d()
                monitor-enter(r3)
                r3.offer(r4)     // Catch: java.lang.Throwable -> L5b
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5b
                java.util.concurrent.atomic.AtomicInteger r3 = r2.f147499g
                r3.decrementAndGet()
                int r3 = r2.getAndIncrement()
                if (r3 == 0) goto L57
            L56:
                return
            L57:
                r2.m114260c()
                return
            L5b:
                r2 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5b
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38134z0.a.m114263f(jt3.z0$a$a, java.lang.Object):void");
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147504l;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147499g.decrementAndGet();
            m114259b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147499g.decrementAndGet();
            if (this.f147500h.m190437c(th4)) {
                if (!this.f147497e) {
                    this.f147498f.dispose();
                }
                m114259b();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            try {
                InterfaceC80834b0<? extends R> interfaceC80834b0Apply = this.f147501i.apply(t14);
                Objects.requireNonNull(interfaceC80834b0Apply, "The mapper returned a null SingleSource");
                InterfaceC80834b0<? extends R> interfaceC80834b0 = interfaceC80834b0Apply;
                this.f147499g.getAndIncrement();
                C89870a c89870a = new C89870a();
                if (this.f147504l || !this.f147498f.mo25118a(c89870a)) {
                    return;
                }
                interfaceC80834b0.mo255791a(c89870a);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147503k.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147503k, interfaceC83962c)) {
                this.f147503k = interfaceC83962c;
                this.f147496d.onSubscribe(this);
            }
        }
    }

    public C38134z0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14) {
        super(interfaceC80854v);
        this.f147494e = interfaceC88525o;
        this.f147495f = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147494e, this.f147495f));
    }
}
