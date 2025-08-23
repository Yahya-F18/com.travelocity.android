package cq3;

import com.expedia.bookings.utils.Constants;

/* compiled from: GenericGF.java */
/* renamed from: cq3.a */
/* loaded from: classes11.dex */
public final class C20526a {

    /* renamed from: h */
    public static final C20526a f70492h = new C20526a(4201, 4096, 1);

    /* renamed from: i */
    public static final C20526a f70493i = new C20526a(1033, 1024, 1);

    /* renamed from: j */
    public static final C20526a f70494j;

    /* renamed from: k */
    public static final C20526a f70495k;

    /* renamed from: l */
    public static final C20526a f70496l;

    /* renamed from: m */
    public static final C20526a f70497m;

    /* renamed from: n */
    public static final C20526a f70498n;

    /* renamed from: o */
    public static final C20526a f70499o;

    /* renamed from: a */
    public final int[] f70500a;

    /* renamed from: b */
    public final int[] f70501b;

    /* renamed from: c */
    public final C20527b f70502c;

    /* renamed from: d */
    public final C20527b f70503d;

    /* renamed from: e */
    public final int f70504e;

    /* renamed from: f */
    public final int f70505f;

    /* renamed from: g */
    public final int f70506g;

    static {
        C20526a c20526a = new C20526a(67, 64, 1);
        f70494j = c20526a;
        f70495k = new C20526a(19, 16, 1);
        f70496l = new C20526a(285, 256, 0);
        C20526a c20526a2 = new C20526a(Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE, 256, 1);
        f70497m = c20526a2;
        f70498n = c20526a2;
        f70499o = c20526a;
    }

    public C20526a(int i14, int i15, int i16) {
        this.f70505f = i14;
        this.f70504e = i15;
        this.f70506g = i16;
        this.f70500a = new int[i15];
        this.f70501b = new int[i15];
        int i17 = 1;
        for (int i18 = 0; i18 < i15; i18++) {
            this.f70500a[i18] = i17;
            i17 <<= 1;
            if (i17 >= i15) {
                i17 = (i17 ^ i14) & (i15 - 1);
            }
        }
        for (int i19 = 0; i19 < i15 - 1; i19++) {
            this.f70501b[this.f70500a[i19]] = i19;
        }
        this.f70502c = new C20527b(this, new int[]{0});
        this.f70503d = new C20527b(this, new int[]{1});
    }

    /* renamed from: a */
    public static int m59854a(int i14, int i15) {
        return i14 ^ i15;
    }

    /* renamed from: b */
    public C20527b m59855b(int i14, int i15) {
        if (i14 < 0) {
            throw new IllegalArgumentException();
        }
        if (i15 == 0) {
            return this.f70502c;
        }
        int[] iArr = new int[i14 + 1];
        iArr[0] = i15;
        return new C20527b(this, iArr);
    }

    /* renamed from: c */
    public int m59856c(int i14) {
        return this.f70500a[i14];
    }

    /* renamed from: d */
    public int m59857d() {
        return this.f70506g;
    }

    /* renamed from: e */
    public C20527b m59858e() {
        return this.f70502c;
    }

    /* renamed from: f */
    public int m59859f(int i14) {
        if (i14 != 0) {
            return this.f70500a[(this.f70504e - this.f70501b[i14]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: g */
    public int m59860g(int i14) {
        if (i14 != 0) {
            return this.f70501b[i14];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public int m59861h(int i14, int i15) {
        if (i14 == 0 || i15 == 0) {
            return 0;
        }
        int[] iArr = this.f70500a;
        int[] iArr2 = this.f70501b;
        return iArr[(iArr2[i14] + iArr2[i15]) % (this.f70504e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f70505f) + ',' + this.f70504e + ')';
    }
}
