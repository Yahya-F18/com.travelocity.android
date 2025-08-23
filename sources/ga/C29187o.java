package ga;

import android.graphics.Color;
import java.util.Arrays;
import java.util.List;
import p174da.C21392d;
import p315ia.C33938b;
import p315ia.C33943g;

/* compiled from: GradientColorParser.java */
/* renamed from: ga.o */
/* loaded from: classes12.dex */
public class C29187o implements InterfaceC29186n0<C21392d> {

    /* renamed from: a */
    public int f108327a;

    public C29187o(int i14) {
        this.f108327a = i14;
    }

    /* renamed from: e */
    public static float[] m86866e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            float f14 = i15 < fArr.length ? fArr[i15] : Float.NaN;
            float f15 = i16 < fArr2.length ? fArr2[i16] : Float.NaN;
            if (Float.isNaN(f15) || f14 < f15) {
                fArr3[i17] = f14;
                i15++;
            } else if (Float.isNaN(f14) || f15 < f14) {
                fArr3[i17] = f15;
                i16++;
            } else {
                fArr3[i17] = f14;
                i15++;
                i16++;
                i14++;
            }
        }
        return i14 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i14);
    }

    /* renamed from: b */
    public final C21392d m86867b(C21392d c21392d, List<Float> list) {
        int i14 = this.f108327a * 4;
        if (list.size() <= i14) {
            return c21392d;
        }
        float[] fArrM62784d = c21392d.m62784d();
        int[] iArrM62783c = c21392d.m62783c();
        int size = (list.size() - i14) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i15 = 0;
        while (i14 < list.size()) {
            if (i14 % 2 == 0) {
                fArr[i15] = list.get(i14).floatValue();
            } else {
                fArr2[i15] = list.get(i14).floatValue();
                i15++;
            }
            i14++;
        }
        float[] fArrM86866e = m86866e(c21392d.m62784d(), fArr);
        int length = fArrM86866e.length;
        int[] iArr = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            float f14 = fArrM86866e[i16];
            int iBinarySearch = Arrays.binarySearch(fArrM62784d, f14);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f14);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i16] = m86868c(f14, fArr2[iBinarySearch2], fArrM62784d, iArrM62783c);
            } else {
                iArr[i16] = m86869d(f14, iArrM62783c[iBinarySearch], fArr, fArr2);
            }
        }
        return new C21392d(fArrM86866e, iArr);
    }

    /* renamed from: c */
    public int m86868c(float f14, float f15, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f14 == fArr[0]) {
            return iArr[0];
        }
        for (int i14 = 1; i14 < fArr.length; i14++) {
            float f16 = fArr[i14];
            if (f16 >= f14 || i14 == fArr.length - 1) {
                int i15 = i14 - 1;
                float f17 = fArr[i15];
                float f18 = (f14 - f17) / (f16 - f17);
                int i16 = iArr[i14];
                int i17 = iArr[i15];
                return Color.argb((int) (f15 * 255.0f), C33938b.m100962c(f18, Color.red(i17), Color.red(i16)), C33938b.m100962c(f18, Color.green(i17), Color.green(i16)), C33938b.m100962c(f18, Color.blue(i17), Color.blue(i16)));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* renamed from: d */
    public final int m86869d(float f14, int i14, float[] fArr, float[] fArr2) {
        float fM101001i;
        if (fArr2.length < 2 || f14 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i14), Color.green(i14), Color.blue(i14));
        }
        for (int i15 = 1; i15 < fArr.length; i15++) {
            float f15 = fArr[i15];
            if (f15 >= f14 || i15 == fArr.length - 1) {
                if (f15 <= f14) {
                    fM101001i = fArr2[i15];
                } else {
                    int i16 = i15 - 1;
                    float f16 = fArr[i16];
                    fM101001i = C33943g.m101001i(fArr2[i16], fArr2[i15], (f14 - f16) / (f15 - f16));
                }
                return Color.argb((int) (fM101001i * 255.0f), Color.red(i14), Color.green(i14), Color.blue(i14));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    @Override // ga.InterfaceC29186n0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p174da.C21392d mo86816a(p284ha.AbstractC31649c r18, float r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.C29187o.mo86816a(ha.c, float):da.d");
    }
}
