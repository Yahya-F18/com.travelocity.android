package ak3;

import ij3.AbstractC34821j;

/* compiled from: TypeKey.java */
/* renamed from: ak3.a0 */
/* loaded from: classes10.dex */
public class C1255a0 {

    /* renamed from: a */
    public int f6389a;

    /* renamed from: b */
    public Class<?> f6390b;

    /* renamed from: c */
    public AbstractC34821j f6391c;

    /* renamed from: d */
    public boolean f6392d;

    public C1255a0() {
    }

    /* renamed from: d */
    public static final int m3821d(AbstractC34821j abstractC34821j) {
        return abstractC34821j.hashCode() - 2;
    }

    /* renamed from: e */
    public static final int m3822e(Class<?> cls) {
        return cls.getName().hashCode() + 1;
    }

    /* renamed from: f */
    public static final int m3823f(AbstractC34821j abstractC34821j) {
        return abstractC34821j.hashCode() - 1;
    }

    /* renamed from: g */
    public static final int m3824g(Class<?> cls) {
        return cls.getName().hashCode();
    }

    /* renamed from: a */
    public Class<?> m3825a() {
        return this.f6390b;
    }

    /* renamed from: b */
    public AbstractC34821j m3826b() {
        return this.f6391c;
    }

    /* renamed from: c */
    public boolean m3827c() {
        return this.f6392d;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        C1255a0 c1255a0 = (C1255a0) obj;
        if (c1255a0.f6392d != this.f6392d) {
            return false;
        }
        Class<?> cls = this.f6390b;
        return cls != null ? c1255a0.f6390b == cls : this.f6391c.equals(c1255a0.f6391c);
    }

    public final int hashCode() {
        return this.f6389a;
    }

    public final String toString() {
        if (this.f6390b != null) {
            return "{class: " + this.f6390b.getName() + ", typed? " + this.f6392d + "}";
        }
        return "{type: " + this.f6391c + ", typed? " + this.f6392d + "}";
    }

    public C1255a0(Class<?> cls, boolean z14) {
        this.f6390b = cls;
        this.f6391c = null;
        this.f6392d = z14;
        this.f6389a = z14 ? m3822e(cls) : m3824g(cls);
    }

    public C1255a0(AbstractC34821j abstractC34821j, boolean z14) {
        this.f6391c = abstractC34821j;
        this.f6390b = null;
        this.f6392d = z14;
        this.f6389a = z14 ? m3821d(abstractC34821j) : m3823f(abstractC34821j);
    }
}
