package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60979c;
import st3.C69718i;
import st3.InterfaceC69711b;
import st3.InterfaceC69716g;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableSwitchMap.java */
/* renamed from: jt3.q3 */
/* loaded from: classes11.dex */
public final class C38090q3<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f147050e;

    /* renamed from: f */
    public final int f147051f;

    /* renamed from: g */
    public final boolean f147052g;

    /* compiled from: ObservableSwitchMap.java */
    /* renamed from: jt3.q3$a */
    public static final class a<T, R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<R> {
        private static final long serialVersionUID = 3837284832786408377L;

        /* renamed from: d */
        public final b<T, R> f147053d;

        /* renamed from: e */
        public final long f147054e;

        /* renamed from: f */
        public final int f147055f;

        /* renamed from: g */
        public volatile InterfaceC69716g<R> f147056g;

        /* renamed from: h */
        public volatile boolean f147057h;

        public a(b<T, R> bVar, long j14, int i14) {
            this.f147053d = bVar;
            this.f147054e = j14;
            this.f147055f = i14;
        }

        /* renamed from: a */
        public void m114137a() {
            EnumC5403c.m25104a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147054e == this.f147053d.f147068m) {
                this.f147057h = true;
                this.f147053d.m114139b();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147053d.m114140c(this, th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(R r14) {
            if (this.f147054e == this.f147053d.f147068m) {
                if (r14 != null) {
                    this.f147056g.offer(r14);
                }
                this.f147053d.m114139b();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this, interfaceC83962c)) {
                if (interfaceC83962c instanceof InterfaceC69711b) {
                    InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                    int iMo25117b = interfaceC69711b.mo25117b(7);
                    if (iMo25117b == 1) {
                        this.f147056g = interfaceC69711b;
                        this.f147057h = true;
                        this.f147053d.m114139b();
                        return;
                    } else if (iMo25117b == 2) {
                        this.f147056g = interfaceC69711b;
                        return;
                    }
                }
                this.f147056g = new C69718i(this.f147055f);
            }
        }
    }

    /* compiled from: ObservableSwitchMap.java */
    /* renamed from: jt3.q3$b */
    public static final class b<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: n */
        public static final a<Object, Object> f147058n;
        private static final long serialVersionUID = -3491074160481096299L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147059d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f147060e;

        /* renamed from: f */
        public final int f147061f;

        /* renamed from: g */
        public final boolean f147062g;

        /* renamed from: i */
        public volatile boolean f147064i;

        /* renamed from: j */
        public volatile boolean f147065j;

        /* renamed from: k */
        public InterfaceC83962c f147066k;

        /* renamed from: m */
        public volatile long f147068m;

        /* renamed from: l */
        public final AtomicReference<a<T, R>> f147067l = new AtomicReference<>();

        /* renamed from: h */
        public final C60979c f147063h = new C60979c();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f147058n = aVar;
            aVar.m114137a();
        }

        public b(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, boolean z14) {
            this.f147059d = interfaceC80856x;
            this.f147060e = interfaceC88525o;
            this.f147061f = i14;
            this.f147062g = z14;
        }

        /* renamed from: a */
        public void m114138a() {
            a aVar = (a) this.f147067l.getAndSet(f147058n);
            if (aVar != null) {
                aVar.m114137a();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:76:0x00bc A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0010 A[SYNTHETIC] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m114139b() {
            /*
                r13 = this;
                int r0 = r13.getAndIncrement()
                if (r0 == 0) goto L8
                goto Lc3
            L8:
                ws3.x<? super R> r0 = r13.f147059d
                java.util.concurrent.atomic.AtomicReference<jt3.q3$a<T, R>> r1 = r13.f147067l
                boolean r2 = r13.f147062g
                r3 = 1
                r4 = r3
            L10:
                boolean r5 = r13.f147065j
                if (r5 == 0) goto L16
                goto Lc3
            L16:
                boolean r5 = r13.f147064i
                r6 = 0
                if (r5 == 0) goto L52
                java.lang.Object r5 = r1.get()
                if (r5 != 0) goto L23
                r5 = r3
                goto L24
            L23:
                r5 = r6
            L24:
                if (r2 == 0) goto L3c
                if (r5 == 0) goto L52
                pt3.c r13 = r13.f147063h
                java.lang.Object r13 = r13.get()
                java.lang.Throwable r13 = (java.lang.Throwable) r13
                if (r13 == 0) goto L37
                r0.onError(r13)
                goto Lc3
            L37:
                r0.onComplete()
                goto Lc3
            L3c:
                pt3.c r7 = r13.f147063h
                java.lang.Object r7 = r7.get()
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L4c
                pt3.c r13 = r13.f147063h
                r13.m190441g(r0)
                return
            L4c:
                if (r5 == 0) goto L52
                r0.onComplete()
                return
            L52:
                java.lang.Object r5 = r1.get()
                jt3.q3$a r5 = (jt3.C38090q3.a) r5
                if (r5 == 0) goto Lbc
                st3.g<R> r7 = r5.f147056g
                if (r7 == 0) goto Lbc
                r8 = r6
            L5f:
                boolean r9 = r13.f147065j
                if (r9 == 0) goto L65
                goto Lc3
            L65:
                java.lang.Object r9 = r1.get()
                if (r5 == r9) goto L6d
            L6b:
                r8 = r3
                goto Lb4
            L6d:
                if (r2 != 0) goto L7f
                pt3.c r9 = r13.f147063h
                java.lang.Object r9 = r9.get()
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                if (r9 == 0) goto L7f
                pt3.c r13 = r13.f147063h
                r13.m190441g(r0)
                return
            L7f:
                boolean r9 = r5.f147057h
                r10 = 0
                java.lang.Object r11 = r7.poll()     // Catch: java.lang.Throwable -> L87
                goto La5
            L87:
                r8 = move-exception
                ys3.C86095a.m270326b(r8)
                pt3.c r11 = r13.f147063h
                r11.m190437c(r8)
                kotlin.C76896e1.m240924a(r1, r5, r10)
                if (r2 != 0) goto La0
                r13.m114138a()
                xs3.c r8 = r13.f147066k
                r8.dispose()
                r13.f147064i = r3
                goto La3
            La0:
                r5.m114137a()
            La3:
                r8 = r3
                r11 = r10
            La5:
                if (r11 != 0) goto La9
                r12 = r3
                goto Laa
            La9:
                r12 = r6
            Laa:
                if (r9 == 0) goto Lb2
                if (r12 == 0) goto Lb2
                kotlin.C76896e1.m240924a(r1, r5, r10)
                goto L6b
            Lb2:
                if (r12 == 0) goto Lb8
            Lb4:
                if (r8 == 0) goto Lbc
                goto L10
            Lb8:
                r0.onNext(r11)
                goto L5f
            Lbc:
                int r4 = -r4
                int r4 = r13.addAndGet(r4)
                if (r4 != 0) goto L10
            Lc3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38090q3.b.m114139b():void");
        }

        /* renamed from: c */
        public void m114140c(a<T, R> aVar, Throwable th4) {
            if (aVar.f147054e != this.f147068m || !this.f147063h.m190436b(th4)) {
                C74134a.m233755t(th4);
                return;
            }
            if (!this.f147062g) {
                this.f147066k.dispose();
                this.f147064i = true;
            }
            aVar.f147057h = true;
            m114139b();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147065j) {
                return;
            }
            this.f147065j = true;
            this.f147066k.dispose();
            m114138a();
            this.f147063h.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147065j;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147064i) {
                return;
            }
            this.f147064i = true;
            m114139b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147064i || !this.f147063h.m190436b(th4)) {
                C74134a.m233755t(th4);
                return;
            }
            if (!this.f147062g) {
                m114138a();
            }
            this.f147064i = true;
            m114139b();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            a<T, R> aVar;
            long j14 = this.f147068m + 1;
            this.f147068m = j14;
            a<T, R> aVar2 = this.f147067l.get();
            if (aVar2 != null) {
                aVar2.m114137a();
            }
            try {
                InterfaceC80854v<? extends R> interfaceC80854vApply = this.f147060e.apply(t14);
                Objects.requireNonNull(interfaceC80854vApply, "The ObservableSource returned is null");
                InterfaceC80854v<? extends R> interfaceC80854v = interfaceC80854vApply;
                a aVar3 = new a(this, j14, this.f147061f);
                do {
                    aVar = this.f147067l.get();
                    if (aVar == f147058n) {
                        return;
                    }
                } while (!C76896e1.m240924a(this.f147067l, aVar, aVar3));
                interfaceC80854v.subscribe(aVar3);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147066k.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147066k, interfaceC83962c)) {
                this.f147066k = interfaceC83962c;
                this.f147059d.onSubscribe(this);
            }
        }
    }

    public C38090q3(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, boolean z14) {
        super(interfaceC80854v);
        this.f147050e = interfaceC88525o;
        this.f147051f = i14;
        this.f147052g = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        if (C38000b3.m114003b(this.f146232d, interfaceC80856x, this.f147050e)) {
            return;
        }
        this.f146232d.subscribe(new b(interfaceC80856x, this.f147050e, this.f147051f, this.f147052g));
    }
}
