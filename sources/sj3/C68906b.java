package sj3;

import java.io.Serializable;
import java.util.Objects;

/* compiled from: NamedType.java */
/* renamed from: sj3.b */
/* loaded from: classes10.dex */
public final class C68906b implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Class<?> f276045d;

    /* renamed from: e */
    public final int f276046e;

    /* renamed from: f */
    public String f276047f;

    public C68906b(Class<?> cls) {
        this(cls, null);
    }

    /* renamed from: a */
    public String m215283a() {
        return this.f276047f;
    }

    /* renamed from: b */
    public Class<?> m215284b() {
        return this.f276045d;
    }

    /* renamed from: c */
    public boolean m215285c() {
        return this.f276047f != null;
    }

    /* renamed from: d */
    public void m215286d(String str) {
        if (str == null || str.isEmpty()) {
            str = null;
        }
        this.f276047f = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C68906b.class) {
            return false;
        }
        C68906b c68906b = (C68906b) obj;
        return this.f276045d == c68906b.f276045d && Objects.equals(this.f276047f, c68906b.f276047f);
    }

    public int hashCode() {
        return this.f276046e;
    }

    public String toString() {
        String str;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[NamedType, class ");
        sb4.append(this.f276045d.getName());
        sb4.append(", name: ");
        if (this.f276047f == null) {
            str = "null";
        } else {
            str = "'" + this.f276047f + "'";
        }
        sb4.append(str);
        sb4.append("]");
        return sb4.toString();
    }

    public C68906b(Class<?> cls, String str) {
        this.f276045d = cls;
        this.f276046e = cls.getName().hashCode() + (str == null ? 0 : str.hashCode());
        m215286d(str);
    }
}
