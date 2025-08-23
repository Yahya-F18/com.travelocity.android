package vt3;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.C76896e1;
import pt3.C60977a;
import pt3.C60986j;
import pt3.EnumC60989m;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: BehaviorSubject.java */
/* renamed from: vt3.a */
/* loaded from: classes11.dex */
public final class C78331a<T> extends AbstractC78335e<T> {

    /* renamed from: k */
    public static final a[] f320854k = new a[0];

    /* renamed from: l */
    public static final a[] f320855l = new a[0];

    /* renamed from: d */
    public final AtomicReference<Object> f320856d;

    /* renamed from: e */
    public final AtomicReference<a<T>[]> f320857e;

    /* renamed from: f */
    public final ReadWriteLock f320858f;

    /* renamed from: g */
    public final Lock f320859g;

    /* renamed from: h */
    public final Lock f320860h;

    /* renamed from: i */
    public final AtomicReference<Throwable> f320861i;

    /* renamed from: j */
    public long f320862j;

    /* compiled from: BehaviorSubject.java */
    /* renamed from: vt3.a$a */
    public static final class a<T> implements InterfaceC83962c, C60977a.a<Object> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f320863d;

        /* renamed from: e */
        public final C78331a<T> f320864e;

        /* renamed from: f */
        public boolean f320865f;

        /* renamed from: g */
        public boolean f320866g;

        /* renamed from: h */
        public C60977a<Object> f320867h;

        /* renamed from: i */
        public boolean f320868i;

        /* renamed from: j */
        public volatile boolean f320869j;

        /* renamed from: k */
        public long f320870k;

        public a(InterfaceC80856x<? super T> interfaceC80856x, C78331a<T> c78331a) {
            this.f320863d = interfaceC80856x;
            this.f320864e = c78331a;
        }

        /* renamed from: a */
        public void m246053a() {
            if (this.f320869j) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f320869j) {
                        return;
                    }
                    if (this.f320865f) {
                        return;
                    }
                    C78331a<T> c78331a = this.f320864e;
                    Lock lock = c78331a.f320859g;
                    lock.lock();
                    this.f320870k = c78331a.f320862j;
                    Object obj = c78331a.f320856d.get();
                    lock.unlock();
                    this.f320866g = obj != null;
                    this.f320865f = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    m246054b();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: b */
        public void m246054b() {
            C60977a<Object> c60977a;
            while (!this.f320869j) {
                synchronized (this) {
                    try {
                        c60977a = this.f320867h;
                        if (c60977a == null) {
                            this.f320866g = false;
                            return;
                        }
                        this.f320867h = null;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                c60977a.m190429c(this);
            }
        }

        /* renamed from: c */
        public void m246055c(Object obj, long j14) {
            if (this.f320869j) {
                return;
            }
            if (!this.f320868i) {
                synchronized (this) {
                    try {
                        if (this.f320869j) {
                            return;
                        }
                        if (this.f320870k == j14) {
                            return;
                        }
                        if (this.f320866g) {
                            C60977a<Object> c60977a = this.f320867h;
                            if (c60977a == null) {
                                c60977a = new C60977a<>(4);
                                this.f320867h = c60977a;
                            }
                            c60977a.m190428b(obj);
                            return;
                        }
                        this.f320865f = true;
                        this.f320868i = true;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
            test(obj);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f320869j) {
                return;
            }
            this.f320869j = true;
            this.f320864e.m246050f(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f320869j;
        }

        @Override // pt3.C60977a.a, zs3.InterfaceC88527q
        public boolean test(Object obj) {
            return this.f320869j || EnumC60989m.m190468a(obj, this.f320863d);
        }
    }

    public C78331a(T t14) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f320858f = reentrantReadWriteLock;
        this.f320859g = reentrantReadWriteLock.readLock();
        this.f320860h = reentrantReadWriteLock.writeLock();
        this.f320857e = new AtomicReference<>(f320854k);
        this.f320856d = new AtomicReference<>(t14);
        this.f320861i = new AtomicReference<>();
    }

    /* renamed from: c */
    public static <T> C78331a<T> m246046c() {
        return new C78331a<>(null);
    }

    /* renamed from: d */
    public static <T> C78331a<T> m246047d(T t14) {
        Objects.requireNonNull(t14, "defaultValue is null");
        return new C78331a<>(t14);
    }

    /* renamed from: b */
    public boolean m246048b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f320857e.get();
            if (aVarArr == f320855l) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!C76896e1.m240924a(this.f320857e, aVarArr, aVarArr2));
        return true;
    }

    /* renamed from: e */
    public T m246049e() {
        Object obj = this.f320856d.get();
        if (EnumC60989m.m190475r(obj) || EnumC60989m.m190476s(obj)) {
            return null;
        }
        return (T) EnumC60989m.m190474q(obj);
    }

    /* renamed from: f */
    public void m246050f(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f320857e.get();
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
                aVarArr2 = f320854k;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i14);
                System.arraycopy(aVarArr, i14 + 1, aVarArr3, i14, (length - i14) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!C76896e1.m240924a(this.f320857e, aVarArr, aVarArr2));
    }

    /* renamed from: g */
    public void m246051g(Object obj) {
        this.f320860h.lock();
        this.f320862j++;
        this.f320856d.lazySet(obj);
        this.f320860h.unlock();
    }

    /* renamed from: h */
    public a<T>[] m246052h(Object obj) {
        m246051g(obj);
        return this.f320857e.getAndSet(f320855l);
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (C76896e1.m240924a(this.f320861i, null, C60986j.f242643a)) {
            Object objM190470i = EnumC60989m.m190470i();
            for (a<T> aVar : m246052h(objM190470i)) {
                aVar.m246055c(objM190470i, this.f320862j);
            }
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        C60986j.m190455c(th4, "onError called with a null Throwable.");
        if (!C76896e1.m240924a(this.f320861i, null, th4)) {
            C74134a.m233755t(th4);
            return;
        }
        Object objM190472m = EnumC60989m.m190472m(th4);
        for (a<T> aVar : m246052h(objM190472m)) {
            aVar.m246055c(objM190472m, this.f320862j);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        C60986j.m190455c(t14, "onNext called with a null value.");
        if (this.f320861i.get() != null) {
            return;
        }
        Object objM190477t = EnumC60989m.m190477t(t14);
        m246051g(objM190477t);
        for (a<T> aVar : this.f320857e.get()) {
            aVar.m246055c(objM190477t, this.f320862j);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (this.f320861i.get() != null) {
            interfaceC83962c.dispose();
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a<T> aVar = new a<>(interfaceC80856x, this);
        interfaceC80856x.onSubscribe(aVar);
        if (m246048b(aVar)) {
            if (aVar.f320869j) {
                m246050f(aVar);
                return;
            } else {
                aVar.m246053a();
                return;
            }
        }
        Throwable th4 = this.f320861i.get();
        if (th4 == C60986j.f242643a) {
            interfaceC80856x.onComplete();
        } else {
            interfaceC80856x.onError(th4);
        }
    }
}
