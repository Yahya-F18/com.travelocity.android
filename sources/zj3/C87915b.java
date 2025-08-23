package zj3;

import java.io.Serializable;

/* compiled from: ClassKey.java */
/* renamed from: zj3.b */
/* loaded from: classes10.dex */
public final class C87915b implements Comparable<C87915b>, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public String f363868d;

    /* renamed from: e */
    public Class<?> f363869e;

    /* renamed from: f */
    public int f363870f;

    public C87915b() {
        this.f363869e = null;
        this.f363868d = null;
        this.f363870f = 0;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C87915b c87915b) {
        return this.f363868d.compareTo(c87915b.f363868d);
    }

    /* renamed from: b */
    public void m276513b(Class<?> cls) {
        this.f363869e = cls;
        String name = cls.getName();
        this.f363868d = name;
        this.f363870f = name.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == C87915b.class && ((C87915b) obj).f363869e == this.f363869e;
    }

    public int hashCode() {
        return this.f363870f;
    }

    public String toString() {
        return this.f363868d;
    }

    public C87915b(Class<?> cls) {
        this.f363869e = cls;
        String name = cls.getName();
        this.f363868d = name;
        this.f363870f = name.hashCode();
    }
}
