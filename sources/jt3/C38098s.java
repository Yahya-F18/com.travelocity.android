package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import st3.C69718i;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableCombineLatest.java */
/* renamed from: jt3.s */
/* loaded from: classes11.dex */
public final class C38098s<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T>[] f147142d;

    /* renamed from: e */
    public final Iterable<? extends InterfaceC80854v<? extends T>> f147143e;

    /* renamed from: f */
    public final InterfaceC88525o<? super Object[], ? extends R> f147144f;

    /* renamed from: g */
    public final int f147145g;

    /* renamed from: h */
    public final boolean f147146h;

    /* compiled from: ObservableCombineLatest.java */
    /* renamed from: jt3.s$a */
    public static final class a<T, R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -4823716997131257941L;

        /* renamed from: d */
        public final b<T, R> f147147d;

        /* renamed from: e */
        public final int f147148e;

        public a(b<T, R> bVar, int i14) {
            this.f147147d = bVar;
            this.f147148e = i14;
        }

        /* renamed from: a */
        public void m114169a() {
            EnumC5403c.m25104a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147147d.m114173d(this.f147148e);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147147d.m114174e(this.f147148e, th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147147d.m114175f(this.f147148e, t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    /* compiled from: ObservableCombineLatest.java */
    /* renamed from: jt3.s$b */
    public static final class b<T, R> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = 8567835998786448817L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147149d;

        /* renamed from: e */
        public final InterfaceC88525o<? super Object[], ? extends R> f147150e;

        /* renamed from: f */
        public final a<T, R>[] f147151f;

        /* renamed from: g */
        public Object[] f147152g;

        /* renamed from: h */
        public final C69718i<Object[]> f147153h;

        /* renamed from: i */
        public final boolean f147154i;

        /* renamed from: j */
        public volatile boolean f147155j;

        /* renamed from: k */
        public volatile boolean f147156k;

        /* renamed from: l */
        public final C60979c f147157l = new C60979c();

        /* renamed from: m */
        public int f147158m;

        /* renamed from: n */
        public int f147159n;

        public b(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14, int i15, boolean z14) {
            this.f147149d = interfaceC80856x;
            this.f147150e = interfaceC88525o;
            this.f147154i = z14;
            this.f147152g = new Object[i14];
            a<T, R>[] aVarArr = new a[i14];
            for (int i16 = 0; i16 < i14; i16++) {
                aVarArr[i16] = new a<>(this, i16);
            }
            this.f147151f = aVarArr;
            this.f147153h = new C69718i<>(i15);
        }

        /* renamed from: a */
        public void m114170a() {
            for (a<T, R> aVar : this.f147151f) {
                aVar.m114169a();
            }
        }

        /* renamed from: b */
        public void m114171b(C69718i<?> c69718i) {
            synchronized (this) {
                this.f147152g = null;
            }
            c69718i.clear();
        }

        /* renamed from: c */
        public void m114172c() {
            if (getAndIncrement() != 0) {
                return;
            }
            C69718i<Object[]> c69718i = this.f147153h;
            InterfaceC80856x<? super R> interfaceC80856x = this.f147149d;
            boolean z14 = this.f147154i;
            int iAddAndGet = 1;
            while (!this.f147155j) {
                if (!z14 && this.f147157l.get() != null) {
                    m114170a();
                    m114171b(c69718i);
                    this.f147157l.m190441g(interfaceC80856x);
                    return;
                }
                boolean z15 = this.f147156k;
                Object[] objArrPoll = c69718i.poll();
                boolean z16 = objArrPoll == null;
                if (z15 && z16) {
                    m114171b(c69718i);
                    this.f147157l.m190441g(interfaceC80856x);
                    return;
                }
                if (z16) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.f147150e.apply(objArrPoll);
                        Objects.requireNonNull(rApply, "The combiner returned a null value");
                        interfaceC80856x.onNext(rApply);
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f147157l.m190437c(th4);
                        m114170a();
                        m114171b(c69718i);
                        this.f147157l.m190441g(interfaceC80856x);
                        return;
                    }
                }
            }
            m114171b(c69718i);
            this.f147157l.m190438d();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114173d(int r4) {
            /*
                r3 = this;
                monitor-enter(r3)
                java.lang.Object[] r0 = r3.f147152g     // Catch: java.lang.Throwable -> L7
                if (r0 != 0) goto L9
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r4 = move-exception
                goto L27
            L9:
                r4 = r0[r4]     // Catch: java.lang.Throwable -> L7
                r1 = 1
                if (r4 != 0) goto L10
                r4 = r1
                goto L11
            L10:
                r4 = 0
            L11:
                if (r4 != 0) goto L1b
                int r2 = r3.f147159n     // Catch: java.lang.Throwable -> L7
                int r2 = r2 + r1
                r3.f147159n = r2     // Catch: java.lang.Throwable -> L7
                int r0 = r0.length     // Catch: java.lang.Throwable -> L7
                if (r2 != r0) goto L1d
            L1b:
                r3.f147156k = r1     // Catch: java.lang.Throwable -> L7
            L1d:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L7
                if (r4 == 0) goto L23
                r3.m114170a()
            L23:
                r3.m114172c()
                return
            L27:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L7
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38098s.b.m114173d(int):void");
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147155j) {
                return;
            }
            this.f147155j = true;
            m114170a();
            m114172c();
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:29:0x000e }] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114174e(int r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                pt3.c r0 = r2.f147157l
                boolean r4 = r0.m190437c(r4)
                if (r4 == 0) goto L36
                boolean r4 = r2.f147154i
                r0 = 1
                if (r4 == 0) goto L2e
                monitor-enter(r2)
                java.lang.Object[] r4 = r2.f147152g     // Catch: java.lang.Throwable -> L14
                if (r4 != 0) goto L16
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
                return
            L14:
                r3 = move-exception
                goto L2c
            L16:
                r3 = r4[r3]     // Catch: java.lang.Throwable -> L14
                if (r3 != 0) goto L1c
                r3 = r0
                goto L1d
            L1c:
                r3 = 0
            L1d:
                if (r3 != 0) goto L27
                int r1 = r2.f147159n     // Catch: java.lang.Throwable -> L14
                int r1 = r1 + r0
                r2.f147159n = r1     // Catch: java.lang.Throwable -> L14
                int r4 = r4.length     // Catch: java.lang.Throwable -> L14
                if (r1 != r4) goto L29
            L27:
                r2.f147156k = r0     // Catch: java.lang.Throwable -> L14
            L29:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
                r0 = r3
                goto L2e
            L2c:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
                throw r3
            L2e:
                if (r0 == 0) goto L33
                r2.m114170a()
            L33:
                r2.m114172c()
            L36:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38098s.b.m114174e(int, java.lang.Throwable):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        public void m114175f(int i14, T t14) {
            boolean z14;
            synchronized (this) {
                try {
                    Object[] objArr = this.f147152g;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i14];
                    int i15 = this.f147158m;
                    if (obj == null) {
                        i15++;
                        this.f147158m = i15;
                    }
                    objArr[i14] = t14;
                    if (i15 == objArr.length) {
                        this.f147153h.offer(objArr.clone());
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        m114172c();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: g */
        public void m114176g(InterfaceC80854v<? extends T>[] interfaceC80854vArr) {
            a<T, R>[] aVarArr = this.f147151f;
            int length = aVarArr.length;
            this.f147149d.onSubscribe(this);
            for (int i14 = 0; i14 < length && !this.f147156k && !this.f147155j; i14++) {
                interfaceC80854vArr[i14].subscribe(aVarArr[i14]);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147155j;
        }
    }

    public C38098s(InterfaceC80854v<? extends T>[] interfaceC80854vArr, Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14, boolean z14) {
        this.f147142d = interfaceC80854vArr;
        this.f147143e = iterable;
        this.f147144f = interfaceC88525o;
        this.f147145g = i14;
        this.f147146h = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        int length;
        InterfaceC80854v<? extends T>[] interfaceC80854vArr = this.f147142d;
        if (interfaceC80854vArr == null) {
            interfaceC80854vArr = new InterfaceC80854v[8];
            try {
                length = 0;
                for (InterfaceC80854v<? extends T> interfaceC80854v : this.f147143e) {
                    if (length == interfaceC80854vArr.length) {
                        InterfaceC80854v<? extends T>[] interfaceC80854vArr2 = new InterfaceC80854v[(length >> 2) + length];
                        System.arraycopy(interfaceC80854vArr, 0, interfaceC80854vArr2, 0, length);
                        interfaceC80854vArr = interfaceC80854vArr2;
                    }
                    int i14 = length + 1;
                    Objects.requireNonNull(interfaceC80854v, "The Iterator returned a null ObservableSource");
                    interfaceC80854vArr[length] = interfaceC80854v;
                    length = i14;
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                EnumC5404d.m25115r(th4, interfaceC80856x);
                return;
            }
        } else {
            length = interfaceC80854vArr.length;
        }
        int i15 = length;
        if (i15 == 0) {
            EnumC5404d.m25113p(interfaceC80856x);
        } else {
            new b(interfaceC80856x, this.f147144f, i15, this.f147145g, this.f147146h).m114176g(interfaceC80854vArr);
        }
    }
}
