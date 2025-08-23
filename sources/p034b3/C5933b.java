package p034b3;

import android.graphics.Color;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import p052c3.C7441b;

/* compiled from: CamUtils.java */
/* renamed from: b3.b */
/* loaded from: classes.dex */
public final class C5933b {

    /* renamed from: a */
    public static final float[][] f31092a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b */
    public static final float[][] f31093b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c */
    public static final float[] f31094c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d */
    public static final float[][] f31095d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: a */
    public static int m26565a(float f14) {
        if (f14 < 1.0f) {
            return DefaultPolylineConfiguration.color;
        }
        if (f14 > 99.0f) {
            return -1;
        }
        float f15 = (f14 + 16.0f) / 116.0f;
        float f16 = f14 > 8.0f ? f15 * f15 * f15 : f14 / 903.2963f;
        float f17 = f15 * f15 * f15;
        boolean z14 = f17 > 0.008856452f;
        float f18 = z14 ? f17 : ((f15 * 116.0f) - 16.0f) / 903.2963f;
        if (!z14) {
            f17 = ((f15 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f31094c;
        return C7441b.m31266d(f18 * fArr[0], f16 * fArr[1], f17 * fArr[2]);
    }

    /* renamed from: b */
    public static float m26566b(int i14) {
        return m26567c(m26571g(i14));
    }

    /* renamed from: c */
    public static float m26567c(float f14) {
        float f15 = f14 / 100.0f;
        return f15 <= 0.008856452f ? f15 * 903.2963f : (((float) Math.cbrt(f15)) * 116.0f) - 16.0f;
    }

    /* renamed from: d */
    public static float m26568d(float f14, float f15, float f16) {
        return f14 + ((f15 - f14) * f16);
    }

    /* renamed from: e */
    public static float m26569e(int i14) {
        float f14 = i14 / 255.0f;
        return (f14 <= 0.04045f ? f14 / 12.92f : (float) Math.pow((f14 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* renamed from: f */
    public static void m26570f(int i14, @NonNull float[] fArr) {
        float fM26569e = m26569e(Color.red(i14));
        float fM26569e2 = m26569e(Color.green(i14));
        float fM26569e3 = m26569e(Color.blue(i14));
        float[][] fArr2 = f31095d;
        float[] fArr3 = fArr2[0];
        fArr[0] = (fArr3[0] * fM26569e) + (fArr3[1] * fM26569e2) + (fArr3[2] * fM26569e3);
        float[] fArr4 = fArr2[1];
        fArr[1] = (fArr4[0] * fM26569e) + (fArr4[1] * fM26569e2) + (fArr4[2] * fM26569e3);
        float[] fArr5 = fArr2[2];
        fArr[2] = (fM26569e * fArr5[0]) + (fM26569e2 * fArr5[1]) + (fM26569e3 * fArr5[2]);
    }

    /* renamed from: g */
    public static float m26571g(int i14) {
        float fM26569e = m26569e(Color.red(i14));
        float fM26569e2 = m26569e(Color.green(i14));
        float fM26569e3 = m26569e(Color.blue(i14));
        float[] fArr = f31095d[1];
        return (fM26569e * fArr[0]) + (fM26569e2 * fArr[1]) + (fM26569e3 * fArr[2]);
    }

    /* renamed from: h */
    public static float m26572h(float f14) {
        return (f14 > 8.0f ? (float) Math.pow((f14 + 16.0d) / 116.0d, 3.0d) : f14 / 903.2963f) * 100.0f;
    }
}
