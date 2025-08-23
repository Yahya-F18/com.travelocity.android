package cq3;

/* compiled from: GenericGFPoly.java */
/* renamed from: cq3.b */
/* loaded from: classes11.dex */
public final class C20527b {

    /* renamed from: a */
    public final C20526a f70507a;

    /* renamed from: b */
    public final int[] f70508b;

    public C20527b(C20526a c20526a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f70507a = c20526a;
        int length = iArr.length;
        int i14 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f70508b = iArr;
            return;
        }
        while (i14 < length && iArr[i14] == 0) {
            i14++;
        }
        if (i14 == length) {
            this.f70508b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i14];
        this.f70508b = iArr2;
        System.arraycopy(iArr, i14, iArr2, 0, iArr2.length);
    }

    /* renamed from: a */
    public C20527b m59862a(C20527b c20527b) {
        if (!this.f70507a.equals(c20527b.f70507a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m59867f()) {
            return c20527b;
        }
        if (c20527b.m59867f()) {
            return this;
        }
        int[] iArr = this.f70508b;
        int[] iArr2 = c20527b.f70508b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i14 = length; i14 < iArr.length; i14++) {
            iArr3[i14] = C20526a.m59854a(iArr2[i14 - length], iArr[i14]);
        }
        return new C20527b(this.f70507a, iArr3);
    }

    /* renamed from: b */
    public C20527b[] m59863b(C20527b c20527b) {
        if (!this.f70507a.equals(c20527b.f70507a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c20527b.m59867f()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        C20527b c20527bM59858e = this.f70507a.m59858e();
        int iM59859f = this.f70507a.m59859f(c20527b.m59864c(c20527b.m59866e()));
        C20527b c20527bM59862a = this;
        while (c20527bM59862a.m59866e() >= c20527b.m59866e() && !c20527bM59862a.m59867f()) {
            int iM59866e = c20527bM59862a.m59866e() - c20527b.m59866e();
            int iM59861h = this.f70507a.m59861h(c20527bM59862a.m59864c(c20527bM59862a.m59866e()), iM59859f);
            C20527b c20527bM59869h = c20527b.m59869h(iM59866e, iM59861h);
            c20527bM59858e = c20527bM59858e.m59862a(this.f70507a.m59855b(iM59866e, iM59861h));
            c20527bM59862a = c20527bM59862a.m59862a(c20527bM59869h);
        }
        return new C20527b[]{c20527bM59858e, c20527bM59862a};
    }

    /* renamed from: c */
    public int m59864c(int i14) {
        return this.f70508b[(r1.length - 1) - i14];
    }

    /* renamed from: d */
    public int[] m59865d() {
        return this.f70508b;
    }

    /* renamed from: e */
    public int m59866e() {
        return this.f70508b.length - 1;
    }

    /* renamed from: f */
    public boolean m59867f() {
        return this.f70508b[0] == 0;
    }

    /* renamed from: g */
    public C20527b m59868g(C20527b c20527b) {
        if (!this.f70507a.equals(c20527b.f70507a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m59867f() || c20527b.m59867f()) {
            return this.f70507a.m59858e();
        }
        int[] iArr = this.f70508b;
        int length = iArr.length;
        int[] iArr2 = c20527b.f70508b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = iArr[i14];
            for (int i16 = 0; i16 < length2; i16++) {
                int i17 = i14 + i16;
                iArr3[i17] = C20526a.m59854a(iArr3[i17], this.f70507a.m59861h(i15, iArr2[i16]));
            }
        }
        return new C20527b(this.f70507a, iArr3);
    }

    /* renamed from: h */
    public C20527b m59869h(int i14, int i15) {
        if (i14 < 0) {
            throw new IllegalArgumentException();
        }
        if (i15 == 0) {
            return this.f70507a.m59858e();
        }
        int length = this.f70508b.length;
        int[] iArr = new int[i14 + length];
        for (int i16 = 0; i16 < length; i16++) {
            iArr[i16] = this.f70507a.m59861h(this.f70508b[i16], i15);
        }
        return new C20527b(this.f70507a, iArr);
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder(m59866e() * 8);
        for (int iM59866e = m59866e(); iM59866e >= 0; iM59866e--) {
            int iM59864c = m59864c(iM59866e);
            if (iM59864c != 0) {
                if (iM59864c < 0) {
                    sb4.append(" - ");
                    iM59864c = -iM59864c;
                } else if (sb4.length() > 0) {
                    sb4.append(" + ");
                }
                if (iM59866e == 0 || iM59864c != 1) {
                    int iM59860g = this.f70507a.m59860g(iM59864c);
                    if (iM59860g == 0) {
                        sb4.append('1');
                    } else if (iM59860g == 1) {
                        sb4.append('a');
                    } else {
                        sb4.append("a^");
                        sb4.append(iM59860g);
                    }
                }
                if (iM59866e != 0) {
                    if (iM59866e == 1) {
                        sb4.append('x');
                    } else {
                        sb4.append("x^");
                        sb4.append(iM59866e);
                    }
                }
            }
        }
        return sb4.toString();
    }
}
