package p631u4;

import android.view.animation.Interpolator;

/* compiled from: LookupTableInterpolator.java */
/* renamed from: u4.d */
/* loaded from: classes.dex */
public abstract class AbstractInterpolatorC74759d implements Interpolator {

    /* renamed from: a */
    public final float[] f302291a;

    /* renamed from: b */
    public final float f302292b;

    public AbstractInterpolatorC74759d(float[] fArr) {
        this.f302291a = fArr;
        this.f302292b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f14) {
        if (f14 >= 1.0f) {
            return 1.0f;
        }
        if (f14 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f302291a;
        int iMin = Math.min((int) ((fArr.length - 1) * f14), fArr.length - 2);
        float f15 = this.f302292b;
        float f16 = (f14 - (iMin * f15)) / f15;
        float[] fArr2 = this.f302291a;
        float f17 = fArr2[iMin];
        return f17 + (f16 * (fArr2[iMin + 1] - f17));
    }
}
