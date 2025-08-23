package p561r2;

import com.expedia.p125lx.common.MapConstants;
import java.util.Arrays;

/* compiled from: Easing.java */
/* renamed from: r2.c */
/* loaded from: classes.dex */
public class C63575c {

    /* renamed from: b */
    public static C63575c f253624b = new C63575c();

    /* renamed from: c */
    public static String[] f253625c = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a */
    public String f253626a = "identity";

    /* compiled from: Easing.java */
    /* renamed from: r2.c$a */
    public static class a extends C63575c {

        /* renamed from: h */
        public static double f253627h = 0.01d;

        /* renamed from: i */
        public static double f253628i = 1.0E-4d;

        /* renamed from: d */
        public double f253629d;

        /* renamed from: e */
        public double f253630e;

        /* renamed from: f */
        public double f253631f;

        /* renamed from: g */
        public double f253632g;

        public a(String str) {
            this.f253626a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f253629d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i14 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i14);
            this.f253630e = Double.parseDouble(str.substring(i14, iIndexOf3).trim());
            int i15 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i15);
            this.f253631f = Double.parseDouble(str.substring(i15, iIndexOf4).trim());
            int i16 = iIndexOf4 + 1;
            this.f253632g = Double.parseDouble(str.substring(i16, str.indexOf(41, i16)).trim());
        }

        @Override // p561r2.C63575c
        /* renamed from: a */
        public double mo197968a(double d14) {
            if (d14 <= MapConstants.DEFAULT_COORDINATE) {
                return MapConstants.DEFAULT_COORDINATE;
            }
            if (d14 >= 1.0d) {
                return 1.0d;
            }
            double d15 = 0.5d;
            double d16 = 0.5d;
            while (d15 > f253627h) {
                d15 *= 0.5d;
                d16 = m197970d(d16) < d14 ? d16 + d15 : d16 - d15;
            }
            double d17 = d16 - d15;
            double dM197970d = m197970d(d17);
            double d18 = d16 + d15;
            double dM197970d2 = m197970d(d18);
            double dM197971e = m197971e(d17);
            return (((m197971e(d18) - dM197971e) * (d14 - dM197970d)) / (dM197970d2 - dM197970d)) + dM197971e;
        }

        @Override // p561r2.C63575c
        /* renamed from: b */
        public double mo197969b(double d14) {
            double d15 = 0.5d;
            double d16 = 0.5d;
            while (d15 > f253628i) {
                d15 *= 0.5d;
                d16 = m197970d(d16) < d14 ? d16 + d15 : d16 - d15;
            }
            double d17 = d16 - d15;
            double d18 = d16 + d15;
            return (m197971e(d18) - m197971e(d17)) / (m197970d(d18) - m197970d(d17));
        }

        /* renamed from: d */
        public final double m197970d(double d14) {
            double d15 = 1.0d - d14;
            double d16 = 3.0d * d15;
            return (this.f253629d * d15 * d16 * d14) + (this.f253631f * d16 * d14 * d14) + (d14 * d14 * d14);
        }

        /* renamed from: e */
        public final double m197971e(double d14) {
            double d15 = 1.0d - d14;
            double d16 = 3.0d * d15;
            return (this.f253630e * d15 * d16 * d14) + (this.f253632g * d16 * d14 * d14) + (d14 * d14 * d14);
        }
    }

    /* renamed from: c */
    public static C63575c m197967c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new C63583k(str);
        }
        if (str.startsWith("Schlick")) {
            return new C63581i(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f253625c));
                return f253624b;
        }
    }

    /* renamed from: b */
    public double mo197969b(double d14) {
        return 1.0d;
    }

    public String toString() {
        return this.f253626a;
    }

    /* renamed from: a */
    public double mo197968a(double d14) {
        return d14;
    }
}
