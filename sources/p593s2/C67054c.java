package p593s2;

import com.expedia.flights.shared.FlightsConstants;

/* compiled from: CLElement.java */
/* renamed from: s2.c */
/* loaded from: classes.dex */
public class C67054c {

    /* renamed from: d */
    public final char[] f268438d;

    /* renamed from: e */
    public long f268439e = -1;

    /* renamed from: f */
    public long f268440f = Long.MAX_VALUE;

    /* renamed from: g */
    public C67053b f268441g;

    /* renamed from: h */
    public int f268442h;

    public C67054c(char[] cArr) {
        this.f268438d = cArr;
    }

    /* renamed from: b */
    public String m210230b() {
        String str = new String(this.f268438d);
        long j14 = this.f268440f;
        if (j14 != Long.MAX_VALUE) {
            long j15 = this.f268439e;
            if (j14 >= j15) {
                return str.substring((int) j15, ((int) j14) + 1);
            }
        }
        long j16 = this.f268439e;
        return str.substring((int) j16, ((int) j16) + 1);
    }

    /* renamed from: i */
    public C67054c m210231i() {
        return this.f268441g;
    }

    /* renamed from: j */
    public String m210232j() {
        if (!C67058g.f268448d) {
            return "";
        }
        return m210235m() + " -> ";
    }

    /* renamed from: k */
    public float mo210233k() {
        if (this instanceof C67056e) {
            return ((C67056e) this).mo210233k();
        }
        return Float.NaN;
    }

    /* renamed from: l */
    public int m210234l() {
        return this.f268442h;
    }

    /* renamed from: m */
    public String m210235m() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    /* renamed from: n */
    public boolean m210236n() {
        return this.f268440f != Long.MAX_VALUE;
    }

    /* renamed from: o */
    public void m210237o(C67053b c67053b) {
        this.f268441g = c67053b;
    }

    /* renamed from: p */
    public void m210238p(long j14) {
        if (this.f268440f != Long.MAX_VALUE) {
            return;
        }
        this.f268440f = j14;
        if (C67058g.f268448d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        C67053b c67053b = this.f268441g;
        if (c67053b != null) {
            c67053b.m210226u(this);
        }
    }

    /* renamed from: q */
    public void m210239q(int i14) {
        this.f268442h = i14;
    }

    /* renamed from: s */
    public void m210240s(long j14) {
        this.f268439e = j14;
    }

    /* renamed from: t */
    public String mo210212t() {
        return "";
    }

    public String toString() {
        long j14 = this.f268439e;
        long j15 = this.f268440f;
        if (j14 > j15 || j15 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.f268439e + FlightsConstants.MINUS_OPERATOR + this.f268440f + ")";
        }
        return m210235m() + " (" + this.f268439e + " : " + this.f268440f + ") <<" + new String(this.f268438d).substring((int) this.f268439e, ((int) this.f268440f) + 1) + ">>";
    }
}
