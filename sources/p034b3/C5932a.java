package p034b3;

import androidx.annotation.NonNull;
import com.expedia.p125lx.common.MapConstants;
import p052c3.C7441b;

/* compiled from: CamColor.java */
/* renamed from: b3.a */
/* loaded from: classes.dex */
public class C5932a {

    /* renamed from: a */
    public final float f31083a;

    /* renamed from: b */
    public final float f31084b;

    /* renamed from: c */
    public final float f31085c;

    /* renamed from: d */
    public final float f31086d;

    /* renamed from: e */
    public final float f31087e;

    /* renamed from: f */
    public final float f31088f;

    /* renamed from: g */
    public final float f31089g;

    /* renamed from: h */
    public final float f31090h;

    /* renamed from: i */
    public final float f31091i;

    public C5932a(float f14, float f15, float f16, float f17, float f18, float f19, float f24, float f25, float f26) {
        this.f31083a = f14;
        this.f31084b = f15;
        this.f31085c = f16;
        this.f31086d = f17;
        this.f31087e = f18;
        this.f31088f = f19;
        this.f31089g = f24;
        this.f31090h = f25;
        this.f31091i = f26;
    }

    /* renamed from: b */
    public static C5932a m26549b(float f14, float f15, float f16) {
        float f17 = 100.0f;
        float f18 = 1000.0f;
        float f19 = 0.0f;
        C5932a c5932a = null;
        float f24 = 1000.0f;
        while (Math.abs(f19 - f17) > 0.01f) {
            float f25 = ((f17 - f19) / 2.0f) + f19;
            int iM26564p = m26552e(f25, f15, f14).m26564p();
            float fM26566b = C5933b.m26566b(iM26564p);
            float fAbs = Math.abs(f16 - fM26566b);
            if (fAbs < 0.2f) {
                C5932a c5932aM26550c = m26550c(iM26564p);
                float fM26556a = c5932aM26550c.m26556a(m26552e(c5932aM26550c.m26561k(), c5932aM26550c.m26559i(), f14));
                if (fM26556a <= 1.0f) {
                    c5932a = c5932aM26550c;
                    f18 = fAbs;
                    f24 = fM26556a;
                }
            }
            if (f18 == 0.0f && f24 == 0.0f) {
                return c5932a;
            }
            if (fM26566b < f16) {
                f19 = f25;
            } else {
                f17 = f25;
            }
        }
        return c5932a;
    }

    @NonNull
    /* renamed from: c */
    public static C5932a m26550c(int i14) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m26551d(i14, C5943l.f31125k, fArr, fArr2);
        return new C5932a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    /* renamed from: d */
    public static void m26551d(int i14, @NonNull C5943l c5943l, float[] fArr, @NonNull float[] fArr2) {
        C5933b.m26570f(i14, fArr2);
        float[][] fArr3 = C5933b.f31092a;
        float f14 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f15 = fArr4[0] * f14;
        float f16 = fArr2[1];
        float f17 = f15 + (fArr4[1] * f16);
        float f18 = fArr2[2];
        float f19 = f17 + (fArr4[2] * f18);
        float[] fArr5 = fArr3[1];
        float f24 = (fArr5[0] * f14) + (fArr5[1] * f16) + (fArr5[2] * f18);
        float[] fArr6 = fArr3[2];
        float f25 = (f14 * fArr6[0]) + (f16 * fArr6[1]) + (f18 * fArr6[2]);
        float f26 = c5943l.m26670i()[0] * f19;
        float f27 = c5943l.m26670i()[1] * f24;
        float f28 = c5943l.m26670i()[2] * f25;
        float fPow = (float) Math.pow((c5943l.m26664c() * Math.abs(f26)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((c5943l.m26664c() * Math.abs(f27)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((c5943l.m26664c() * Math.abs(f28)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f26) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f27) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f28) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d14 = fSignum3;
        float f29 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d14)) / 11.0f;
        float f34 = ((float) ((fSignum + fSignum2) - (d14 * 2.0d))) / 9.0f;
        float f35 = fSignum2 * 20.0f;
        float f36 = (((fSignum * 20.0f) + f35) + (21.0f * fSignum3)) / 20.0f;
        float f37 = (((fSignum * 40.0f) + f35) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f34, f29)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f38 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f37 * c5943l.m26667f()) / c5943l.m26662a(), c5943l.m26663b() * c5943l.m26671j())) * 100.0f;
        float fM26663b = (4.0f / c5943l.m26663b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (c5943l.m26662a() + 4.0f) * c5943l.m26665d();
        float fSqrt = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, c5943l.m26666e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c5943l.m26668g()) * c5943l.m26669h()) * ((float) Math.sqrt((f29 * f29) + (f34 * f34)))) / (f36 + 0.305f), 0.9d));
        float fM26665d = c5943l.m26665d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((r4 * c5943l.m26663b()) / (c5943l.m26662a() + 4.0f))) * 50.0f;
        float f39 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fM26665d) + 1.0f)) * 43.85965f;
        double d15 = f38;
        float fCos = ((float) Math.cos(d15)) * fLog;
        float fSin = fLog * ((float) Math.sin(d15));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fM26663b;
            fArr[2] = fM26665d;
            fArr[3] = fSqrt2;
            fArr[4] = f39;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    @NonNull
    /* renamed from: e */
    public static C5932a m26552e(float f14, float f15, float f16) {
        return m26553f(f14, f15, f16, C5943l.f31125k);
    }

    @NonNull
    /* renamed from: f */
    public static C5932a m26553f(float f14, float f15, float f16, C5943l c5943l) {
        float fM26663b = (4.0f / c5943l.m26663b()) * ((float) Math.sqrt(f14 / 100.0d)) * (c5943l.m26662a() + 4.0f) * c5943l.m26665d();
        float fM26665d = c5943l.m26665d() * f15;
        float fSqrt = ((float) Math.sqrt(((f15 / ((float) Math.sqrt(r4))) * c5943l.m26663b()) / (c5943l.m26662a() + 4.0f))) * 50.0f;
        float f17 = (1.7f * f14) / ((0.007f * f14) + 1.0f);
        float fLog = ((float) Math.log((fM26665d * 0.0228d) + 1.0d)) * 43.85965f;
        double d14 = (3.1415927f * f16) / 180.0f;
        return new C5932a(f16, f15, f14, fM26663b, fM26665d, fSqrt, f17, ((float) Math.cos(d14)) * fLog, fLog * ((float) Math.sin(d14)));
    }

    /* renamed from: m */
    public static int m26554m(float f14, float f15, float f16) {
        return m26555n(f14, f15, f16, C5943l.f31125k);
    }

    /* renamed from: n */
    public static int m26555n(float f14, float f15, float f16, @NonNull C5943l c5943l) {
        if (f15 < 1.0d || Math.round(f16) <= MapConstants.DEFAULT_COORDINATE || Math.round(f16) >= 100.0d) {
            return C5933b.m26565a(f16);
        }
        float fMin = f14 < 0.0f ? 0.0f : Math.min(360.0f, f14);
        C5932a c5932a = null;
        boolean z14 = true;
        float f17 = 0.0f;
        float f18 = f15;
        while (Math.abs(f17 - f15) >= 0.4f) {
            C5932a c5932aM26549b = m26549b(fMin, f18, f16);
            if (!z14) {
                if (c5932aM26549b == null) {
                    f15 = f18;
                } else {
                    f17 = f18;
                    c5932a = c5932aM26549b;
                }
                f18 = ((f15 - f17) / 2.0f) + f17;
            } else {
                if (c5932aM26549b != null) {
                    return c5932aM26549b.m26563o(c5943l);
                }
                f18 = ((f15 - f17) / 2.0f) + f17;
                z14 = false;
            }
        }
        return c5932a == null ? C5933b.m26565a(f16) : c5932a.m26563o(c5943l);
    }

    /* renamed from: a */
    public float m26556a(@NonNull C5932a c5932a) {
        float fM26562l = m26562l() - c5932a.m26562l();
        float fM26557g = m26557g() - c5932a.m26557g();
        float fM26558h = m26558h() - c5932a.m26558h();
        return (float) (Math.pow(Math.sqrt((fM26562l * fM26562l) + (fM26557g * fM26557g) + (fM26558h * fM26558h)), 0.63d) * 1.41d);
    }

    /* renamed from: g */
    public float m26557g() {
        return this.f31090h;
    }

    /* renamed from: h */
    public float m26558h() {
        return this.f31091i;
    }

    /* renamed from: i */
    public float m26559i() {
        return this.f31084b;
    }

    /* renamed from: j */
    public float m26560j() {
        return this.f31083a;
    }

    /* renamed from: k */
    public float m26561k() {
        return this.f31085c;
    }

    /* renamed from: l */
    public float m26562l() {
        return this.f31089g;
    }

    /* renamed from: o */
    public int m26563o(@NonNull C5943l c5943l) {
        float fPow = (float) Math.pow(((((double) m26559i()) == MapConstants.DEFAULT_COORDINATE || ((double) m26561k()) == MapConstants.DEFAULT_COORDINATE) ? 0.0f : m26559i() / ((float) Math.sqrt(m26561k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, c5943l.m26666e()), 0.73d), 1.1111111111111112d);
        double dM26560j = (m26560j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dM26560j) + 3.8d)) * 0.25f;
        float fM26662a = c5943l.m26662a() * ((float) Math.pow(m26561k() / 100.0d, (1.0d / c5943l.m26663b()) / c5943l.m26671j()));
        float fM26668g = fCos * 3846.1538f * c5943l.m26668g() * c5943l.m26669h();
        float fM26667f = fM26662a / c5943l.m26667f();
        float fSin = (float) Math.sin(dM26560j);
        float fCos2 = (float) Math.cos(dM26560j);
        float f14 = (((0.305f + fM26667f) * 23.0f) * fPow) / (((fM26668g * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f15 = fCos2 * f14;
        float f16 = f14 * fSin;
        float f17 = fM26667f * 460.0f;
        float f18 = (((451.0f * f15) + f17) + (288.0f * f16)) / 1403.0f;
        float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
        float fSignum = Math.signum(f18) * (100.0f / c5943l.m26664c()) * ((float) Math.pow((float) Math.max(MapConstants.DEFAULT_COORDINATE, (Math.abs(f18) * 27.13d) / (400.0d - Math.abs(f18))), 2.380952380952381d));
        float fSignum2 = Math.signum(f19) * (100.0f / c5943l.m26664c()) * ((float) Math.pow((float) Math.max(MapConstants.DEFAULT_COORDINATE, (Math.abs(f19) * 27.13d) / (400.0d - Math.abs(f19))), 2.380952380952381d));
        float fSignum3 = Math.signum(((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f) * (100.0f / c5943l.m26664c()) * ((float) Math.pow((float) Math.max(MapConstants.DEFAULT_COORDINATE, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f24 = fSignum / c5943l.m26670i()[0];
        float f25 = fSignum2 / c5943l.m26670i()[1];
        float f26 = fSignum3 / c5943l.m26670i()[2];
        float[][] fArr = C5933b.f31093b;
        float[] fArr2 = fArr[0];
        float f27 = (fArr2[0] * f24) + (fArr2[1] * f25) + (fArr2[2] * f26);
        float[] fArr3 = fArr[1];
        float f28 = (fArr3[0] * f24) + (fArr3[1] * f25) + (fArr3[2] * f26);
        float[] fArr4 = fArr[2];
        return C7441b.m31266d(f27, f28, (f24 * fArr4[0]) + (f25 * fArr4[1]) + (f26 * fArr4[2]));
    }

    /* renamed from: p */
    public int m26564p() {
        return m26563o(C5943l.f31125k);
    }
}
