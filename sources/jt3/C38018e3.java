package jt3;

import at3.C5401a;
import java.util.concurrent.atomic.AtomicInteger;
import st3.C69718i;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88514d;

/* compiled from: ObservableSequenceEqual.java */
/* renamed from: jt3.e3 */
/* loaded from: classes11.dex */
public final class C38018e3<T> extends AbstractC80849q<Boolean> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T> f146424d;

    /* renamed from: e */
    public final InterfaceC80854v<? extends T> f146425e;

    /* renamed from: f */
    public final InterfaceC88514d<? super T, ? super T> f146426f;

    /* renamed from: g */
    public final int f146427g;

    /* compiled from: ObservableSequenceEqual.java */
    /* renamed from: jt3.e3$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = -6178010334400373240L;

        /* renamed from: d */
        public final InterfaceC80856x<? super Boolean> f146428d;

        /* renamed from: e */
        public final InterfaceC88514d<? super T, ? super T> f146429e;

        /* renamed from: f */
        public final C5401a f146430f = new C5401a(2);

        /* renamed from: g */
        public final InterfaceC80854v<? extends T> f146431g;

        /* renamed from: h */
        public final InterfaceC80854v<? extends T> f146432h;

        /* renamed from: i */
        public final b<T>[] f146433i;

        /* renamed from: j */
        public volatile boolean f146434j;

        /* renamed from: k */
        public T f146435k;

        /* renamed from: l */
        public T f146436l;

        public a(InterfaceC80856x<? super Boolean> interfaceC80856x, int i14, InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC88514d<? super T, ? super T> interfaceC88514d) {
            this.f146428d = interfaceC80856x;
            this.f146431g = interfaceC80854v;
            this.f146432h = interfaceC80854v2;
            this.f146429e = interfaceC88514d;
            this.f146433i = new b[]{new b<>(this, 0, i14), new b<>(this, 1, i14)};
        }

        /* renamed from: a */
        public void m114035a(C69718i<T> c69718i, C69718i<T> c69718i2) {
            this.f146434j = true;
            c69718i.clear();
            c69718i2.clear();
        }

        /* renamed from: b */
        public void m114036b() {
            Throwable th4;
            Throwable th5;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f146433i;
            b<T> bVar = bVarArr[0];
            C69718i<T> c69718i = bVar.f146438e;
            b<T> bVar2 = bVarArr[1];
            C69718i<T> c69718i2 = bVar2.f146438e;
            int iAddAndGet = 1;
            while (!this.f146434j) {
                boolean z14 = bVar.f146440g;
                if (z14 && (th5 = bVar.f146441h) != null) {
                    m114035a(c69718i, c69718i2);
                    this.f146428d.onError(th5);
                    return;
                }
                boolean z15 = bVar2.f146440g;
                if (z15 && (th4 = bVar2.f146441h) != null) {
                    m114035a(c69718i, c69718i2);
                    this.f146428d.onError(th4);
                    return;
                }
                if (this.f146435k == null) {
                    this.f146435k = c69718i.poll();
                }
                boolean z16 = this.f146435k == null;
                if (this.f146436l == null) {
                    this.f146436l = c69718i2.poll();
                }
                T t14 = this.f146436l;
                boolean z17 = t14 == null;
                if (z14 && z15 && z16 && z17) {
                    this.f146428d.onNext(Boolean.TRUE);
                    this.f146428d.onComplete();
                    return;
                }
                if (z14 && z15 && z16 != z17) {
                    m114035a(c69718i, c69718i2);
                    this.f146428d.onNext(Boolean.FALSE);
                    this.f146428d.onComplete();
                    return;
                }
                if (!z16 && !z17) {
                    try {
                        if (!this.f146429e.test(this.f146435k, t14)) {
                            m114035a(c69718i, c69718i2);
                            this.f146428d.onNext(Boolean.FALSE);
                            this.f146428d.onComplete();
                            return;
                        }
                        this.f146435k = null;
                        this.f146436l = null;
                    } catch (Throwable th6) {
                        C86095a.m270326b(th6);
                        m114035a(c69718i, c69718i2);
                        this.f146428d.onError(th6);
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
        public boolean m114037c(InterfaceC83962c interfaceC83962c, int i14) {
            return this.f146430f.m25103a(i14, interfaceC83962c);
        }

        /* renamed from: d */
        public void m114038d() {
            b<T>[] bVarArr = this.f146433i;
            this.f146431g.subscribe(bVarArr[0]);
            this.f146432h.subscribe(bVarArr[1]);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146434j) {
                return;
            }
            this.f146434j = true;
            this.f146430f.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f146433i;
                bVarArr[0].f146438e.clear();
                bVarArr[1].f146438e.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146434j;
        }
    }

    /* compiled from: ObservableSequenceEqual.java */
    /* renamed from: jt3.e3$b */
    public static final class b<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final a<T> f146437d;

        /* renamed from: e */
        public final C69718i<T> f146438e;

        /* renamed from: f */
        public final int f146439f;

        /* renamed from: g */
        public volatile boolean f146440g;

        /* renamed from: h */
        public Throwable f146441h;

        public b(a<T> aVar, int i14, int i15) {
            this.f146437d = aVar;
            this.f146439f = i14;
            this.f146438e = new C69718i<>(i15);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146440g = true;
            this.f146437d.m114036b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146441h = th4;
            this.f146440g = true;
            this.f146437d.m114036b();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146438e.offer(t14);
            this.f146437d.m114036b();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f146437d.m114037c(interfaceC83962c, this.f146439f);
        }
    }

    public C38018e3(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC88514d<? super T, ? super T> interfaceC88514d, int i14) {
        this.f146424d = interfaceC80854v;
        this.f146425e = interfaceC80854v2;
        this.f146426f = interfaceC88514d;
        this.f146427g = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Boolean> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f146427g, this.f146424d, this.f146425e, this.f146426f);
        interfaceC80856x.onSubscribe(aVar);
        aVar.m114038d();
    }
}
