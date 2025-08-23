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
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableFlatMapMaybe.java */
/* renamed from: jt3.y0 */
/* loaded from: classes11.dex */
public final class C38129y0<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f147458e;

    /* renamed from: f */
    public final boolean f147459f;

    /* compiled from: ObservableFlatMapMaybe.java */
    /* renamed from: jt3.y0$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 8600231336733376951L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147460d;

        /* renamed from: e */
        public final boolean f147461e;

        /* renamed from: i */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f147465i;

        /* renamed from: k */
        public InterfaceC83962c f147467k;

        /* renamed from: l */
        public volatile boolean f147468l;

        /* renamed from: f */
        public final C83961b f147462f = new C83961b();

        /* renamed from: h */
        public final C60979c f147464h = new C60979c();

        /* renamed from: g */
        public final AtomicInteger f147463g = new AtomicInteger(1);

        /* renamed from: j */
        public final AtomicReference<C69718i<R>> f147466j = new AtomicReference<>();

        /* compiled from: ObservableFlatMapMaybe.java */
        /* renamed from: jt3.y0$a$a, reason: collision with other inner class name */
        public final class C89868a extends AtomicReference<InterfaceC83962c> implements InterfaceC80843k<R>, InterfaceC83962c {
            private static final long serialVersionUID = -502562646270949838L;

            public C89868a() {
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                EnumC5403c.m25104a(this);
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return EnumC5403c.m25105b(get());
            }

            @Override // ws3.InterfaceC80843k
            public void onComplete() {
                a.this.m114251e(this);
            }

            @Override // ws3.InterfaceC80843k
            public void onError(Throwable th4) {
                a.this.m114252f(this, th4);
            }

            @Override // ws3.InterfaceC80843k
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80843k
            public void onSuccess(R r14) {
                a.this.m114253g(this, r14);
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14) {
            this.f147460d = interfaceC80856x;
            this.f147465i = interfaceC88525o;
            this.f147461e = z14;
        }

        /* renamed from: a */
        public void m114247a() {
            C69718i<R> c69718i = this.f147466j.get();
            if (c69718i != null) {
                c69718i.clear();
            }
        }

        /* renamed from: b */
        public void m114248b() {
            if (getAndIncrement() == 0) {
                m114249c();
            }
        }

        /* renamed from: c */
        public void m114249c() {
            InterfaceC80856x<? super R> interfaceC80856x = this.f147460d;
            AtomicInteger atomicInteger = this.f147463g;
            AtomicReference<C69718i<R>> atomicReference = this.f147466j;
            int iAddAndGet = 1;
            while (!this.f147468l) {
                if (!this.f147461e && this.f147464h.get() != null) {
                    m114247a();
                    this.f147464h.m190441g(interfaceC80856x);
                    return;
                }
                boolean z14 = atomicInteger.get() == 0;
                C69718i<R> c69718i = atomicReference.get();
                C0006b c0006bPoll = c69718i != null ? c69718i.poll() : null;
                boolean z15 = c0006bPoll == null;
                if (z14 && z15) {
                    this.f147464h.m190441g(interfaceC80856x);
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
            m114247a();
        }

        /* renamed from: d */
        public C69718i<R> m114250d() {
            C69718i<R> c69718i = this.f147466j.get();
            if (c69718i != null) {
                return c69718i;
            }
            C69718i<R> c69718i2 = new C69718i<>(AbstractC80849q.bufferSize());
            return C76896e1.m240924a(this.f147466j, null, c69718i2) ? c69718i2 : this.f147466j.get();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147468l = true;
            this.f147467k.dispose();
            this.f147462f.dispose();
            this.f147464h.m190438d();
        }

        /* renamed from: e */
        public void m114251e(a<T, R>.C89868a c89868a) {
            this.f147462f.mo25120c(c89868a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z14 = this.f147463g.decrementAndGet() == 0;
                    C69718i<R> c69718i = this.f147466j.get();
                    if (z14 && (c69718i == null || c69718i.isEmpty())) {
                        this.f147464h.m190441g(this.f147460d);
                        return;
                    } else {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        m114249c();
                        return;
                    }
                }
            }
            this.f147463g.decrementAndGet();
            m114248b();
        }

        /* renamed from: f */
        public void m114252f(a<T, R>.C89868a c89868a, Throwable th4) {
            this.f147462f.mo25120c(c89868a);
            if (this.f147464h.m190437c(th4)) {
                if (!this.f147461e) {
                    this.f147467k.dispose();
                    this.f147462f.dispose();
                }
                this.f147463g.decrementAndGet();
                m114248b();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114253g(jt3.C38129y0.a<T, R>.C89868a r3, R r4) {
            /*
                r2 = this;
                xs3.b r0 = r2.f147462f
                r0.mo25120c(r3)
                int r3 = r2.get()
                if (r3 != 0) goto L42
                r3 = 0
                r0 = 1
                boolean r1 = r2.compareAndSet(r3, r0)
                if (r1 == 0) goto L42
                ws3.x<? super R> r1 = r2.f147460d
                r1.onNext(r4)
                java.util.concurrent.atomic.AtomicInteger r4 = r2.f147463g
                int r4 = r4.decrementAndGet()
                if (r4 != 0) goto L21
                r3 = r0
            L21:
                java.util.concurrent.atomic.AtomicReference<st3.i<R>> r4 = r2.f147466j
                java.lang.Object r4 = r4.get()
                st3.i r4 = (st3.C69718i) r4
                if (r3 == 0) goto L3b
                if (r4 == 0) goto L33
                boolean r3 = r4.isEmpty()
                if (r3 == 0) goto L3b
            L33:
                pt3.c r3 = r2.f147464h
                ws3.x<? super R> r2 = r2.f147460d
                r3.m190441g(r2)
                return
            L3b:
                int r3 = r2.decrementAndGet()
                if (r3 != 0) goto L57
                goto L56
            L42:
                st3.i r3 = r2.m114250d()
                monitor-enter(r3)
                r3.offer(r4)     // Catch: java.lang.Throwable -> L5b
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5b
                java.util.concurrent.atomic.AtomicInteger r3 = r2.f147463g
                r3.decrementAndGet()
                int r3 = r2.getAndIncrement()
                if (r3 == 0) goto L57
            L56:
                return
            L57:
                r2.m114249c()
                return
            L5b:
                r2 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L5b
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38129y0.a.m114253g(jt3.y0$a$a, java.lang.Object):void");
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147468l;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147463g.decrementAndGet();
            m114248b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147463g.decrementAndGet();
            if (this.f147464h.m190437c(th4)) {
                if (!this.f147461e) {
                    this.f147462f.dispose();
                }
                m114248b();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            try {
                InterfaceC80844l<? extends R> interfaceC80844lApply = this.f147465i.apply(t14);
                Objects.requireNonNull(interfaceC80844lApply, "The mapper returned a null MaybeSource");
                InterfaceC80844l<? extends R> interfaceC80844l = interfaceC80844lApply;
                this.f147463g.getAndIncrement();
                C89868a c89868a = new C89868a();
                if (this.f147468l || !this.f147462f.mo25118a(c89868a)) {
                    return;
                }
                interfaceC80844l.mo255813a(c89868a);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147467k.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147467k, interfaceC83962c)) {
                this.f147467k = interfaceC83962c;
                this.f147460d.onSubscribe(this);
            }
        }
    }

    public C38129y0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14) {
        super(interfaceC80854v);
        this.f147458e = interfaceC88525o;
        this.f147459f = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147458e, this.f147459f));
    }
}
