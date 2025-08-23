package rk3;

import xt3.InterfaceC83974a;

/* compiled from: DoubleCheck.java */
/* renamed from: rk3.a */
/* loaded from: classes10.dex */
public final class C65659a<T> implements InterfaceC83974a<T> {

    /* renamed from: c */
    public static final Object f262979c = new Object();

    /* renamed from: a */
    public volatile InterfaceC83974a<T> f262980a;

    /* renamed from: b */
    public volatile Object f262981b = f262979c;

    public C65659a(InterfaceC83974a<T> interfaceC83974a) {
        this.f262980a = interfaceC83974a;
    }

    /* renamed from: a */
    public static <P extends InterfaceC83974a<T>, T> InterfaceC83974a<T> m205324a(P p14) {
        C65662d.m205328b(p14);
        return p14 instanceof C65659a ? p14 : new C65659a(p14);
    }

    /* renamed from: b */
    public static Object m205325b(Object obj, Object obj2) {
        if (obj == f262979c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // xt3.InterfaceC83974a
    public T get() {
        T t14;
        T t15 = (T) this.f262981b;
        Object obj = f262979c;
        if (t15 != obj) {
            return t15;
        }
        synchronized (this) {
            try {
                t14 = (T) this.f262981b;
                if (t14 == obj) {
                    t14 = this.f262980a.get();
                    this.f262981b = m205325b(this.f262981b, t14);
                    this.f262980a = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t14;
    }
}
