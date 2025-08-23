package p561r2;

/* compiled from: Schlick.java */
/* renamed from: r2.i */
/* loaded from: classes.dex */
public class C63581i extends C63575c {

    /* renamed from: d */
    public double f253681d;

    /* renamed from: e */
    public double f253682e;

    public C63581i(String str) {
        this.f253626a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f253681d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i14 = iIndexOf2 + 1;
        this.f253682e = Double.parseDouble(str.substring(i14, str.indexOf(44, i14)).trim());
    }

    @Override // p561r2.C63575c
    /* renamed from: a */
    public double mo197968a(double d14) {
        return m197997e(d14);
    }

    @Override // p561r2.C63575c
    /* renamed from: b */
    public double mo197969b(double d14) {
        return m197996d(d14);
    }

    /* renamed from: d */
    public final double m197996d(double d14) {
        double d15 = this.f253682e;
        if (d14 < d15) {
            double d16 = this.f253681d;
            return ((d16 * d15) * d15) / ((((d15 - d14) * d16) + d14) * ((d16 * (d15 - d14)) + d14));
        }
        double d17 = this.f253681d;
        return (((d15 - 1.0d) * d17) * (d15 - 1.0d)) / (((((-d17) * (d15 - d14)) - d14) + 1.0d) * ((((-d17) * (d15 - d14)) - d14) + 1.0d));
    }

    /* renamed from: e */
    public final double m197997e(double d14) {
        double d15 = this.f253682e;
        return d14 < d15 ? (d15 * d14) / (d14 + (this.f253681d * (d15 - d14))) : ((1.0d - d15) * (d14 - 1.0d)) / ((1.0d - d14) - (this.f253681d * (d15 - d14)));
    }
}
