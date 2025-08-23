package vt3;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60986j;
import pt3.EnumC60989m;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ReplaySubject.java */
/* renamed from: vt3.c */
/* loaded from: classes11.dex */
public final class C78333c<T> extends AbstractC78335e<T> {

    /* renamed from: g */
    public static final b[] f320877g = new b[0];

    /* renamed from: h */
    public static final b[] f320878h = new b[0];

    /* renamed from: i */
    public static final Object[] f320879i = new Object[0];

    /* renamed from: d */
    public final a<T> f320880d;

    /* renamed from: e */
    public final AtomicReference<b<T>[]> f320881e = new AtomicReference<>(f320877g);

    /* renamed from: f */
    public boolean f320882f;

    /* compiled from: ReplaySubject.java */
    /* renamed from: vt3.c$a */
    public interface a<T> {
        /* renamed from: a */
        void mo246067a(Object obj);

        void add(T t14);

        /* renamed from: b */
        void mo246068b(b<T> bVar);

        boolean compareAndSet(Object obj, Object obj2);
    }

    /* compiled from: ReplaySubject.java */
    /* renamed from: vt3.c$b */
    public static final class b<T> extends AtomicInteger implements InterfaceC83962c {
        private static final long serialVersionUID = 466549804534799122L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f320883d;

        /* renamed from: e */
        public final C78333c<T> f320884e;

        /* renamed from: f */
        public Object f320885f;

        /* renamed from: g */
        public volatile boolean f320886g;

        public b(InterfaceC80856x<? super T> interfaceC80856x, C78333c<T> c78333c) {
            this.f320883d = interfaceC80856x;
            this.f320884e = c78333c;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f320886g) {
                return;
            }
            this.f320886g = true;
            this.f320884e.m246065d(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f320886g;
        }
    }

    public C78333c(a<T> aVar) {
        this.f320880d = aVar;
    }

    /* renamed from: c */
    public static <T> C78333c<T> m246063c() {
        return new C78333c<>(new c(16));
    }

    /* renamed from: b */
    public boolean m246064b(b<T> bVar) {
        b<T>[] bVarArr;
        b[] bVarArr2;
        do {
            bVarArr = this.f320881e.get();
            if (bVarArr == f320878h) {
                return false;
            }
            int length = bVarArr.length;
            bVarArr2 = new b[length + 1];
            System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
            bVarArr2[length] = bVar;
        } while (!C76896e1.m240924a(this.f320881e, bVarArr, bVarArr2));
        return true;
    }

    /* renamed from: d */
    public void m246065d(b<T> bVar) {
        b<T>[] bVarArr;
        b[] bVarArr2;
        do {
            bVarArr = this.f320881e.get();
            if (bVarArr == f320878h || bVarArr == f320877g) {
                return;
            }
            int length = bVarArr.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    i14 = -1;
                    break;
                } else if (bVarArr[i14] == bVar) {
                    break;
                } else {
                    i14++;
                }
            }
            if (i14 < 0) {
                return;
            }
            if (length == 1) {
                bVarArr2 = f320877g;
            } else {
                b[] bVarArr3 = new b[length - 1];
                System.arraycopy(bVarArr, 0, bVarArr3, 0, i14);
                System.arraycopy(bVarArr, i14 + 1, bVarArr3, i14, (length - i14) - 1);
                bVarArr2 = bVarArr3;
            }
        } while (!C76896e1.m240924a(this.f320881e, bVarArr, bVarArr2));
    }

    /* renamed from: e */
    public b<T>[] m246066e(Object obj) {
        this.f320880d.compareAndSet(null, obj);
        return this.f320881e.getAndSet(f320878h);
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f320882f) {
            return;
        }
        this.f320882f = true;
        Object objM190470i = EnumC60989m.m190470i();
        a<T> aVar = this.f320880d;
        aVar.mo246067a(objM190470i);
        for (b<T> bVar : m246066e(objM190470i)) {
            aVar.mo246068b(bVar);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        C60986j.m190455c(th4, "onError called with a null Throwable.");
        if (this.f320882f) {
            C74134a.m233755t(th4);
            return;
        }
        this.f320882f = true;
        Object objM190472m = EnumC60989m.m190472m(th4);
        a<T> aVar = this.f320880d;
        aVar.mo246067a(objM190472m);
        for (b<T> bVar : m246066e(objM190472m)) {
            aVar.mo246068b(bVar);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        C60986j.m190455c(t14, "onNext called with a null value.");
        if (this.f320882f) {
            return;
        }
        a<T> aVar = this.f320880d;
        aVar.add(t14);
        for (b<T> bVar : this.f320881e.get()) {
            aVar.mo246068b(bVar);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (this.f320882f) {
            interfaceC83962c.dispose();
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        b<T> bVar = new b<>(interfaceC80856x, this);
        interfaceC80856x.onSubscribe(bVar);
        if (m246064b(bVar) && bVar.f320886g) {
            m246065d(bVar);
        } else {
            this.f320880d.mo246068b(bVar);
        }
    }

    /* compiled from: ReplaySubject.java */
    /* renamed from: vt3.c$c */
    public static final class c<T> extends AtomicReference<Object> implements a<T> {
        private static final long serialVersionUID = -733876083048047795L;

        /* renamed from: d */
        public final List<Object> f320887d;

        /* renamed from: e */
        public volatile boolean f320888e;

        /* renamed from: f */
        public volatile int f320889f;

        public c(int i14) {
            this.f320887d = new ArrayList(i14);
        }

        @Override // vt3.C78333c.a
        /* renamed from: a */
        public void mo246067a(Object obj) {
            this.f320887d.add(obj);
            m246069c();
            this.f320889f++;
            this.f320888e = true;
        }

        @Override // vt3.C78333c.a
        public void add(T t14) {
            this.f320887d.add(t14);
            this.f320889f++;
        }

        @Override // vt3.C78333c.a
        /* renamed from: b */
        public void mo246068b(b<T> bVar) {
            int iIntValue;
            int i14;
            if (bVar.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.f320887d;
            InterfaceC80856x<? super T> interfaceC80856x = bVar.f320883d;
            Integer num = (Integer) bVar.f320885f;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                bVar.f320885f = 0;
            }
            int iAddAndGet = 1;
            while (!bVar.f320886g) {
                int i15 = this.f320889f;
                while (i15 != iIntValue) {
                    if (bVar.f320886g) {
                        bVar.f320885f = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.f320888e && (i14 = iIntValue + 1) == i15 && i14 == (i15 = this.f320889f)) {
                        if (EnumC60989m.m190475r(obj)) {
                            interfaceC80856x.onComplete();
                        } else {
                            interfaceC80856x.onError(EnumC60989m.m190473p(obj));
                        }
                        bVar.f320885f = null;
                        bVar.f320886g = true;
                        return;
                    }
                    interfaceC80856x.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.f320889f) {
                    bVar.f320885f = Integer.valueOf(iIntValue);
                    iAddAndGet = bVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            bVar.f320885f = null;
        }

        /* renamed from: c */
        public void m246069c() {
        }
    }
}
