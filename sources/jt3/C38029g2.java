package jt3;

import at3.EnumC5403c;
import et3.AbstractC25662c;
import mt3.C53202p;
import st3.C69718i;
import st3.InterfaceC69711b;
import st3.InterfaceC69716g;
import tt3.C74134a;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableObserveOn.java */
/* renamed from: jt3.g2 */
/* loaded from: classes11.dex */
public final class C38029g2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final AbstractC80857y f146513e;

    /* renamed from: f */
    public final boolean f146514f;

    /* renamed from: g */
    public final int f146515g;

    /* compiled from: ObservableObserveOn.java */
    /* renamed from: jt3.g2$a */
    public static final class a<T> extends AbstractC25662c<T> implements InterfaceC80856x<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146516d;

        /* renamed from: e */
        public final AbstractC80857y.c f146517e;

        /* renamed from: f */
        public final boolean f146518f;

        /* renamed from: g */
        public final int f146519g;

        /* renamed from: h */
        public InterfaceC69716g<T> f146520h;

        /* renamed from: i */
        public InterfaceC83962c f146521i;

        /* renamed from: j */
        public Throwable f146522j;

        /* renamed from: k */
        public volatile boolean f146523k;

        /* renamed from: l */
        public volatile boolean f146524l;

        /* renamed from: m */
        public int f146525m;

        /* renamed from: n */
        public boolean f146526n;

        public a(InterfaceC80856x<? super T> interfaceC80856x, AbstractC80857y.c cVar, boolean z14, int i14) {
            this.f146516d = interfaceC80856x;
            this.f146517e = cVar;
            this.f146518f = z14;
            this.f146519g = i14;
        }

        /* renamed from: a */
        public boolean m114044a(boolean z14, boolean z15, InterfaceC80856x<? super T> interfaceC80856x) {
            if (this.f146524l) {
                this.f146520h.clear();
                return true;
            }
            if (!z14) {
                return false;
            }
            Throwable th4 = this.f146522j;
            if (this.f146518f) {
                if (!z15) {
                    return false;
                }
                this.f146524l = true;
                if (th4 != null) {
                    interfaceC80856x.onError(th4);
                } else {
                    interfaceC80856x.onComplete();
                }
                this.f146517e.dispose();
                return true;
            }
            if (th4 != null) {
                this.f146524l = true;
                this.f146520h.clear();
                interfaceC80856x.onError(th4);
                this.f146517e.dispose();
                return true;
            }
            if (!z15) {
                return false;
            }
            this.f146524l = true;
            interfaceC80856x.onComplete();
            this.f146517e.dispose();
            return true;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 2) == 0) {
                return 0;
            }
            this.f146526n = true;
            return 2;
        }

        /* renamed from: c */
        public void m114045c() {
            int iAddAndGet = 1;
            while (!this.f146524l) {
                boolean z14 = this.f146523k;
                Throwable th4 = this.f146522j;
                if (!this.f146518f && z14 && th4 != null) {
                    this.f146524l = true;
                    this.f146516d.onError(this.f146522j);
                    this.f146517e.dispose();
                    return;
                }
                this.f146516d.onNext(null);
                if (z14) {
                    this.f146524l = true;
                    Throwable th5 = this.f146522j;
                    if (th5 != null) {
                        this.f146516d.onError(th5);
                    } else {
                        this.f146516d.onComplete();
                    }
                    this.f146517e.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f146520h.clear();
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114046d() {
            /*
                r7 = this;
                st3.g<T> r0 = r7.f146520h
                ws3.x<? super T> r1 = r7.f146516d
                r2 = 1
                r3 = r2
            L6:
                boolean r4 = r7.f146523k
                boolean r5 = r0.isEmpty()
                boolean r4 = r7.m114044a(r4, r5, r1)
                if (r4 == 0) goto L13
                goto L2e
            L13:
                boolean r4 = r7.f146523k
                java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L33
                if (r5 != 0) goto L1d
                r6 = r2
                goto L1e
            L1d:
                r6 = 0
            L1e:
                boolean r4 = r7.m114044a(r4, r6, r1)
                if (r4 == 0) goto L25
                goto L2e
            L25:
                if (r6 == 0) goto L2f
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L6
            L2e:
                return
            L2f:
                r1.onNext(r5)
                goto L13
            L33:
                r3 = move-exception
                ys3.C86095a.m270326b(r3)
                r7.f146524l = r2
                xs3.c r2 = r7.f146521i
                r2.dispose()
                r0.clear()
                r1.onError(r3)
                ws3.y$c r7 = r7.f146517e
                r7.dispose()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38029g2.a.m114046d():void");
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146524l) {
                return;
            }
            this.f146524l = true;
            this.f146521i.dispose();
            this.f146517e.dispose();
            if (this.f146526n || getAndIncrement() != 0) {
                return;
            }
            this.f146520h.clear();
        }

        /* renamed from: e */
        public void m114047e() {
            if (getAndIncrement() == 0) {
                this.f146517e.mo166886b(this);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146524l;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return this.f146520h.isEmpty();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146523k) {
                return;
            }
            this.f146523k = true;
            m114047e();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146523k) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146522j = th4;
            this.f146523k = true;
            m114047e();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146523k) {
                return;
            }
            if (this.f146525m != 2) {
                this.f146520h.offer(t14);
            }
            m114047e();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146521i, interfaceC83962c)) {
                this.f146521i = interfaceC83962c;
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(7);
                    if (iMo25117b == 1) {
                        this.f146525m = iMo25117b;
                        this.f146520h = interfaceC69711b;
                        this.f146523k = true;
                        this.f146516d.onSubscribe(this);
                        m114047e();
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f146525m = iMo25117b;
                        this.f146520h = interfaceC69711b;
                        this.f146516d.onSubscribe(this);
                        return;
                    }
                }
                this.f146520h = new C69718i(this.f146519g);
                this.f146516d.onSubscribe(this);
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            return this.f146520h.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f146526n) {
                m114045c();
            } else {
                m114046d();
            }
        }
    }

    public C38029g2(InterfaceC80854v<T> interfaceC80854v, AbstractC80857y abstractC80857y, boolean z14, int i14) {
        super(interfaceC80854v);
        this.f146513e = abstractC80857y;
        this.f146514f = z14;
        this.f146515g = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        AbstractC80857y abstractC80857y = this.f146513e;
        if (abstractC80857y instanceof C53202p) {
            this.f146232d.subscribe(interfaceC80856x);
        } else {
            this.f146232d.subscribe(new a(interfaceC80856x, abstractC80857y.mo84788c(), this.f146514f, this.f146515g));
        }
    }
}
