package jt3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableCache.java */
/* renamed from: jt3.p */
/* loaded from: classes11.dex */
public final class C38080p<T> extends AbstractC37990a<T, T> implements InterfaceC80856x<T> {

    /* renamed from: n */
    public static final a[] f146971n = new a[0];

    /* renamed from: o */
    public static final a[] f146972o = new a[0];

    /* renamed from: e */
    public final AtomicBoolean f146973e;

    /* renamed from: f */
    public final int f146974f;

    /* renamed from: g */
    public final AtomicReference<a<T>[]> f146975g;

    /* renamed from: h */
    public volatile long f146976h;

    /* renamed from: i */
    public final b<T> f146977i;

    /* renamed from: j */
    public b<T> f146978j;

    /* renamed from: k */
    public int f146979k;

    /* renamed from: l */
    public Throwable f146980l;

    /* renamed from: m */
    public volatile boolean f146981m;

    /* compiled from: ObservableCache.java */
    /* renamed from: jt3.p$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = 6770240836423125754L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146982d;

        /* renamed from: e */
        public final C38080p<T> f146983e;

        /* renamed from: f */
        public b<T> f146984f;

        /* renamed from: g */
        public int f146985g;

        /* renamed from: h */
        public long f146986h;

        /* renamed from: i */
        public volatile boolean f146987i;

        public a(InterfaceC80856x<? super T> interfaceC80856x, C38080p<T> c38080p) {
            this.f146982d = interfaceC80856x;
            this.f146983e = c38080p;
            this.f146984f = c38080p.f146977i;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146987i) {
                return;
            }
            this.f146987i = true;
            this.f146983e.m114128b(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146987i;
        }
    }

    /* compiled from: ObservableCache.java */
    /* renamed from: jt3.p$b */
    public static final class b<T> {

        /* renamed from: a */
        public final T[] f146988a;

        /* renamed from: b */
        public volatile b<T> f146989b;

        public b(int i14) {
            this.f146988a = (T[]) new Object[i14];
        }
    }

    public C38080p(AbstractC80849q<T> abstractC80849q, int i14) {
        super(abstractC80849q);
        this.f146974f = i14;
        this.f146973e = new AtomicBoolean();
        b<T> bVar = new b<>(i14);
        this.f146977i = bVar;
        this.f146978j = bVar;
        this.f146975g = new AtomicReference<>(f146971n);
    }

    /* renamed from: a */
    public void m114127a(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f146975g.get();
            if (aVarArr == f146972o) {
                return;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!C76896e1.m240924a(this.f146975g, aVarArr, aVarArr2));
    }

    /* renamed from: b */
    public void m114128b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f146975g.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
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
                aVarArr2 = f146971n;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i14);
                System.arraycopy(aVarArr, i14 + 1, aVarArr3, i14, (length - i14) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!C76896e1.m240924a(this.f146975g, aVarArr, aVarArr2));
    }

    /* renamed from: c */
    public void m114129c(a<T> aVar) {
        if (aVar.getAndIncrement() != 0) {
            return;
        }
        long j14 = aVar.f146986h;
        int i14 = aVar.f146985g;
        b<T> bVar = aVar.f146984f;
        InterfaceC80856x<? super T> interfaceC80856x = aVar.f146982d;
        int i15 = this.f146974f;
        int iAddAndGet = 1;
        while (!aVar.f146987i) {
            boolean z14 = this.f146981m;
            boolean z15 = this.f146976h == j14;
            if (z14 && z15) {
                aVar.f146984f = null;
                Throwable th4 = this.f146980l;
                if (th4 != null) {
                    interfaceC80856x.onError(th4);
                    return;
                } else {
                    interfaceC80856x.onComplete();
                    return;
                }
            }
            if (z15) {
                aVar.f146986h = j14;
                aVar.f146985g = i14;
                aVar.f146984f = bVar;
                iAddAndGet = aVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i14 == i15) {
                    bVar = bVar.f146989b;
                    i14 = 0;
                }
                interfaceC80856x.onNext(bVar.f146988a[i14]);
                i14++;
                j14++;
            }
        }
        aVar.f146984f = null;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        this.f146981m = true;
        for (a<T> aVar : this.f146975g.getAndSet(f146972o)) {
            m114129c(aVar);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        this.f146980l = th4;
        this.f146981m = true;
        for (a<T> aVar : this.f146975g.getAndSet(f146972o)) {
            m114129c(aVar);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        int i14 = this.f146979k;
        if (i14 == this.f146974f) {
            b<T> bVar = new b<>(i14);
            bVar.f146988a[0] = t14;
            this.f146979k = 1;
            this.f146978j.f146989b = bVar;
            this.f146978j = bVar;
        } else {
            this.f146978j.f146988a[i14] = t14;
            this.f146979k = i14 + 1;
        }
        this.f146976h++;
        for (a<T> aVar : this.f146975g.get()) {
            m114129c(aVar);
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a<T> aVar = new a<>(interfaceC80856x, this);
        interfaceC80856x.onSubscribe(aVar);
        m114127a(aVar);
        if (this.f146973e.get() || !this.f146973e.compareAndSet(false, true)) {
            m114129c(aVar);
        } else {
            this.f146232d.subscribe(this);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
    }
}
