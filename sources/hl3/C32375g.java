package hl3;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* compiled from: MatrixEvaluator.java */
/* renamed from: hl3.g */
/* loaded from: classes10.dex */
public class C32375g implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    public final float[] f121750a = new float[9];

    /* renamed from: b */
    public final float[] f121751b = new float[9];

    /* renamed from: c */
    public final Matrix f121752c = new Matrix();

    @NonNull
    /* renamed from: a */
    public Matrix mo50941a(float f14, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        matrix.getValues(this.f121750a);
        matrix2.getValues(this.f121751b);
        for (int i14 = 0; i14 < 9; i14++) {
            float[] fArr = this.f121751b;
            float f15 = fArr[i14];
            float f16 = this.f121750a[i14];
            fArr[i14] = f16 + ((f15 - f16) * f14);
        }
        this.f121752c.setValues(this.f121751b);
        return this.f121752c;
    }
}
