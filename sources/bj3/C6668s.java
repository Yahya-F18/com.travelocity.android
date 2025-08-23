package bj3;

import java.io.Serializable;

/* compiled from: Version.java */
/* renamed from: bj3.s */
/* loaded from: classes9.dex */
public class C6668s implements Comparable<C6668s>, Serializable {

    /* renamed from: j */
    public static final C6668s f35013j = new C6668s(0, 0, 0, null, null, null);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final int f35014d;

    /* renamed from: e */
    public final int f35015e;

    /* renamed from: f */
    public final int f35016f;

    /* renamed from: g */
    public final String f35017g;

    /* renamed from: h */
    public final String f35018h;

    /* renamed from: i */
    public final String f35019i;

    public C6668s(int i14, int i15, int i16, String str, String str2, String str3) {
        this.f35014d = i14;
        this.f35015e = i15;
        this.f35016f = i16;
        this.f35019i = str;
        this.f35017g = str2 == null ? "" : str2;
        this.f35018h = str3 == null ? "" : str3;
    }

    /* renamed from: l */
    public static C6668s m28984l() {
        return f35013j;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C6668s c6668s) {
        if (c6668s == this) {
            return 0;
        }
        int iCompareTo = this.f35017g.compareTo(c6668s.f35017g);
        return (iCompareTo == 0 && (iCompareTo = this.f35018h.compareTo(c6668s.f35018h)) == 0 && (iCompareTo = this.f35014d - c6668s.f35014d) == 0 && (iCompareTo = this.f35015e - c6668s.f35015e) == 0) ? this.f35016f - c6668s.f35016f : iCompareTo;
    }

    /* renamed from: b */
    public String m28986b() {
        return this.f35018h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C6668s c6668s = (C6668s) obj;
        return c6668s.f35014d == this.f35014d && c6668s.f35015e == this.f35015e && c6668s.f35016f == this.f35016f && c6668s.f35018h.equals(this.f35018h) && c6668s.f35017g.equals(this.f35017g);
    }

    public int hashCode() {
        return this.f35018h.hashCode() ^ (((this.f35017g.hashCode() + this.f35014d) - this.f35015e) + this.f35016f);
    }

    /* renamed from: i */
    public boolean m28987i() {
        String str = this.f35019i;
        return str != null && str.length() > 0;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f35014d);
        sb4.append('.');
        sb4.append(this.f35015e);
        sb4.append('.');
        sb4.append(this.f35016f);
        if (m28987i()) {
            sb4.append('-');
            sb4.append(this.f35019i);
        }
        return sb4.toString();
    }
}
