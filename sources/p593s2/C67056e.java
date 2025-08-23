package p593s2;

/* compiled from: CLNumber.java */
/* renamed from: s2.e */
/* loaded from: classes.dex */
public class C67056e extends C67054c {

    /* renamed from: i */
    public float f268444i;

    public C67056e(char[] cArr) {
        super(cArr);
        this.f268444i = Float.NaN;
    }

    /* renamed from: u */
    public static C67054c m210243u(char[] cArr) {
        return new C67056e(cArr);
    }

    @Override // p593s2.C67054c
    /* renamed from: k */
    public float mo210233k() {
        if (Float.isNaN(this.f268444i)) {
            this.f268444i = Float.parseFloat(m210230b());
        }
        return this.f268444i;
    }

    @Override // p593s2.C67054c
    /* renamed from: t */
    public String mo210212t() {
        float fMo210233k = mo210233k();
        int i14 = (int) fMo210233k;
        if (i14 == fMo210233k) {
            return "" + i14;
        }
        return "" + fMo210233k;
    }

    /* renamed from: v */
    public int m210244v() {
        if (Float.isNaN(this.f268444i)) {
            this.f268444i = Integer.parseInt(m210230b());
        }
        return (int) this.f268444i;
    }
}
