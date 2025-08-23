package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60986j;
import rt3.AbstractC65979a;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: ObservablePublish.java */
/* renamed from: jt3.k2 */
/* loaded from: classes11.dex */
public final class C38053k2<T> extends AbstractC65979a<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146648d;

    /* renamed from: e */
    public final AtomicReference<b<T>> f146649e = new AtomicReference<>();

    /* compiled from: ObservablePublish.java */
    /* renamed from: jt3.k2$a */
    public static final class a<T> extends AtomicReference<b<T>> implements InterfaceC83962c {
        private static final long serialVersionUID = 7463222674719692880L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146650d;

        public a(InterfaceC80856x<? super T> interfaceC80856x, b<T> bVar) {
            this.f146650d = interfaceC80856x;
            lazySet(bVar);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m114062b(this);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == null;
        }
    }

    /* compiled from: ObservablePublish.java */
    /* renamed from: jt3.k2$b */
    public static final class b<T> extends AtomicReference<a<T>[]> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: h */
        public static final a[] f146651h = new a[0];

        /* renamed from: i */
        public static final a[] f146652i = new a[0];
        private static final long serialVersionUID = -3251430252873581268L;

        /* renamed from: e */
        public final AtomicReference<b<T>> f146654e;

        /* renamed from: g */
        public Throwable f146656g;

        /* renamed from: d */
        public final AtomicBoolean f146653d = new AtomicBoolean();

        /* renamed from: f */
        public final AtomicReference<InterfaceC83962c> f146655f = new AtomicReference<>();

        public b(AtomicReference<b<T>> atomicReference) {
            this.f146654e = atomicReference;
            lazySet(f146651h);
        }

        /* renamed from: a */
        public boolean m114061a(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
                if (aVarArr == f146652i) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!compareAndSet(aVarArr, aVarArr2));
            return true;
        }

        /* renamed from: b */
        public void m114062b(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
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
                aVarArr2 = f146651h;
                if (length != 1) {
                    aVarArr2 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, i14);
                    System.arraycopy(aVarArr, i14 + 1, aVarArr2, i14, (length - i14) - 1);
                }
            } while (!compareAndSet(aVarArr, aVarArr2));
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            getAndSet(f146652i);
            C76896e1.m240924a(this.f146654e, this, null);
            EnumC5403c.m25104a(this.f146655f);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == f146652i;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146655f.lazySet(EnumC5403c.DISPOSED);
            for (a<T> aVar : getAndSet(f146652i)) {
                aVar.f146650d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            InterfaceC83962c interfaceC83962c = this.f146655f.get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c == enumC5403c) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146656g = th4;
            this.f146655f.lazySet(enumC5403c);
            for (a<T> aVar : getAndSet(f146652i)) {
                aVar.f146650d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            for (a<T> aVar : get()) {
                aVar.f146650d.onNext(t14);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146655f, interfaceC83962c);
        }
    }

    public C38053k2(InterfaceC80854v<T> interfaceC80854v) {
        this.f146648d = interfaceC80854v;
    }

    @Override // rt3.AbstractC65979a
    /* renamed from: a */
    public void mo114059a(InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g) {
        b<T> bVar;
        while (true) {
            bVar = this.f146649e.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.f146649e);
            if (C76896e1.m240924a(this.f146649e, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z14 = false;
        if (!bVar.f146653d.get() && bVar.f146653d.compareAndSet(false, true)) {
            z14 = true;
        }
        try {
            interfaceC88517g.accept(bVar);
            if (z14) {
                this.f146648d.subscribe(bVar);
            }
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            throw C60986j.m190459g(th4);
        }
    }

    @Override // rt3.AbstractC65979a
    /* renamed from: c */
    public void mo114060c() {
        b<T> bVar = this.f146649e.get();
        if (bVar == null || !bVar.isDisposed()) {
            return;
        }
        C76896e1.m240924a(this.f146649e, bVar, null);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        b<T> bVar;
        while (true) {
            bVar = this.f146649e.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(this.f146649e);
            if (C76896e1.m240924a(this.f146649e, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        a<T> aVar = new a<>(interfaceC80856x, bVar);
        interfaceC80856x.onSubscribe(aVar);
        if (bVar.m114061a(aVar)) {
            if (aVar.isDisposed()) {
                bVar.m114062b(aVar);
            }
        } else {
            Throwable th4 = bVar.f146656g;
            if (th4 != null) {
                interfaceC80856x.onError(th4);
            } else {
                interfaceC80856x.onComplete();
            }
        }
    }
}
