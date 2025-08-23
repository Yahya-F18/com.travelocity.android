package p561r2;

import java.text.DecimalFormat;
import java.util.Arrays;

/* compiled from: SplineSet.java */
/* renamed from: r2.j */
/* loaded from: classes.dex */
public abstract class AbstractC63582j {

    /* renamed from: a */
    public AbstractC63574b f253683a;

    /* renamed from: b */
    public int[] f253684b = new int[10];

    /* renamed from: c */
    public float[] f253685c = new float[10];

    /* renamed from: d */
    public int f253686d;

    /* renamed from: e */
    public String f253687e;

    /* compiled from: SplineSet.java */
    /* renamed from: r2.j$a */
    public static class a {
        /* renamed from: a */
        public static void m198002a(int[] iArr, float[] fArr, int i14, int i15) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i15;
            iArr2[1] = i14;
            int i16 = 2;
            while (i16 > 0) {
                int i17 = iArr2[i16 - 1];
                int i18 = i16 - 2;
                int i19 = iArr2[i18];
                if (i17 < i19) {
                    int iM198003b = m198003b(iArr, fArr, i17, i19);
                    iArr2[i18] = iM198003b - 1;
                    iArr2[i16 - 1] = i17;
                    int i24 = i16 + 1;
                    iArr2[i16] = i19;
                    i16 += 2;
                    iArr2[i24] = iM198003b + 1;
                } else {
                    i16 = i18;
                }
            }
        }

        /* renamed from: b */
        public static int m198003b(int[] iArr, float[] fArr, int i14, int i15) {
            int i16 = iArr[i15];
            int i17 = i14;
            while (i14 < i15) {
                if (iArr[i14] <= i16) {
                    m198004c(iArr, fArr, i17, i14);
                    i17++;
                }
                i14++;
            }
            m198004c(iArr, fArr, i17, i15);
            return i17;
        }

        /* renamed from: c */
        public static void m198004c(int[] iArr, float[] fArr, int i14, int i15) {
            int i16 = iArr[i14];
            iArr[i14] = iArr[i15];
            iArr[i15] = i16;
            float f14 = fArr[i14];
            fArr[i14] = fArr[i15];
            fArr[i15] = f14;
        }
    }

    /* renamed from: a */
    public float m197998a(float f14) {
        return (float) this.f253683a.mo197949c(f14, 0);
    }

    /* renamed from: b */
    public void mo197999b(int i14, float f14) {
        int[] iArr = this.f253684b;
        if (iArr.length < this.f253686d + 1) {
            this.f253684b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f253685c;
            this.f253685c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f253684b;
        int i15 = this.f253686d;
        iArr2[i15] = i14;
        this.f253685c[i15] = f14;
        this.f253686d = i15 + 1;
    }

    /* renamed from: c */
    public void m198000c(String str) {
        this.f253687e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo198001d(int r10) {
        /*
            r9 = this;
            int r0 = r9.f253686d
            if (r0 != 0) goto L5
            return
        L5:
            int[] r1 = r9.f253684b
            float[] r2 = r9.f253685c
            r3 = 1
            int r0 = r0 - r3
            r4 = 0
            p561r2.AbstractC63582j.a.m198002a(r1, r2, r4, r0)
            r0 = r3
            r1 = r0
        L11:
            int r2 = r9.f253686d
            if (r0 >= r2) goto L24
            int[] r2 = r9.f253684b
            int r5 = r0 + (-1)
            r5 = r2[r5]
            r2 = r2[r0]
            if (r5 == r2) goto L21
            int r1 = r1 + 1
        L21:
            int r0 = r0 + 1
            goto L11
        L24:
            double[] r0 = new double[r1]
            r2 = 2
            int[] r2 = new int[r2]
            r2[r3] = r3
            r2[r4] = r1
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)
            double[][] r1 = (double[][]) r1
            r2 = r4
            r3 = r2
        L37:
            int r5 = r9.f253686d
            if (r2 >= r5) goto L63
            if (r2 <= 0) goto L48
            int[] r5 = r9.f253684b
            r6 = r5[r2]
            int r7 = r2 + (-1)
            r5 = r5[r7]
            if (r6 != r5) goto L48
            goto L60
        L48:
            int[] r5 = r9.f253684b
            r5 = r5[r2]
            double r5 = (double) r5
            r7 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r5 = r5 * r7
            r0[r3] = r5
            r5 = r1[r3]
            float[] r6 = r9.f253685c
            r6 = r6[r2]
            double r6 = (double) r6
            r5[r4] = r6
            int r3 = r3 + 1
        L60:
            int r2 = r2 + 1
            goto L37
        L63:
            r2.b r10 = p561r2.AbstractC63574b.m197965a(r10, r0, r1)
            r9.f253683a = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p561r2.AbstractC63582j.mo198001d(int):void");
    }

    public String toString() {
        String str = this.f253687e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i14 = 0; i14 < this.f253686d; i14++) {
            str = str + "[" + this.f253684b[i14] + " , " + decimalFormat.format(this.f253685c[i14]) + "] ";
        }
        return str;
    }
}
