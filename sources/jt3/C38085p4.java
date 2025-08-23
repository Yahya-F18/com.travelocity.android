package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import st3.C69718i;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableZip.java */
/* renamed from: jt3.p4 */
/* loaded from: classes11.dex */
public final class C38085p4<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T>[] f147014d;

    /* renamed from: e */
    public final Iterable<? extends InterfaceC80854v<? extends T>> f147015e;

    /* renamed from: f */
    public final InterfaceC88525o<? super Object[], ? extends R> f147016f;

    /* renamed from: g */
    public final int f147017g;

    /* renamed from: h */
    public final boolean f147018h;

    /* compiled from: ObservableZip.java */
    /* renamed from: jt3.p4$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = 2983708048395377667L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f147019d;

        /* renamed from: e */
        public final InterfaceC88525o<? super Object[], ? extends R> f147020e;

        /* renamed from: f */
        public final b<T, R>[] f147021f;

        /* renamed from: g */
        public final T[] f147022g;

        /* renamed from: h */
        public final boolean f147023h;

        /* renamed from: i */
        public volatile boolean f147024i;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14, boolean z14) {
            this.f147019d = interfaceC80856x;
            this.f147020e = interfaceC88525o;
            this.f147021f = new b[i14];
            this.f147022g = (T[]) new Object[i14];
            this.f147023h = z14;
        }

        /* renamed from: a */
        public void m114130a() {
            m114133d();
            m114131b();
        }

        /* renamed from: b */
        public void m114131b() {
            for (b<T, R> bVar : this.f147021f) {
                bVar.m114136a();
            }
        }

        /* renamed from: c */
        public boolean m114132c(boolean z14, boolean z15, InterfaceC80856x<? super R> interfaceC80856x, boolean z16, b<?, ?> bVar) {
            if (this.f147024i) {
                m114130a();
                return true;
            }
            if (!z14) {
                return false;
            }
            if (z16) {
                if (!z15) {
                    return false;
                }
                Throwable th4 = bVar.f147028g;
                this.f147024i = true;
                m114130a();
                if (th4 != null) {
                    interfaceC80856x.onError(th4);
                } else {
                    interfaceC80856x.onComplete();
                }
                return true;
            }
            Throwable th5 = bVar.f147028g;
            if (th5 != null) {
                this.f147024i = true;
                m114130a();
                interfaceC80856x.onError(th5);
                return true;
            }
            if (!z15) {
                return false;
            }
            this.f147024i = true;
            m114130a();
            interfaceC80856x.onComplete();
            return true;
        }

        /* renamed from: d */
        public void m114133d() {
            for (b<T, R> bVar : this.f147021f) {
                bVar.f147026e.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147024i) {
                return;
            }
            this.f147024i = true;
            m114131b();
            if (getAndIncrement() == 0) {
                m114133d();
            }
        }

        /* renamed from: e */
        public void m114134e() {
            Throwable th4;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.f147021f;
            InterfaceC80856x<? super R> interfaceC80856x = this.f147019d;
            T[] tArr = this.f147022g;
            boolean z14 = this.f147023h;
            int iAddAndGet = 1;
            while (true) {
                int i14 = 0;
                int i15 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i15] == null) {
                        boolean z15 = bVar.f147027f;
                        T tPoll = bVar.f147026e.poll();
                        boolean z16 = tPoll == null;
                        if (m114132c(z15, z16, interfaceC80856x, z14, bVar)) {
                            return;
                        }
                        if (z16) {
                            i14++;
                        } else {
                            tArr[i15] = tPoll;
                        }
                    } else if (bVar.f147027f && !z14 && (th4 = bVar.f147028g) != null) {
                        this.f147024i = true;
                        m114130a();
                        interfaceC80856x.onError(th4);
                        return;
                    }
                    i15++;
                }
                if (i14 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.f147020e.apply(tArr.clone());
                        Objects.requireNonNull(rApply, "The zipper returned a null value");
                        interfaceC80856x.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th5) {
                        C86095a.m270326b(th5);
                        m114130a();
                        interfaceC80856x.onError(th5);
                        return;
                    }
                }
            }
        }

        /* renamed from: f */
        public void m114135f(InterfaceC80854v<? extends T>[] interfaceC80854vArr, int i14) {
            b<T, R>[] bVarArr = this.f147021f;
            int length = bVarArr.length;
            for (int i15 = 0; i15 < length; i15++) {
                bVarArr[i15] = new b<>(this, i14);
            }
            lazySet(0);
            this.f147019d.onSubscribe(this);
            for (int i16 = 0; i16 < length && !this.f147024i; i16++) {
                interfaceC80854vArr[i16].subscribe(bVarArr[i16]);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147024i;
        }
    }

    /* compiled from: ObservableZip.java */
    /* renamed from: jt3.p4$b */
    public static final class b<T, R> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final a<T, R> f147025d;

        /* renamed from: e */
        public final C69718i<T> f147026e;

        /* renamed from: f */
        public volatile boolean f147027f;

        /* renamed from: g */
        public Throwable f147028g;

        /* renamed from: h */
        public final AtomicReference<InterfaceC83962c> f147029h = new AtomicReference<>();

        public b(a<T, R> aVar, int i14) {
            this.f147025d = aVar;
            this.f147026e = new C69718i<>(i14);
        }

        /* renamed from: a */
        public void m114136a() {
            EnumC5403c.m25104a(this.f147029h);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147027f = true;
            this.f147025d.m114134e();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147028g = th4;
            this.f147027f = true;
            this.f147025d.m114134e();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f147026e.offer(t14);
            this.f147025d.m114134e();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f147029h, interfaceC83962c);
        }
    }

    public C38085p4(InterfaceC80854v<? extends T>[] interfaceC80854vArr, Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14, boolean z14) {
        this.f147014d = interfaceC80854vArr;
        this.f147015e = iterable;
        this.f147016f = interfaceC88525o;
        this.f147017g = i14;
        this.f147018h = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        int length;
        InterfaceC80854v<? extends T>[] interfaceC80854vArr = this.f147014d;
        if (interfaceC80854vArr == null) {
            interfaceC80854vArr = new InterfaceC80854v[8];
            length = 0;
            for (InterfaceC80854v<? extends T> interfaceC80854v : this.f147015e) {
                if (length == interfaceC80854vArr.length) {
                    InterfaceC80854v<? extends T>[] interfaceC80854vArr2 = new InterfaceC80854v[(length >> 2) + length];
                    System.arraycopy(interfaceC80854vArr, 0, interfaceC80854vArr2, 0, length);
                    interfaceC80854vArr = interfaceC80854vArr2;
                }
                interfaceC80854vArr[length] = interfaceC80854v;
                length++;
            }
        } else {
            length = interfaceC80854vArr.length;
        }
        if (length == 0) {
            EnumC5404d.m25113p(interfaceC80856x);
        } else {
            new a(interfaceC80856x, this.f147016f, length, this.f147018h).m114135f(interfaceC80854vArr, this.f147017g);
        }
    }
}
