package ca;

import java.util.Arrays;
import java.util.List;
import p174da.C21392d;
import p341ja.C36308a;
import p769y9.AbstractC85093a;
import p769y9.C85097e;

/* compiled from: AnimatableGradientColorValue.java */
/* renamed from: ca.c */
/* loaded from: classes12.dex */
public class C7782c extends AbstractC7793n<C21392d, C21392d> {
    public C7782c(List<C36308a<C21392d>> list) {
        super(m32151b(list));
    }

    /* renamed from: a */
    public static C36308a<C21392d> m32150a(C36308a<C21392d> c36308a) {
        C21392d c21392d = c36308a.f139356b;
        C21392d c21392d2 = c36308a.f139357c;
        if (c21392d == null || c21392d2 == null || c21392d.m62784d().length == c21392d2.m62784d().length) {
            return c36308a;
        }
        float[] fArrM32152c = m32152c(c21392d.m62784d(), c21392d2.m62784d());
        return c36308a.m108585b(c21392d.m62781a(fArrM32152c), c21392d2.m62781a(fArrM32152c));
    }

    /* renamed from: b */
    public static List<C36308a<C21392d>> m32151b(List<C36308a<C21392d>> list) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.set(i14, m32150a(list.get(i14)));
        }
        return list;
    }

    /* renamed from: c */
    public static float[] m32152c(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f14 = Float.NaN;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            float f15 = fArr3[i15];
            if (f15 != f14) {
                fArr3[i14] = f15;
                i14++;
                f14 = fArr3[i15];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i14);
    }

    @Override // ca.AbstractC7793n, ca.InterfaceC7792m
    /* renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo32147h() {
        return super.mo32147h();
    }

    @Override // ca.InterfaceC7792m
    /* renamed from: i */
    public AbstractC85093a<C21392d, C21392d> mo32148i() {
        return new C85097e(this.f39953a);
    }

    @Override // ca.AbstractC7793n, ca.InterfaceC7792m
    /* renamed from: j */
    public /* bridge */ /* synthetic */ List mo32149j() {
        return super.mo32149j();
    }

    @Override // ca.AbstractC7793n
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
