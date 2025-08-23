package bj3;

import ej3.C24963d;
import java.io.Serializable;

/* compiled from: JsonLocation.java */
/* renamed from: bj3.g */
/* loaded from: classes9.dex */
public class C6656g implements Serializable {

    /* renamed from: j */
    public static final C6656g f34941j = new C6656g(C24963d.m74147r(), -1, -1, -1, -1);
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final long f34942d;

    /* renamed from: e */
    public final long f34943e;

    /* renamed from: f */
    public final int f34944f;

    /* renamed from: g */
    public final int f34945g;

    /* renamed from: h */
    public final C24963d f34946h;

    /* renamed from: i */
    public transient String f34947i;

    public C6656g(C24963d c24963d, long j14, int i14, int i15) {
        this(c24963d, -1L, j14, i14, i15);
    }

    /* renamed from: a */
    public StringBuilder m28911a(StringBuilder sb4) {
        if (this.f34946h.m74159n()) {
            sb4.append("line: ");
            int i14 = this.f34944f;
            if (i14 >= 0) {
                sb4.append(i14);
            } else {
                sb4.append("UNKNOWN");
            }
            sb4.append(", column: ");
            int i15 = this.f34945g;
            if (i15 >= 0) {
                sb4.append(i15);
                return sb4;
            }
            sb4.append("UNKNOWN");
            return sb4;
        }
        if (this.f34944f > 0) {
            sb4.append("line: ");
            sb4.append(this.f34944f);
            if (this.f34945g > 0) {
                sb4.append(", column: ");
                sb4.append(this.f34945g);
            }
            return sb4;
        }
        sb4.append("byte offset: #");
        long j14 = this.f34942d;
        if (j14 >= 0) {
            sb4.append(j14);
            return sb4;
        }
        sb4.append("UNKNOWN");
        return sb4;
    }

    /* renamed from: b */
    public String m28912b() {
        if (this.f34947i == null) {
            this.f34947i = this.f34946h.m74155h();
        }
        return this.f34947i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C6656g)) {
            return false;
        }
        C6656g c6656g = (C6656g) obj;
        C24963d c24963d = this.f34946h;
        if (c24963d == null) {
            if (c6656g.f34946h != null) {
                return false;
            }
        } else if (!c24963d.equals(c6656g.f34946h)) {
            return false;
        }
        return this.f34944f == c6656g.f34944f && this.f34945g == c6656g.f34945g && this.f34943e == c6656g.f34943e && this.f34942d == c6656g.f34942d;
    }

    public int hashCode() {
        return ((((this.f34946h == null ? 1 : 2) ^ this.f34944f) + this.f34945g) ^ ((int) this.f34943e)) + ((int) this.f34942d);
    }

    public String toString() {
        String strM28912b = m28912b();
        StringBuilder sb4 = new StringBuilder(strM28912b.length() + 40);
        sb4.append("[Source: ");
        sb4.append(strM28912b);
        sb4.append("; ");
        StringBuilder sbM28911a = m28911a(sb4);
        sbM28911a.append(']');
        return sbM28911a.toString();
    }

    public C6656g(C24963d c24963d, long j14, long j15, int i14, int i15) {
        this.f34946h = c24963d == null ? C24963d.m74147r() : c24963d;
        this.f34942d = j14;
        this.f34943e = j15;
        this.f34944f = i14;
        this.f34945g = i15;
    }
}
