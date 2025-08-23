package ak3;

/* compiled from: LinkedNode.java */
/* renamed from: ak3.o */
/* loaded from: classes10.dex */
public final class C1270o<T> {

    /* renamed from: a */
    public final T f6441a;

    /* renamed from: b */
    public C1270o<T> f6442b;

    public C1270o(T t14, C1270o<T> c1270o) {
        this.f6441a = t14;
        this.f6442b = c1270o;
    }

    /* renamed from: a */
    public void m3967a(C1270o<T> c1270o) {
        if (this.f6442b != null) {
            throw new IllegalStateException();
        }
        this.f6442b = c1270o;
    }

    /* renamed from: b */
    public C1270o<T> m3968b() {
        return this.f6442b;
    }

    /* renamed from: c */
    public T m3969c() {
        return this.f6441a;
    }
}
