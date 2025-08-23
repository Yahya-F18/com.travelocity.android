package cq3;

import java.util.ArrayList;
import java.util.List;

/* compiled from: ReedSolomonEncoder.java */
/* renamed from: cq3.c */
/* loaded from: classes11.dex */
public final class C20528c {

    /* renamed from: a */
    public final C20526a f70509a;

    /* renamed from: b */
    public final List<C20527b> f70510b;

    public C20528c(C20526a c20526a) {
        this.f70509a = c20526a;
        ArrayList arrayList = new ArrayList();
        this.f70510b = arrayList;
        arrayList.add(new C20527b(c20526a, new int[]{1}));
    }

    /* renamed from: a */
    public final C20527b m59870a(int i14) {
        if (i14 >= this.f70510b.size()) {
            List<C20527b> list = this.f70510b;
            C20527b c20527bM59868g = list.get(list.size() - 1);
            for (int size = this.f70510b.size(); size <= i14; size++) {
                C20526a c20526a = this.f70509a;
                c20527bM59868g = c20527bM59868g.m59868g(new C20527b(c20526a, new int[]{1, c20526a.m59856c((size - 1) + c20526a.m59857d())}));
                this.f70510b.add(c20527bM59868g);
            }
        }
        return this.f70510b.get(i14);
    }

    /* renamed from: b */
    public void m59871b(int[] iArr, int i14) {
        if (i14 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i14;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        C20527b c20527bM59870a = m59870a(i14);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM59865d = new C20527b(this.f70509a, iArr2).m59869h(i14, 1).m59863b(c20527bM59870a)[1].m59865d();
        int length2 = i14 - iArrM59865d.length;
        for (int i15 = 0; i15 < length2; i15++) {
            iArr[length + i15] = 0;
        }
        System.arraycopy(iArrM59865d, 0, iArr, length + length2, iArrM59865d.length);
    }
}
