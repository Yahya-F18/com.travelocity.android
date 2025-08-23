package p174da;

import java.util.Arrays;
import p315ia.C33938b;
import p315ia.C33943g;

/* compiled from: GradientColor.java */
/* renamed from: da.d */
/* loaded from: classes12.dex */
public class C21392d {

    /* renamed from: a */
    public final float[] f73746a;

    /* renamed from: b */
    public final int[] f73747b;

    public C21392d(float[] fArr, int[] iArr) {
        this.f73746a = fArr;
        this.f73747b = iArr;
    }

    /* renamed from: a */
    public C21392d m62781a(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i14 = 0; i14 < fArr.length; i14++) {
            iArr[i14] = m62782b(fArr[i14]);
        }
        return new C21392d(fArr, iArr);
    }

    /* renamed from: b */
    public final int m62782b(float f14) {
        int iBinarySearch = Arrays.binarySearch(this.f73746a, f14);
        if (iBinarySearch >= 0) {
            return this.f73747b[iBinarySearch];
        }
        int i14 = -(iBinarySearch + 1);
        if (i14 == 0) {
            return this.f73747b[0];
        }
        int[] iArr = this.f73747b;
        if (i14 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f73746a;
        int i15 = i14 - 1;
        float f15 = fArr[i15];
        return C33938b.m100962c((f14 - f15) / (fArr[i14] - f15), iArr[i15], iArr[i14]);
    }

    /* renamed from: c */
    public int[] m62783c() {
        return this.f73747b;
    }

    /* renamed from: d */
    public float[] m62784d() {
        return this.f73746a;
    }

    /* renamed from: e */
    public int m62785e() {
        return this.f73747b.length;
    }

    /* renamed from: f */
    public void m62786f(C21392d c21392d, C21392d c21392d2, float f14) {
        if (c21392d.f73747b.length == c21392d2.f73747b.length) {
            for (int i14 = 0; i14 < c21392d.f73747b.length; i14++) {
                this.f73746a[i14] = C33943g.m101001i(c21392d.f73746a[i14], c21392d2.f73746a[i14], f14);
                this.f73747b[i14] = C33938b.m100962c(f14, c21392d.f73747b[i14], c21392d2.f73747b[i14]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c21392d.f73747b.length + " vs " + c21392d2.f73747b.length + ")");
    }
}
