package gt3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import ot3.EnumC58361b;
import p002a0.C0006b;
import pt3.C60979c;
import pt3.C60980d;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import st3.C69718i;
import ws3.AbstractC80838f;
import ws3.InterfaceC80841i;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: FlowableFlatMapMaybe.java */
/* renamed from: gt3.d */
/* loaded from: classes11.dex */
public final class C30671d<T, R> extends AbstractC30669b<T, R> {

    /* renamed from: f */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f114631f;

    /* renamed from: g */
    public final boolean f114632g;

    /* renamed from: h */
    public final int f114633h;

    /* compiled from: FlowableFlatMapMaybe.java */
    /* renamed from: gt3.d$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80841i<T>, InterfaceC66732c {
        private static final long serialVersionUID = 8600231336733376951L;

        /* renamed from: d */
        public final InterfaceC66731b<? super R> f114634d;

        /* renamed from: e */
        public final boolean f114635e;

        /* renamed from: f */
        public final int f114636f;

        /* renamed from: k */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f114641k;

        /* renamed from: m */
        public InterfaceC66732c f114643m;

        /* renamed from: n */
        public volatile boolean f114644n;

        /* renamed from: g */
        public final AtomicLong f114637g = new AtomicLong();

        /* renamed from: h */
        public final C83961b f114638h = new C83961b();

        /* renamed from: j */
        public final C60979c f114640j = new C60979c();

        /* renamed from: i */
        public final AtomicInteger f114639i = new AtomicInteger(1);

        /* renamed from: l */
        public final AtomicReference<C69718i<R>> f114642l = new AtomicReference<>();

        /* compiled from: FlowableFlatMapMaybe.java */
        /* renamed from: gt3.d$a$a, reason: collision with other inner class name */
        public final class C89731a extends AtomicReference<InterfaceC83962c> implements InterfaceC80843k<R>, InterfaceC83962c {
            private static final long serialVersionUID = -502562646270949838L;

            public C89731a() {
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
                a.this.m91558g(this);
            }

            @Override // ws3.InterfaceC80843k
            public void onError(Throwable th4) {
                a.this.m91559h(this, th4);
            }

            @Override // ws3.InterfaceC80843k
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80843k
            public void onSuccess(R r14) {
                a.this.m91560i(this, r14);
            }
        }

        public a(InterfaceC66731b<? super R> interfaceC66731b, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14, int i14) {
            this.f114634d = interfaceC66731b;
            this.f114641k = interfaceC88525o;
            this.f114635e = z14;
            this.f114636f = i14;
        }

        /* renamed from: b */
        public static boolean m91553b(boolean z14, C69718i<?> c69718i) {
            if (z14) {
                return c69718i == null || c69718i.isEmpty();
            }
            return false;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114643m, interfaceC66732c)) {
                this.f114643m = interfaceC66732c;
                this.f114634d.mo91540a(this);
                int i14 = this.f114636f;
                if (i14 == Integer.MAX_VALUE) {
                    interfaceC66732c.request(Long.MAX_VALUE);
                } else {
                    interfaceC66732c.request(i14);
                }
            }
        }

        /* renamed from: c */
        public void m91554c() {
            C69718i<R> c69718i = this.f114642l.get();
            if (c69718i != null) {
                c69718i.clear();
            }
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            this.f114644n = true;
            this.f114643m.cancel();
            this.f114638h.dispose();
            this.f114640j.m190438d();
        }

        /* renamed from: d */
        public void m91555d() {
            if (getAndIncrement() == 0) {
                m91556e();
            }
        }

        /* renamed from: e */
        public void m91556e() {
            InterfaceC66731b<? super R> interfaceC66731b = this.f114634d;
            AtomicInteger atomicInteger = this.f114639i;
            AtomicReference<C69718i<R>> atomicReference = this.f114642l;
            int iAddAndGet = 1;
            do {
                long j14 = this.f114637g.get();
                long j15 = 0;
                while (true) {
                    if (j15 == j14) {
                        break;
                    }
                    if (this.f114644n) {
                        m91554c();
                        return;
                    }
                    if (!this.f114635e && this.f114640j.get() != null) {
                        m91554c();
                        this.f114640j.m190439e(interfaceC66731b);
                        return;
                    }
                    boolean z14 = atomicInteger.get() == 0;
                    C69718i<R> c69718i = atomicReference.get();
                    C0006b c0006bPoll = c69718i != null ? c69718i.poll() : null;
                    boolean z15 = c0006bPoll == null;
                    if (z14 && z15) {
                        this.f114640j.m190439e(interfaceC66731b);
                        return;
                    } else {
                        if (z15) {
                            break;
                        }
                        interfaceC66731b.onNext(c0006bPoll);
                        j15++;
                    }
                }
                if (j15 == j14) {
                    if (this.f114644n) {
                        m91554c();
                        return;
                    }
                    if (!this.f114635e && this.f114640j.get() != null) {
                        m91554c();
                        this.f114640j.m190439e(interfaceC66731b);
                        return;
                    }
                    boolean z16 = atomicInteger.get() == 0;
                    C69718i<R> c69718i2 = atomicReference.get();
                    boolean z17 = c69718i2 == null || c69718i2.isEmpty();
                    if (z16 && z17) {
                        this.f114640j.m190439e(interfaceC66731b);
                        return;
                    }
                }
                if (j15 != 0) {
                    C60980d.m190444c(this.f114637g, j15);
                    if (this.f114636f != Integer.MAX_VALUE) {
                        this.f114643m.request(j15);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* renamed from: f */
        public C69718i<R> m91557f() {
            C69718i<R> c69718i = this.f114642l.get();
            if (c69718i != null) {
                return c69718i;
            }
            C69718i<R> c69718i2 = new C69718i<>(AbstractC80838f.m255792b());
            return C76896e1.m240924a(this.f114642l, null, c69718i2) ? c69718i2 : this.f114642l.get();
        }

        /* renamed from: g */
        public void m91558g(a<T, R>.C89731a c89731a) {
            this.f114638h.mo25120c(c89731a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    if (m91553b(this.f114639i.decrementAndGet() == 0, this.f114642l.get())) {
                        this.f114640j.m190439e(this.f114634d);
                        return;
                    }
                    if (this.f114636f != Integer.MAX_VALUE) {
                        this.f114643m.request(1L);
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    m91556e();
                    return;
                }
            }
            this.f114639i.decrementAndGet();
            if (this.f114636f != Integer.MAX_VALUE) {
                this.f114643m.request(1L);
            }
            m91555d();
        }

        /* renamed from: h */
        public void m91559h(a<T, R>.C89731a c89731a, Throwable th4) {
            this.f114638h.mo25120c(c89731a);
            if (this.f114640j.m190437c(th4)) {
                if (!this.f114635e) {
                    this.f114643m.cancel();
                    this.f114638h.dispose();
                } else if (this.f114636f != Integer.MAX_VALUE) {
                    this.f114643m.request(1L);
                }
                this.f114639i.decrementAndGet();
                m91555d();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
        /* renamed from: i */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m91560i(gt3.C30671d.a<T, R>.C89731a r5, R r6) {
            /*
                r4 = this;
                xs3.b r0 = r4.f114638h
                r0.mo25120c(r5)
                int r5 = r4.get()
                if (r5 != 0) goto L6a
                r5 = 0
                r0 = 1
                boolean r1 = r4.compareAndSet(r5, r0)
                if (r1 == 0) goto L6a
                java.util.concurrent.atomic.AtomicInteger r1 = r4.f114639i
                int r1 = r1.decrementAndGet()
                if (r1 != 0) goto L1c
                r5 = r0
            L1c:
                java.util.concurrent.atomic.AtomicLong r0 = r4.f114637g
                long r0 = r0.get()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L57
                rx3.b<? super R> r0 = r4.f114634d
                r0.onNext(r6)
                java.util.concurrent.atomic.AtomicReference<st3.i<R>> r6 = r4.f114642l
                java.lang.Object r6 = r6.get()
                st3.i r6 = (st3.C69718i) r6
                boolean r5 = m91553b(r5, r6)
                if (r5 == 0) goto L43
                pt3.c r5 = r4.f114640j
                rx3.b<? super R> r4 = r4.f114634d
                r5.m190439e(r4)
                return
            L43:
                java.util.concurrent.atomic.AtomicLong r5 = r4.f114637g
                r0 = 1
                pt3.C60980d.m190444c(r5, r0)
                int r5 = r4.f114636f
                r6 = 2147483647(0x7fffffff, float:NaN)
                if (r5 == r6) goto L60
                rx3.c r5 = r4.f114643m
                r5.request(r0)
                goto L60
            L57:
                st3.i r5 = r4.m91557f()
                monitor-enter(r5)
                r5.offer(r6)     // Catch: java.lang.Throwable -> L67
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L67
            L60:
                int r5 = r4.decrementAndGet()
                if (r5 != 0) goto L7f
                goto L7e
            L67:
                r4 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L67
                throw r4
            L6a:
                st3.i r5 = r4.m91557f()
                monitor-enter(r5)
                r5.offer(r6)     // Catch: java.lang.Throwable -> L83
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
                java.util.concurrent.atomic.AtomicInteger r5 = r4.f114639i
                r5.decrementAndGet()
                int r5 = r4.getAndIncrement()
                if (r5 == 0) goto L7f
            L7e:
                return
            L7f:
                r4.m91556e()
                return
            L83:
                r4 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: gt3.C30671d.a.m91560i(gt3.d$a$a, java.lang.Object):void");
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            this.f114639i.decrementAndGet();
            m91555d();
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            this.f114639i.decrementAndGet();
            if (this.f114640j.m190437c(th4)) {
                if (!this.f114635e) {
                    this.f114638h.dispose();
                }
                m91555d();
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            try {
                InterfaceC80844l<? extends R> interfaceC80844lApply = this.f114641k.apply(t14);
                Objects.requireNonNull(interfaceC80844lApply, "The mapper returned a null MaybeSource");
                InterfaceC80844l<? extends R> interfaceC80844l = interfaceC80844lApply;
                this.f114639i.getAndIncrement();
                C89731a c89731a = new C89731a();
                if (this.f114644n || !this.f114638h.mo25118a(c89731a)) {
                    return;
                }
                interfaceC80844l.mo255813a(c89731a);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f114643m.cancel();
                onError(th4);
            }
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
            if (EnumC58361b.m182628p(j14)) {
                C60980d.m190442a(this.f114637g, j14);
                m91555d();
            }
        }
    }

    public C30671d(AbstractC80838f<T> abstractC80838f, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14, int i14) {
        super(abstractC80838f);
        this.f114631f = interfaceC88525o;
        this.f114632g = z14;
        this.f114633h = i14;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super R> interfaceC66731b) {
        this.f114617e.m255806p(new a(interfaceC66731b, this.f114631f, this.f114632g, this.f114633h));
    }
}
