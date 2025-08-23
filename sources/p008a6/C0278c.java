package p008a6;

import android.opengl.Matrix;
import androidx.media3.common.util.C4183d0;
import androidx.media3.common.util.GlUtil;

/* compiled from: FrameRotationQueue.java */
/* renamed from: a6.c */
/* loaded from: classes.dex */
public final class C0278c {

    /* renamed from: a */
    public final float[] f1284a = new float[16];

    /* renamed from: b */
    public final float[] f1285b = new float[16];

    /* renamed from: c */
    public final C4183d0<float[]> f1286c = new C4183d0<>();

    /* renamed from: d */
    public boolean f1287d;

    /* renamed from: a */
    public static void m793a(float[] fArr, float[] fArr2) {
        GlUtil.m19045k(fArr);
        float f14 = fArr2[10];
        float f15 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f14 * f14) + (f15 * f15));
        float f16 = fArr2[10];
        fArr[0] = f16 / fSqrt;
        float f17 = fArr2[8];
        fArr[2] = f17 / fSqrt;
        fArr[8] = (-f17) / fSqrt;
        fArr[10] = f16 / fSqrt;
    }

    /* renamed from: b */
    public static void m794b(float[] fArr, float[] fArr2) {
        float f14 = fArr2[0];
        float f15 = -fArr2[1];
        float f16 = -fArr2[2];
        float length = Matrix.length(f14, f15, f16);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f14 / length, f15 / length, f16 / length);
        } else {
            GlUtil.m19045k(fArr);
        }
    }

    /* renamed from: c */
    public boolean m795c(float[] fArr, long j14) {
        float[] fArrM19120j = this.f1286c.m19120j(j14);
        if (fArrM19120j == null) {
            return false;
        }
        m794b(this.f1285b, fArrM19120j);
        if (!this.f1287d) {
            m793a(this.f1284a, this.f1285b);
            this.f1287d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f1284a, 0, this.f1285b, 0);
        return true;
    }

    /* renamed from: d */
    public void m796d() {
        this.f1286c.m19114c();
        this.f1287d = false;
    }

    /* renamed from: e */
    public void m797e(long j14, float[] fArr) {
        this.f1286c.m19112a(j14, fArr);
    }
}
