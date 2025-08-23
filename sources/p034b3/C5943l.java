package p034b3;

import androidx.annotation.NonNull;
import com.expedia.p125lx.common.MapConstants;

/* compiled from: ViewingConditions.java */
/* renamed from: b3.l */
/* loaded from: classes.dex */
public final class C5943l {

    /* renamed from: k */
    public static final C5943l f31125k = m26661k(C5933b.f31094c, (float) ((C5933b.m26572h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a */
    public final float f31126a;

    /* renamed from: b */
    public final float f31127b;

    /* renamed from: c */
    public final float f31128c;

    /* renamed from: d */
    public final float f31129d;

    /* renamed from: e */
    public final float f31130e;

    /* renamed from: f */
    public final float f31131f;

    /* renamed from: g */
    public final float[] f31132g;

    /* renamed from: h */
    public final float f31133h;

    /* renamed from: i */
    public final float f31134i;

    /* renamed from: j */
    public final float f31135j;

    public C5943l(float f14, float f15, float f16, float f17, float f18, float f19, float[] fArr, float f24, float f25, float f26) {
        this.f31131f = f14;
        this.f31126a = f15;
        this.f31127b = f16;
        this.f31128c = f17;
        this.f31129d = f18;
        this.f31130e = f19;
        this.f31132g = fArr;
        this.f31133h = f24;
        this.f31134i = f25;
        this.f31135j = f26;
    }

    @NonNull
    /* renamed from: k */
    public static C5943l m26661k(@NonNull float[] fArr, float f14, float f15, float f16, boolean z14) {
        float[][] fArr2 = C5933b.f31092a;
        float f17 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f18 = fArr3[0] * f17;
        float f19 = fArr[1];
        float f24 = f18 + (fArr3[1] * f19);
        float f25 = fArr[2];
        float f26 = f24 + (fArr3[2] * f25);
        float[] fArr4 = fArr2[1];
        float f27 = (fArr4[0] * f17) + (fArr4[1] * f19) + (fArr4[2] * f25);
        float[] fArr5 = fArr2[2];
        float f28 = (f17 * fArr5[0]) + (f19 * fArr5[1]) + (f25 * fArr5[2]);
        float f29 = (f16 / 10.0f) + 0.8f;
        float fM26568d = ((double) f29) >= 0.9d ? C5933b.m26568d(0.59f, 0.69f, (f29 - 0.9f) * 10.0f) : C5933b.m26568d(0.525f, 0.59f, (f29 - 0.8f) * 10.0f);
        float fExp = z14 ? 1.0f : (1.0f - (((float) Math.exp(((-f14) - 42.0f) / 92.0f)) * 0.2777778f)) * f29;
        double d14 = fExp;
        if (d14 > 1.0d) {
            fExp = 1.0f;
        } else if (d14 < MapConstants.DEFAULT_COORDINATE) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f26) * fExp) + 1.0f) - fExp, (((100.0f / f27) * fExp) + 1.0f) - fExp, (((100.0f / f28) * fExp) + 1.0f) - fExp};
        float f34 = 1.0f / ((5.0f * f14) + 1.0f);
        float f35 = f34 * f34 * f34 * f34;
        float f36 = 1.0f - f35;
        float fCbrt = (f35 * f14) + (0.1f * f36 * f36 * ((float) Math.cbrt(f14 * 5.0d)));
        float fM26572h = C5933b.m26572h(f15) / fArr[1];
        double d15 = fM26572h;
        float fSqrt = ((float) Math.sqrt(d15)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d15, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * fCbrt) * f26) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * fCbrt) * f27) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * fCbrt) * f28) / 100.0d, 0.42d)};
        float f37 = fArr7[0];
        float f38 = (f37 * 400.0f) / (f37 + 27.13f);
        float f39 = fArr7[1];
        float f44 = (f39 * 400.0f) / (f39 + 27.13f);
        float f45 = fArr7[2];
        float[] fArr8 = {f38, f44, (400.0f * f45) / (f45 + 27.13f)};
        return new C5943l(fM26572h, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fM26568d, f29, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    /* renamed from: a */
    public float m26662a() {
        return this.f31126a;
    }

    /* renamed from: b */
    public float m26663b() {
        return this.f31129d;
    }

    /* renamed from: c */
    public float m26664c() {
        return this.f31133h;
    }

    /* renamed from: d */
    public float m26665d() {
        return this.f31134i;
    }

    /* renamed from: e */
    public float m26666e() {
        return this.f31131f;
    }

    /* renamed from: f */
    public float m26667f() {
        return this.f31127b;
    }

    /* renamed from: g */
    public float m26668g() {
        return this.f31130e;
    }

    /* renamed from: h */
    public float m26669h() {
        return this.f31128c;
    }

    @NonNull
    /* renamed from: i */
    public float[] m26670i() {
        return this.f31132g;
    }

    /* renamed from: j */
    public float m26671j() {
        return this.f31135j;
    }
}
