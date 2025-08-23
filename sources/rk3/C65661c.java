package rk3;

/* compiled from: InstanceFactory.java */
/* renamed from: rk3.c */
/* loaded from: classes10.dex */
public final class C65661c<T> implements InterfaceC65660b<T> {

    /* renamed from: b */
    public static final C65661c<Object> f262982b = new C65661c<>(null);

    /* renamed from: a */
    public final T f262983a;

    public C65661c(T t14) {
        this.f262983a = t14;
    }

    /* renamed from: a */
    public static <T> InterfaceC65660b<T> m205326a(T t14) {
        return new C65661c(C65662d.m205329c(t14, "instance cannot be null"));
    }

    @Override // xt3.InterfaceC83974a
    public T get() {
        return this.f262983a;
    }
}
