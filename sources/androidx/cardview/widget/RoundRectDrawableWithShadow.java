package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a */
    public static final double f8494a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public static float m5955a(float f14, float f15, boolean z14) {
        return z14 ? (float) (f14 + ((1.0d - f8494a) * f15)) : f14;
    }

    /* renamed from: b */
    public static float m5956b(float f14, float f15, boolean z14) {
        return z14 ? (float) ((f14 * 1.5f) + ((1.0d - f8494a) * f15)) : f14 * 1.5f;
    }
}
