package sl3;

/* compiled from: MathUtils.java */
/* renamed from: sl3.a */
/* loaded from: classes10.dex */
public final class C69304a {
    /* renamed from: a */
    public static float m216513a(float f14, float f15, float f16, float f17) {
        return (float) Math.hypot(f16 - f14, f17 - f15);
    }

    /* renamed from: b */
    public static float m216514b(float f14, float f15, float f16, float f17, float f18, float f19) {
        return m216516d(m216513a(f14, f15, f16, f17), m216513a(f14, f15, f18, f17), m216513a(f14, f15, f18, f19), m216513a(f14, f15, f16, f19));
    }

    /* renamed from: c */
    public static float m216515c(float f14, float f15, float f16) {
        return ((1.0f - f16) * f14) + (f16 * f15);
    }

    /* renamed from: d */
    public static float m216516d(float f14, float f15, float f16, float f17) {
        return (f14 <= f15 || f14 <= f16 || f14 <= f17) ? (f15 <= f16 || f15 <= f17) ? f16 > f17 ? f16 : f17 : f15 : f14;
    }
}
