package bp3;

import java.util.NoSuchElementException;

/* compiled from: Optional.java */
/* renamed from: bp3.g */
/* loaded from: classes10.dex */
public final class C6844g<T> {

    /* renamed from: a */
    public final T f35753a;

    public C6844g() {
        this.f35753a = null;
    }

    /* renamed from: a */
    public static <T> C6844g<T> m29482a() {
        return new C6844g<>();
    }

    /* renamed from: b */
    public static <T> C6844g<T> m29483b(T t14) {
        return t14 == null ? m29482a() : m29484e(t14);
    }

    /* renamed from: e */
    public static <T> C6844g<T> m29484e(T t14) {
        return new C6844g<>(t14);
    }

    /* renamed from: c */
    public T m29485c() {
        T t14 = this.f35753a;
        if (t14 != null) {
            return t14;
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: d */
    public boolean m29486d() {
        return this.f35753a != null;
    }

    public C6844g(T t14) {
        if (t14 != null) {
            this.f35753a = t14;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
