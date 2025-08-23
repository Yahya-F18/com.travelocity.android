package p525q2;

/* compiled from: CustomVariable.java */
/* renamed from: q2.a */
/* loaded from: classes.dex */
public class C61846a {

    /* renamed from: a */
    public String f245925a;

    /* renamed from: b */
    public int f245926b;

    /* renamed from: c */
    public int f245927c;

    /* renamed from: d */
    public float f245928d;

    /* renamed from: e */
    public String f245929e;

    /* renamed from: f */
    public boolean f245930f;

    public C61846a(C61846a c61846a) {
        this.f245927c = Integer.MIN_VALUE;
        this.f245928d = Float.NaN;
        this.f245929e = null;
        this.f245925a = c61846a.f245925a;
        this.f245926b = c61846a.f245926b;
        this.f245927c = c61846a.f245927c;
        this.f245928d = c61846a.f245928d;
        this.f245929e = c61846a.f245929e;
        this.f245930f = c61846a.f245930f;
    }

    /* renamed from: a */
    public static String m192975a(int i14) {
        return "#" + ("00000000" + Integer.toHexString(i14)).substring(r2.length() - 8);
    }

    /* renamed from: b */
    public C61846a m192976b() {
        return new C61846a(this);
    }

    /* renamed from: c */
    public boolean m192977c() {
        return this.f245930f;
    }

    /* renamed from: d */
    public float m192978d() {
        return this.f245928d;
    }

    /* renamed from: e */
    public int m192979e() {
        return this.f245927c;
    }

    /* renamed from: f */
    public String m192980f() {
        return this.f245925a;
    }

    /* renamed from: g */
    public String m192981g() {
        return this.f245929e;
    }

    /* renamed from: h */
    public int m192982h() {
        return this.f245926b;
    }

    /* renamed from: i */
    public void m192983i(float f14) {
        this.f245928d = f14;
    }

    /* renamed from: j */
    public void m192984j(int i14) {
        this.f245927c = i14;
    }

    public String toString() {
        String str = this.f245925a + ':';
        switch (this.f245926b) {
            case 900:
                return str + this.f245927c;
            case 901:
                return str + this.f245928d;
            case 902:
                return str + m192975a(this.f245927c);
            case 903:
                return str + this.f245929e;
            case 904:
                return str + Boolean.valueOf(this.f245930f);
            case 905:
                return str + this.f245928d;
            default:
                return str + "????";
        }
    }

    public C61846a(String str, int i14, int i15) {
        this.f245927c = Integer.MIN_VALUE;
        this.f245928d = Float.NaN;
        this.f245929e = null;
        this.f245925a = str;
        this.f245926b = i14;
        if (i14 == 901) {
            this.f245928d = i15;
        } else {
            this.f245927c = i15;
        }
    }

    public C61846a(String str, int i14, float f14) {
        this.f245927c = Integer.MIN_VALUE;
        this.f245929e = null;
        this.f245925a = str;
        this.f245926b = i14;
        this.f245928d = f14;
    }
}
