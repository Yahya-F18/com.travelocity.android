package yr3;

import mr3.InterfaceC53109a;

/* compiled from: InstanceFactory.java */
/* renamed from: yr3.d */
/* loaded from: classes11.dex */
public final class C86008d<T> implements InterfaceC86007c<T>, InterfaceC53109a<T> {

    /* renamed from: b */
    public static final C86008d<Object> f354818b = new C86008d<>(null);

    /* renamed from: a */
    public final T f354819a;

    public C86008d(T t14) {
        this.f354819a = t14;
    }

    /* renamed from: a */
    public static <T> InterfaceC86007c<T> m270113a(T t14) {
        return new C86008d(C86010f.m270120c(t14, "instance cannot be null"));
    }

    /* renamed from: b */
    public static <T> InterfaceC86007c<T> m270114b(T t14) {
        return t14 == null ? m270115c() : new C86008d(t14);
    }

    /* renamed from: c */
    public static <T> C86008d<T> m270115c() {
        return (C86008d<T>) f354818b;
    }

    @Override // xt3.InterfaceC83974a
    public T get() {
        return this.f354819a;
    }
}
