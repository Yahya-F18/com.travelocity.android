package vt3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60986j;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: PublishSubject.java */
/* renamed from: vt3.b */
/* loaded from: classes11.dex */
public final class C78332b<T> extends AbstractC78335e<T> {

    /* renamed from: f */
    public static final a[] f320871f = new a[0];

    /* renamed from: g */
    public static final a[] f320872g = new a[0];

    /* renamed from: d */
    public final AtomicReference<a<T>[]> f320873d = new AtomicReference<>(f320872g);

    /* renamed from: e */
    public Throwable f320874e;

    /* compiled from: PublishSubject.java */
    /* renamed from: vt3.b$a */
    public static final class a<T> extends AtomicBoolean implements InterfaceC83962c {
        private static final long serialVersionUID = 3562861878281475070L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f320875d;

        /* renamed from: e */
        public final C78332b<T> f320876e;

        public a(InterfaceC80856x<? super T> interfaceC80856x, C78332b<T> c78332b) {
            this.f320875d = interfaceC80856x;
            this.f320876e = c78332b;
        }

        /* renamed from: a */
        public void m246060a() {
            if (get()) {
                return;
            }
            this.f320875d.onComplete();
        }

        /* renamed from: b */
        public void m246061b(Throwable th4) {
            if (get()) {
                C74134a.m233755t(th4);
            } else {
                this.f320875d.onError(th4);
            }
        }

        /* renamed from: c */
        public void m246062c(T t14) {
            if (get()) {
                return;
            }
            this.f320875d.onNext(t14);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f320876e.m246059e(this);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get();
        }
    }

    /* renamed from: c */
    public static <T> C78332b<T> m246056c() {
        return new C78332b<>();
    }

    /* renamed from: b */
    public boolean m246057b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f320873d.get();
            if (aVarArr == f320871f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!C76896e1.m240924a(this.f320873d, aVarArr, aVarArr2));
        return true;
    }

    /* renamed from: d */
    public boolean m246058d() {
        return this.f320873d.get().length != 0;
    }

    /* renamed from: e */
    public void m246059e(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f320873d.get();
            if (aVarArr == f320871f || aVarArr == f320872g) {
                return;
            }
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
                aVarArr2 = f320872g;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i14);
                System.arraycopy(aVarArr, i14 + 1, aVarArr3, i14, (length - i14) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!C76896e1.m240924a(this.f320873d, aVarArr, aVarArr2));
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        a<T>[] aVarArr = this.f320873d.get();
        a<T>[] aVarArr2 = f320871f;
        if (aVarArr == aVarArr2) {
            return;
        }
        a<T>[] andSet = this.f320873d.getAndSet(aVarArr2);
        for (a<T> aVar : andSet) {
            aVar.m246060a();
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        C60986j.m190455c(th4, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.f320873d.get();
        a<T>[] aVarArr2 = f320871f;
        if (aVarArr == aVarArr2) {
            C74134a.m233755t(th4);
            return;
        }
        this.f320874e = th4;
        a<T>[] andSet = this.f320873d.getAndSet(aVarArr2);
        for (a<T> aVar : andSet) {
            aVar.m246061b(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        C60986j.m190455c(t14, "onNext called with a null value.");
        for (a<T> aVar : this.f320873d.get()) {
            aVar.m246062c(t14);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (this.f320873d.get() == f320871f) {
            interfaceC83962c.dispose();
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a<T> aVar = new a<>(interfaceC80856x, this);
        interfaceC80856x.onSubscribe(aVar);
        if (m246057b(aVar)) {
            if (aVar.isDisposed()) {
                m246059e(aVar);
            }
        } else {
            Throwable th4 = this.f320874e;
            if (th4 != null) {
                interfaceC80856x.onError(th4);
            } else {
                interfaceC80856x.onComplete();
            }
        }
    }
}
