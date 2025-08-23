package jt3;

import at3.C5401a;
import ct3.InterfaceC20656c;
import java.util.concurrent.atomic.AtomicInteger;
import st3.C69718i;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88514d;

/* compiled from: ObservableSequenceEqualSingle.java */
/* renamed from: jt3.f3 */
/* loaded from: classes11.dex */
public final class C38024f3<T> extends AbstractC80858z<Boolean> implements InterfaceC20656c<Boolean> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T> f146470d;

    /* renamed from: e */
    public final InterfaceC80854v<? extends T> f146471e;

    /* renamed from: f */
    public final InterfaceC88514d<? super T, ? super T> f146472f;

    /* renamed from: g */
    public final int f146473g;

    /* compiled from: ObservableSequenceEqualSingle.java */
    /* renamed from: jt3.f3$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = -6178010334400373240L;

        /* renamed from: d */
        public final InterfaceC80832a0<? super Boolean> f146474d;

        /* renamed from: e */
        public final InterfaceC88514d<? super T, ? super T> f146475e;

        /* renamed from: f */
        public final C5401a f146476f = new C5401a(2);

        /* renamed from: g */
        public final InterfaceC80854v<? extends T> f146477g;

        /* renamed from: h */
        public final InterfaceC80854v<? extends T> f146478h;

        /* renamed from: i */
        public final b<T>[] f146479i;

        /* renamed from: j */
        public volatile boolean f146480j;

        /* renamed from: k */
        public T f146481k;

        /* renamed from: l */
        public T f146482l;

        public a(InterfaceC80832a0<? super Boolean> interfaceC80832a0, int i14, InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC88514d<? super T, ? super T> interfaceC88514d) {
            this.f146474d = interfaceC80832a0;
            this.f146477g = interfaceC80854v;
            this.f146478h = interfaceC80854v2;
            this.f146475e = interfaceC88514d;
            this.f146479i = new b[]{new b<>(this, 0, i14), new b<>(this, 1, i14)};
        }

        /* renamed from: a */
        public void m114039a(C69718i<T> c69718i, C69718i<T> c69718i2) {
            this.f146480j = true;
            c69718i.clear();
            c69718i2.clear();
        }

        /* renamed from: b */
        public void m114040b() {
            Throwable th4;
            Throwable th5;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f146479i;
            b<T> bVar = bVarArr[0];
            C69718i<T> c69718i = bVar.f146484e;
            b<T> bVar2 = bVarArr[1];
            C69718i<T> c69718i2 = bVar2.f146484e;
            int iAddAndGet = 1;
            while (!this.f146480j) {
                boolean z14 = bVar.f146486g;
                if (z14 && (th5 = bVar.f146487h) != null) {
                    m114039a(c69718i, c69718i2);
                    this.f146474d.onError(th5);
                    return;
                }
                boolean z15 = bVar2.f146486g;
                if (z15 && (th4 = bVar2.f146487h) != null) {
                    m114039a(c69718i, c69718i2);
                    this.f146474d.onError(th4);
                    return;
                }
                if (this.f146481k == null) {
                    this.f146481k = c69718i.poll();
                }
                boolean z16 = this.f146481k == null;
                if (this.f146482l == null) {
                    this.f146482l = c69718i2.poll();
                }
                T t14 = this.f146482l;
                boolean z17 = t14 == null;
                if (z14 && z15 && z16 && z17) {
                    this.f146474d.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z14 && z15 && z16 != z17) {
                    m114039a(c69718i, c69718i2);
                    this.f146474d.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z16 && !z17) {
                    try {
                        if (!this.f146475e.test(this.f146481k, t14)) {
                            m114039a(c69718i, c69718i2);
                            this.f146474d.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.f146481k = null;
                            this.f146482l = null;
                        }
                    } catch (Throwable th6) {
                        C86095a.m270326b(th6);
                        m114039a(c69718i, c69718i2);
                        this.f146474d.onError(th6);
                        return;
                    }
                }
                if (z16 || z17) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c69718i.clear();
            c69718i2.clear();
        }

        /* renamed from: c */
        public boolean m114041c(InterfaceC83962c interfaceC83962c, int i14) {
            return this.f146476f.m25103a(i14, interfaceC83962c);
        }

        /* renamed from: d */
        public void m114042d() {
            b<T>[] bVarArr = this.f146479i;
            this.f146477g.subscribe(bVarArr[0]);
            this.f146478h.subscribe(bVarArr[1]);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146480j) {
                return;
            }
            this.f146480j = true;
            this.f146476f.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f146479i;
                bVarArr[0].f146484e.clear();
                bVarArr[1].f146484e.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146480j;
        }
    }

    /* compiled from: ObservableSequenceEqualSingle.java */
    /* renamed from: jt3.f3$b */
    public static final class b<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final a<T> f146483d;

        /* renamed from: e */
        public final C69718i<T> f146484e;

        /* renamed from: f */
        public final int f146485f;

        /* renamed from: g */
        public volatile boolean f146486g;

        /* renamed from: h */
        public Throwable f146487h;

        public b(a<T> aVar, int i14, int i15) {
            this.f146483d = aVar;
            this.f146485f = i14;
            this.f146484e = new C69718i<>(i15);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146486g = true;
            this.f146483d.m114040b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146487h = th4;
            this.f146486g = true;
            this.f146483d.m114040b();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146484e.offer(t14);
            this.f146483d.m114040b();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f146483d.m114041c(interfaceC83962c, this.f146485f);
        }
    }

    public C38024f3(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC88514d<? super T, ? super T> interfaceC88514d, int i14) {
        this.f146470d = interfaceC80854v;
        this.f146471e = interfaceC80854v2;
        this.f146472f = interfaceC88514d;
        this.f146473g = i14;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<Boolean> mo60559b() {
        return C74134a.m233751p(new C38018e3(this.f146470d, this.f146471e, this.f146472f, this.f146473g));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super Boolean> interfaceC80832a0) {
        a aVar = new a(interfaceC80832a0, this.f146473g, this.f146470d, this.f146471e, this.f146472f);
        interfaceC80832a0.onSubscribe(aVar);
        aVar.m114042d();
    }
}
