package p561r2;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* compiled from: TimeCycleSplineSet.java */
/* renamed from: r2.l */
/* loaded from: classes.dex */
public abstract class AbstractC63584l {

    /* renamed from: k */
    public static float f253689k = 6.2831855f;

    /* renamed from: a */
    public AbstractC63574b f253690a;

    /* renamed from: e */
    public int f253694e;

    /* renamed from: f */
    public String f253695f;

    /* renamed from: i */
    public long f253698i;

    /* renamed from: b */
    public int f253691b = 0;

    /* renamed from: c */
    public int[] f253692c = new int[10];

    /* renamed from: d */
    public float[][] f253693d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* renamed from: g */
    public float[] f253696g = new float[3];

    /* renamed from: h */
    public boolean f253697h = false;

    /* renamed from: j */
    public float f253699j = Float.NaN;

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: r2.l$a */
    public static class a {
        /* renamed from: a */
        public static void m198011a(int[] iArr, float[][] fArr, int i14, int i15) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i15;
            iArr2[1] = i14;
            int i16 = 2;
            while (i16 > 0) {
                int i17 = iArr2[i16 - 1];
                int i18 = i16 - 2;
                int i19 = iArr2[i18];
                if (i17 < i19) {
                    int iM198012b = m198012b(iArr, fArr, i17, i19);
                    iArr2[i18] = iM198012b - 1;
                    iArr2[i16 - 1] = i17;
                    int i24 = i16 + 1;
                    iArr2[i16] = i19;
                    i16 += 2;
                    iArr2[i24] = iM198012b + 1;
                } else {
                    i16 = i18;
                }
            }
        }

        /* renamed from: b */
        public static int m198012b(int[] iArr, float[][] fArr, int i14, int i15) {
            int i16 = iArr[i15];
            int i17 = i14;
            while (i14 < i15) {
                if (iArr[i14] <= i16) {
                    m198013c(iArr, fArr, i17, i14);
                    i17++;
                }
                i14++;
            }
            m198013c(iArr, fArr, i17, i15);
            return i17;
        }

        /* renamed from: c */
        public static void m198013c(int[] iArr, float[][] fArr, int i14, int i15) {
            int i16 = iArr[i14];
            iArr[i14] = iArr[i15];
            iArr[i15] = i16;
            float[] fArr2 = fArr[i14];
            fArr[i14] = fArr[i15];
            fArr[i15] = fArr2;
        }
    }

    /* renamed from: a */
    public float m198006a(float f14) {
        switch (this.f253691b) {
            case 1:
                return Math.signum(f14 * f253689k);
            case 2:
                return 1.0f - Math.abs(f14);
            case 3:
                return (((f14 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                return 1.0f - (((f14 * 2.0f) + 1.0f) % 2.0f);
            case 5:
                return (float) Math.cos(f14 * f253689k);
            case 6:
                float fAbs = 1.0f - Math.abs(((f14 * 4.0f) % 4.0f) - 2.0f);
                return 1.0f - (fAbs * fAbs);
            default:
                return (float) Math.sin(f14 * f253689k);
        }
    }

    /* renamed from: b */
    public void mo198007b(int i14, float f14, float f15, int i15, float f16) {
        int[] iArr = this.f253692c;
        int i16 = this.f253694e;
        iArr[i16] = i14;
        float[] fArr = this.f253693d[i16];
        fArr[0] = f14;
        fArr[1] = f15;
        fArr[2] = f16;
        this.f253691b = Math.max(this.f253691b, i15);
        this.f253694e++;
    }

    /* renamed from: c */
    public void m198008c(long j14) {
        this.f253698i = j14;
    }

    /* renamed from: d */
    public void m198009d(String str) {
        this.f253695f = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo198010e(int r12) {
        /*
            r11 = this;
            int r0 = r11.f253694e
            if (r0 != 0) goto L1d
            java.io.PrintStream r12 = java.lang.System.err
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error no points added to "
            r0.append(r1)
            java.lang.String r11 = r11.f253695f
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r12.println(r11)
            return
        L1d:
            int[] r1 = r11.f253692c
            float[][] r2 = r11.f253693d
            r3 = 1
            int r0 = r0 - r3
            r4 = 0
            p561r2.AbstractC63584l.a.m198011a(r1, r2, r4, r0)
            r0 = r3
            r1 = r4
        L29:
            int[] r2 = r11.f253692c
            int r5 = r2.length
            if (r0 >= r5) goto L3b
            r5 = r2[r0]
            int r6 = r0 + (-1)
            r2 = r2[r6]
            if (r5 == r2) goto L38
            int r1 = r1 + 1
        L38:
            int r0 = r0 + 1
            goto L29
        L3b:
            if (r1 != 0) goto L3e
            r1 = r3
        L3e:
            double[] r0 = new double[r1]
            r2 = 2
            int[] r5 = new int[r2]
            r6 = 3
            r5[r3] = r6
            r5[r4] = r1
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r5)
            double[][] r1 = (double[][]) r1
            r5 = r4
            r6 = r5
        L52:
            int r7 = r11.f253694e
            if (r5 >= r7) goto L8a
            if (r5 <= 0) goto L63
            int[] r7 = r11.f253692c
            r8 = r7[r5]
            int r9 = r5 + (-1)
            r7 = r7[r9]
            if (r8 != r7) goto L63
            goto L87
        L63:
            int[] r7 = r11.f253692c
            r7 = r7[r5]
            double r7 = (double) r7
            r9 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r7 = r7 * r9
            r0[r6] = r7
            r7 = r1[r6]
            float[][] r8 = r11.f253693d
            r8 = r8[r5]
            r9 = r8[r4]
            double r9 = (double) r9
            r7[r4] = r9
            r9 = r8[r3]
            double r9 = (double) r9
            r7[r3] = r9
            r8 = r8[r2]
            double r8 = (double) r8
            r7[r2] = r8
            int r6 = r6 + 1
        L87:
            int r5 = r5 + 1
            goto L52
        L8a:
            r2.b r12 = p561r2.AbstractC63574b.m197965a(r12, r0, r1)
            r11.f253690a = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p561r2.AbstractC63584l.mo198010e(int):void");
    }

    public String toString() {
        String str = this.f253695f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i14 = 0; i14 < this.f253694e; i14++) {
            str = str + "[" + this.f253692c[i14] + " , " + decimalFormat.format(this.f253693d[i14]) + "] ";
        }
        return str;
    }
}
