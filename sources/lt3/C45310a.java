package lt3;

import java.util.concurrent.atomic.AtomicReference;
import st3.InterfaceC69715f;

/* compiled from: MpscLinkedQueue.java */
/* renamed from: lt3.a */
/* loaded from: classes11.dex */
public final class C45310a<T> implements InterfaceC69715f<T> {

    /* renamed from: d */
    public final AtomicReference<a<T>> f182049d = new AtomicReference<>();

    /* renamed from: e */
    public final AtomicReference<a<T>> f182050e = new AtomicReference<>();

    /* compiled from: MpscLinkedQueue.java */
    /* renamed from: lt3.a$a */
    public static final class a<E> extends AtomicReference<a<E>> {
        private static final long serialVersionUID = 2404266111789071508L;

        /* renamed from: d */
        public E f182051d;

        public a() {
        }

        /* renamed from: a */
        public E m143083a() {
            E eM143084b = m143084b();
            m143087e(null);
            return eM143084b;
        }

        /* renamed from: b */
        public E m143084b() {
            return this.f182051d;
        }

        /* renamed from: c */
        public a<E> m143085c() {
            return get();
        }

        /* renamed from: d */
        public void m143086d(a<E> aVar) {
            lazySet(aVar);
        }

        /* renamed from: e */
        public void m143087e(E e14) {
            this.f182051d = e14;
        }

        public a(E e14) {
            m143087e(e14);
        }
    }

    public C45310a() {
        a<T> aVar = new a<>();
        m143081e(aVar);
        m143082f(aVar);
    }

    /* renamed from: a */
    public a<T> m143078a() {
        return this.f182050e.get();
    }

    /* renamed from: c */
    public a<T> m143079c() {
        return this.f182050e.get();
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    /* renamed from: d */
    public a<T> m143080d() {
        return this.f182049d.get();
    }

    /* renamed from: e */
    public void m143081e(a<T> aVar) {
        this.f182050e.lazySet(aVar);
    }

    /* renamed from: f */
    public a<T> m143082f(a<T> aVar) {
        return this.f182049d.getAndSet(aVar);
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return m143079c() == m143080d();
    }

    @Override // st3.InterfaceC69716g
    public boolean offer(T t14) {
        if (t14 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(t14);
        m143082f(aVar).m143086d(aVar);
        return true;
    }

    @Override // st3.InterfaceC69715f, st3.InterfaceC69716g
    public T poll() {
        a<T> aVarM143085c;
        a<T> aVarM143078a = m143078a();
        a<T> aVarM143085c2 = aVarM143078a.m143085c();
        if (aVarM143085c2 != null) {
            T tM143083a = aVarM143085c2.m143083a();
            m143081e(aVarM143085c2);
            return tM143083a;
        }
        if (aVarM143078a == m143080d()) {
            return null;
        }
        do {
            aVarM143085c = aVarM143078a.m143085c();
        } while (aVarM143085c == null);
        T tM143083a2 = aVarM143085c.m143083a();
        m143081e(aVarM143085c);
        return tM143083a2;
    }
}
