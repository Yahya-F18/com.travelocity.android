package bq3;

import java.util.Arrays;

/* compiled from: BitMatrix.java */
/* renamed from: bq3.b */
/* loaded from: classes11.dex */
public final class C6900b implements Cloneable {

    /* renamed from: d */
    public final int f36084d;

    /* renamed from: e */
    public final int f36085e;

    /* renamed from: f */
    public final int f36086f;

    /* renamed from: g */
    public final int[] f36087g;

    public C6900b(int i14) {
        this(i14, i14);
    }

    /* renamed from: a */
    public final String m29658a(String str, String str2, String str3) {
        StringBuilder sb4 = new StringBuilder(this.f36085e * (this.f36084d + 1));
        for (int i14 = 0; i14 < this.f36085e; i14++) {
            for (int i15 = 0; i15 < this.f36084d; i15++) {
                sb4.append(m29661e(i15, i14) ? str : str2);
            }
            sb4.append(str3);
        }
        return sb4.toString();
    }

    /* renamed from: c */
    public void m29659c() {
        int length = this.f36087g.length;
        for (int i14 = 0; i14 < length; i14++) {
            this.f36087g[i14] = 0;
        }
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C6900b clone() {
        return new C6900b(this.f36084d, this.f36085e, this.f36086f, (int[]) this.f36087g.clone());
    }

    /* renamed from: e */
    public boolean m29661e(int i14, int i15) {
        return ((this.f36087g[(i15 * this.f36086f) + (i14 / 32)] >>> (i14 & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6900b)) {
            return false;
        }
        C6900b c6900b = (C6900b) obj;
        return this.f36084d == c6900b.f36084d && this.f36085e == c6900b.f36085e && this.f36086f == c6900b.f36086f && Arrays.equals(this.f36087g, c6900b.f36087g);
    }

    /* renamed from: f */
    public int m29662f() {
        return this.f36085e;
    }

    /* renamed from: g */
    public int m29663g() {
        return this.f36084d;
    }

    /* renamed from: h */
    public void m29664h(int i14, int i15) {
        int i16 = (i15 * this.f36086f) + (i14 / 32);
        int[] iArr = this.f36087g;
        iArr[i16] = (1 << (i14 & 31)) | iArr[i16];
    }

    public int hashCode() {
        int i14 = this.f36084d;
        return (((((((i14 * 31) + i14) * 31) + this.f36085e) * 31) + this.f36086f) * 31) + Arrays.hashCode(this.f36087g);
    }

    /* renamed from: i */
    public void m29665i(int i14, int i15, int i16, int i17) {
        if (i15 < 0 || i14 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i17 <= 0 || i16 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i18 = i16 + i14;
        int i19 = i17 + i15;
        if (i19 > this.f36085e || i18 > this.f36084d) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i15 < i19) {
            int i24 = this.f36086f * i15;
            for (int i25 = i14; i25 < i18; i25++) {
                int[] iArr = this.f36087g;
                int i26 = (i25 / 32) + i24;
                iArr[i26] = iArr[i26] | (1 << (i25 & 31));
            }
            i15++;
        }
    }

    /* renamed from: j */
    public String m29666j(String str, String str2) {
        return m29658a(str, str2, "\n");
    }

    public String toString() {
        return m29666j("X ", "  ");
    }

    public C6900b(int i14, int i15) {
        if (i14 <= 0 || i15 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f36084d = i14;
        this.f36085e = i15;
        int i16 = (i14 + 31) / 32;
        this.f36086f = i16;
        this.f36087g = new int[i16 * i15];
    }

    public C6900b(int i14, int i15, int i16, int[] iArr) {
        this.f36084d = i14;
        this.f36085e = i15;
        this.f36086f = i16;
        this.f36087g = iArr;
    }
}
