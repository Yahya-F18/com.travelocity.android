package jt3;

import at3.EnumC5403c;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60979c;
import st3.C69717h;
import st3.C69718i;
import st3.InterfaceC69711b;
import st3.InterfaceC69715f;
import st3.InterfaceC69716g;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableFlatMap.java */
/* renamed from: jt3.v0 */
/* loaded from: classes11.dex */
public final class C38114v0<T, U> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147321e;

    /* renamed from: f */
    public final boolean f147322f;

    /* renamed from: g */
    public final int f147323g;

    /* renamed from: h */
    public final int f147324h;

    /* compiled from: ObservableFlatMap.java */
    /* renamed from: jt3.v0$a */
    public static final class a<T, U> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<U> {
        private static final long serialVersionUID = -4606175640614850599L;

        /* renamed from: d */
        public final long f147325d;

        /* renamed from: e */
        public final b<T, U> f147326e;

        /* renamed from: f */
        public volatile boolean f147327f;

        /* renamed from: g */
        public volatile InterfaceC69716g<U> f147328g;

        /* renamed from: h */
        public int f147329h;

        public a(b<T, U> bVar, long j14) {
            this.f147325d = j14;
            this.f147326e = bVar;
        }

        /* renamed from: a */
        public void m114203a() {
            EnumC5403c.m25104a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147327f = true;
            this.f147326e.m114207d();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147326e.f147339k.m190437c(th4)) {
                b<T, U> bVar = this.f147326e;
                if (!bVar.f147334f) {
                    bVar.m114206c();
                }
                this.f147327f = true;
                this.f147326e.m114207d();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(U u14) {
            if (this.f147329h == 0) {
                this.f147326e.m114212j(u14, this);
            } else {
                this.f147326e.m114207d();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this, interfaceC83962c) && (interfaceC83962c instanceof InterfaceC69711b)) {
                InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                int iMo25117b = interfaceC69711b.mo25117b(7);
                if (iMo25117b == 1) {
                    this.f147329h = iMo25117b;
                    this.f147328g = interfaceC69711b;
                    this.f147327f = true;
                    this.f147326e.m114207d();
                    return;
                }
                if (iMo25117b == 2) {
                    this.f147329h = iMo25117b;
                    this.f147328g = interfaceC69711b;
                }
            }
        }
    }

    /* compiled from: ObservableFlatMap.java */
    /* renamed from: jt3.v0$b */
    public static final class b<T, U> extends AtomicInteger implements InterfaceC83962c, InterfaceC80856x<T> {
        private static final long serialVersionUID = -2117620485640801370L;

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f147332d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> f147333e;

        /* renamed from: f */
        public final boolean f147334f;

        /* renamed from: g */
        public final int f147335g;

        /* renamed from: h */
        public final int f147336h;

        /* renamed from: i */
        public volatile InterfaceC69715f<U> f147337i;

        /* renamed from: j */
        public volatile boolean f147338j;

        /* renamed from: k */
        public final C60979c f147339k = new C60979c();

        /* renamed from: l */
        public volatile boolean f147340l;

        /* renamed from: m */
        public final AtomicReference<a<?, ?>[]> f147341m;

        /* renamed from: n */
        public InterfaceC83962c f147342n;

        /* renamed from: o */
        public long f147343o;

        /* renamed from: p */
        public int f147344p;

        /* renamed from: q */
        public Queue<InterfaceC80854v<? extends U>> f147345q;

        /* renamed from: r */
        public int f147346r;

        /* renamed from: s */
        public static final a<?, ?>[] f147330s = new a[0];

        /* renamed from: t */
        public static final a<?, ?>[] f147331t = new a[0];

        public b(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, boolean z14, int i14, int i15) {
            this.f147332d = interfaceC80856x;
            this.f147333e = interfaceC88525o;
            this.f147334f = z14;
            this.f147335g = i14;
            this.f147336h = i15;
            if (i14 != Integer.MAX_VALUE) {
                this.f147345q = new ArrayDeque(i14);
            }
            this.f147341m = new AtomicReference<>(f147330s);
        }

        /* renamed from: a */
        public boolean m114204a(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f147341m.get();
                if (aVarArr == f147331t) {
                    aVar.m114203a();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!C76896e1.m240924a(this.f147341m, aVarArr, aVarArr2));
            return true;
        }

        /* renamed from: b */
        public boolean m114205b() {
            if (this.f147340l) {
                return true;
            }
            Throwable th4 = this.f147339k.get();
            if (this.f147334f || th4 == null) {
                return false;
            }
            m114206c();
            this.f147339k.m190441g(this.f147332d);
            return true;
        }

        /* renamed from: c */
        public boolean m114206c() {
            this.f147342n.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.f147341m;
            a<?, ?>[] aVarArr = f147331t;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet == aVarArr) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.m114203a();
            }
            return true;
        }

        /* renamed from: d */
        public void m114207d() {
            if (getAndIncrement() == 0) {
                m114208e();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147340l = true;
            if (m114206c()) {
                this.f147339k.m190438d();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:104:0x00c7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00c6 A[PHI: r4
  0x00c6: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00ac, B:66:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114208e() {
            /*
                Method dump skipped, instructions count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38114v0.b.m114208e():void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        public void m114209f(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.f147341m.get();
                int length = aVarArr.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        i14 = -1;
                        break;
                    } else if (aVarArr[i14] == aVar) {
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f147330s;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i14);
                    System.arraycopy(aVarArr, i14 + 1, aVarArr3, i14, (length - i14) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!C76896e1.m240924a(this.f147341m, aVarArr, aVarArr2));
        }

        /* renamed from: g */
        public void m114210g(InterfaceC80854v<? extends U> interfaceC80854v) {
            boolean z14;
            while (interfaceC80854v instanceof InterfaceC88528r) {
                if (!m114213n((InterfaceC88528r) interfaceC80854v) || this.f147335g == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        interfaceC80854v = this.f147345q.poll();
                        if (interfaceC80854v == null) {
                            z14 = true;
                            this.f147346r--;
                        } else {
                            z14 = false;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (z14) {
                    m114207d();
                    return;
                }
            }
            long j14 = this.f147343o;
            this.f147343o = 1 + j14;
            a<T, U> aVar = new a<>(this, j14);
            if (m114204a(aVar)) {
                interfaceC80854v.subscribe(aVar);
            }
        }

        /* renamed from: h */
        public void m114211h(int i14) {
            while (true) {
                int i15 = i14 - 1;
                if (i14 == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        InterfaceC80854v<? extends U> interfaceC80854vPoll = this.f147345q.poll();
                        if (interfaceC80854vPoll == null) {
                            this.f147346r--;
                        } else {
                            m114210g(interfaceC80854vPoll);
                        }
                    } finally {
                    }
                }
                i14 = i15;
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147340l;
        }

        /* renamed from: j */
        public void m114212j(U u14, a<T, U> aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f147332d.onNext(u14);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                InterfaceC69716g c69718i = aVar.f147328g;
                if (c69718i == null) {
                    c69718i = new C69718i(this.f147336h);
                    aVar.f147328g = c69718i;
                }
                c69718i.offer(u14);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m114208e();
        }

        /* renamed from: n */
        public boolean m114213n(InterfaceC88528r<? extends U> interfaceC88528r) {
            try {
                U u14 = interfaceC88528r.get();
                if (u14 == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.f147332d.onNext(u14);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    InterfaceC69715f<U> c69718i = this.f147337i;
                    if (c69718i == null) {
                        c69718i = this.f147335g == Integer.MAX_VALUE ? new C69718i<>(this.f147336h) : new C69717h<>(this.f147335g);
                        this.f147337i = c69718i;
                    }
                    c69718i.offer(u14);
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                m114208e();
                return true;
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147339k.m190437c(th4);
                m114207d();
                return true;
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147338j) {
                return;
            }
            this.f147338j = true;
            m114207d();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147338j) {
                C74134a.m233755t(th4);
            } else if (this.f147339k.m190437c(th4)) {
                this.f147338j = true;
                m114207d();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147338j) {
                return;
            }
            try {
                InterfaceC80854v<? extends U> interfaceC80854vApply = this.f147333e.apply(t14);
                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                InterfaceC80854v<? extends U> interfaceC80854v = interfaceC80854vApply;
                if (this.f147335g != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i14 = this.f147346r;
                            if (i14 == this.f147335g) {
                                this.f147345q.offer(interfaceC80854v);
                                return;
                            }
                            this.f147346r = i14 + 1;
                        } finally {
                        }
                    }
                }
                m114210g(interfaceC80854v);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147342n.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147342n, interfaceC83962c)) {
                this.f147342n = interfaceC83962c;
                this.f147332d.onSubscribe(this);
            }
        }
    }

    public C38114v0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, boolean z14, int i14, int i15) {
        super(interfaceC80854v);
        this.f147321e = interfaceC88525o;
        this.f147322f = z14;
        this.f147323g = i14;
        this.f147324h = i15;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        if (C38000b3.m114003b(this.f146232d, interfaceC80856x, this.f147321e)) {
            return;
        }
        this.f146232d.subscribe(new b(interfaceC80856x, this.f147321e, this.f147322f, this.f147323g, this.f147324h));
    }
}
