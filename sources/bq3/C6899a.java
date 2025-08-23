package bq3;

import java.util.Arrays;

/* compiled from: BitArray.java */
/* renamed from: bq3.a */
/* loaded from: classes11.dex */
public final class C6899a implements Cloneable {

    /* renamed from: d */
    public int[] f36082d;

    /* renamed from: e */
    public int f36083e;

    public C6899a() {
        this.f36083e = 0;
        this.f36082d = new int[1];
    }

    /* renamed from: j */
    public static int[] m29647j(int i14) {
        return new int[(i14 + 31) / 32];
    }

    /* renamed from: a */
    public void m29648a(boolean z14) {
        m29652f(this.f36083e + 1);
        if (z14) {
            int[] iArr = this.f36082d;
            int i14 = this.f36083e;
            int i15 = i14 / 32;
            iArr[i15] = (1 << (i14 & 31)) | iArr[i15];
        }
        this.f36083e++;
    }

    /* renamed from: c */
    public void m29649c(C6899a c6899a) {
        int i14 = c6899a.f36083e;
        m29652f(this.f36083e + i14);
        for (int i15 = 0; i15 < i14; i15++) {
            m29648a(c6899a.m29653g(i15));
        }
    }

    /* renamed from: d */
    public void m29650d(int i14, int i15) {
        if (i15 < 0 || i15 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m29652f(this.f36083e + i15);
        while (i15 > 0) {
            boolean z14 = true;
            if (((i14 >> (i15 - 1)) & 1) != 1) {
                z14 = false;
            }
            m29648a(z14);
            i15--;
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C6899a clone() {
        return new C6899a((int[]) this.f36082d.clone(), this.f36083e);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6899a)) {
            return false;
        }
        C6899a c6899a = (C6899a) obj;
        return this.f36083e == c6899a.f36083e && Arrays.equals(this.f36082d, c6899a.f36082d);
    }

    /* renamed from: f */
    public final void m29652f(int i14) {
        if (i14 > (this.f36082d.length << 5)) {
            int[] iArrM29647j = m29647j(i14);
            int[] iArr = this.f36082d;
            System.arraycopy(iArr, 0, iArrM29647j, 0, iArr.length);
            this.f36082d = iArrM29647j;
        }
    }

    /* renamed from: g */
    public boolean m29653g(int i14) {
        return (this.f36082d[i14 / 32] & (1 << (i14 & 31))) != 0;
    }

    /* renamed from: h */
    public int m29654h() {
        return this.f36083e;
    }

    public int hashCode() {
        return (this.f36083e * 31) + Arrays.hashCode(this.f36082d);
    }

    /* renamed from: i */
    public int m29655i() {
        return (this.f36083e + 7) / 8;
    }

    /* renamed from: k */
    public void m29656k(int i14, byte[] bArr, int i15, int i16) {
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = 0;
            for (int i19 = 0; i19 < 8; i19++) {
                if (m29653g(i14)) {
                    i18 |= 1 << (7 - i19);
                }
                i14++;
            }
            bArr[i15 + i17] = (byte) i18;
        }
    }

    /* renamed from: l */
    public void m29657l(C6899a c6899a) {
        if (this.f36083e != c6899a.f36083e) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i14 = 0;
        while (true) {
            int[] iArr = this.f36082d;
            if (i14 >= iArr.length) {
                return;
            }
            iArr[i14] = iArr[i14] ^ c6899a.f36082d[i14];
            i14++;
        }
    }

    public String toString() {
        int i14 = this.f36083e;
        StringBuilder sb4 = new StringBuilder(i14 + (i14 / 8) + 1);
        for (int i15 = 0; i15 < this.f36083e; i15++) {
            if ((i15 & 7) == 0) {
                sb4.append(' ');
            }
            sb4.append(m29653g(i15) ? 'X' : '.');
        }
        return sb4.toString();
    }

    public C6899a(int[] iArr, int i14) {
        this.f36082d = iArr;
        this.f36083e = i14;
    }
}
