package nv3;

/* compiled from: SingleThreadValue.java */
/* renamed from: nv3.a */
/* loaded from: classes11.dex */
public class C56314a<T> {

    /* renamed from: a */
    public final T f223250a;

    /* renamed from: b */
    public final Thread f223251b = Thread.currentThread();

    public C56314a(T t14) {
        this.f223250a = t14;
    }

    /* renamed from: a */
    public T m175471a() {
        if (m175472b()) {
            return this.f223250a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    /* renamed from: b */
    public boolean m175472b() {
        return this.f223251b == Thread.currentThread();
    }
}
