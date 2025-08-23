package p279h5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p200e5.C24013j;

/* compiled from: NalUnitUtil.java */
/* renamed from: h5.a */
/* loaded from: classes.dex */
public final class C31361a {

    /* renamed from: a */
    public static final byte[] f117454a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final float[] f117455b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c */
    public static final Object f117456c = new Object();

    /* renamed from: d */
    public static int[] f117457d = new int[10];

    /* compiled from: NalUnitUtil.java */
    /* renamed from: h5.a$a */
    public static final class a {

        /* renamed from: a */
        public final int f117458a;

        /* renamed from: b */
        public final boolean f117459b;

        /* renamed from: c */
        public final int f117460c;

        /* renamed from: d */
        public final int f117461d;

        /* renamed from: e */
        public final int f117462e;

        /* renamed from: f */
        public final int f117463f;

        /* renamed from: g */
        public final int f117464g;

        /* renamed from: h */
        public final int[] f117465h;

        /* renamed from: i */
        public final int f117466i;

        /* renamed from: j */
        public final int f117467j;

        /* renamed from: k */
        public final int f117468k;

        /* renamed from: l */
        public final int f117469l;

        /* renamed from: m */
        public final float f117470m;

        /* renamed from: n */
        public final int f117471n;

        /* renamed from: o */
        public final int f117472o;

        /* renamed from: p */
        public final int f117473p;

        public a(int i14, boolean z14, int i15, int i16, int i17, int i18, int i19, int[] iArr, int i24, int i25, int i26, int i27, float f14, int i28, int i29, int i34) {
            this.f117458a = i14;
            this.f117459b = z14;
            this.f117460c = i15;
            this.f117461d = i16;
            this.f117462e = i17;
            this.f117463f = i18;
            this.f117464g = i19;
            this.f117465h = iArr;
            this.f117466i = i24;
            this.f117467j = i25;
            this.f117468k = i26;
            this.f117469l = i27;
            this.f117470m = f14;
            this.f117471n = i28;
            this.f117472o = i29;
            this.f117473p = i34;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* renamed from: h5.a$b */
    public static final class b {

        /* renamed from: a */
        public final int f117474a;

        /* renamed from: b */
        public final int f117475b;

        /* renamed from: c */
        public final boolean f117476c;

        public b(int i14, int i15, boolean z14) {
            this.f117474a = i14;
            this.f117475b = i15;
            this.f117476c = z14;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* renamed from: h5.a$c */
    public static final class c {

        /* renamed from: a */
        public final int f117477a;

        /* renamed from: b */
        public final int f117478b;

        /* renamed from: c */
        public final int f117479c;

        /* renamed from: d */
        public final int f117480d;

        /* renamed from: e */
        public final int f117481e;

        /* renamed from: f */
        public final int f117482f;

        /* renamed from: g */
        public final int f117483g;

        /* renamed from: h */
        public final float f117484h;

        /* renamed from: i */
        public final int f117485i;

        /* renamed from: j */
        public final int f117486j;

        /* renamed from: k */
        public final boolean f117487k;

        /* renamed from: l */
        public final boolean f117488l;

        /* renamed from: m */
        public final int f117489m;

        /* renamed from: n */
        public final int f117490n;

        /* renamed from: o */
        public final int f117491o;

        /* renamed from: p */
        public final boolean f117492p;

        /* renamed from: q */
        public final int f117493q;

        /* renamed from: r */
        public final int f117494r;

        /* renamed from: s */
        public final int f117495s;

        public c(int i14, int i15, int i16, int i17, int i18, int i19, int i24, float f14, int i25, int i26, boolean z14, boolean z15, int i27, int i28, int i29, boolean z16, int i34, int i35, int i36) {
            this.f117477a = i14;
            this.f117478b = i15;
            this.f117479c = i16;
            this.f117480d = i17;
            this.f117481e = i18;
            this.f117482f = i19;
            this.f117483g = i24;
            this.f117484h = f14;
            this.f117485i = i25;
            this.f117486j = i26;
            this.f117487k = z14;
            this.f117488l = z15;
            this.f117489m = i27;
            this.f117490n = i28;
            this.f117491o = i29;
            this.f117492p = z16;
            this.f117493q = i34;
            this.f117494r = i35;
            this.f117495s = i36;
        }
    }

    /* renamed from: a */
    public static void m93433a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: b */
    public static void m93434b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int i16 = i14 + 1;
            if (i16 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i17 = byteBuffer.get(i14) & 255;
            if (i15 == 3) {
                if (i17 == 1 && (byteBuffer.get(i16) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i14 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i17 == 0) {
                i15++;
            }
            if (i17 != 0) {
                i15 = 0;
            }
            i14 = i16;
        }
    }

    /* renamed from: c */
    public static int m93435c(byte[] bArr, int i14, int i15, boolean[] zArr) {
        int i16 = i15 - i14;
        C4176a.m19076g(i16 >= 0);
        if (i16 == 0) {
            return i15;
        }
        if (zArr[0]) {
            m93433a(zArr);
            return i14 - 3;
        }
        if (i16 > 1 && zArr[1] && bArr[i14] == 1) {
            m93433a(zArr);
            return i14 - 2;
        }
        if (i16 > 2 && zArr[2] && bArr[i14] == 0 && bArr[i14 + 1] == 1) {
            m93433a(zArr);
            return i14 - 1;
        }
        int i17 = i15 - 1;
        int i18 = i14 + 2;
        while (i18 < i17) {
            byte b14 = bArr[i18];
            if ((b14 & 254) == 0) {
                int i19 = i18 - 2;
                if (bArr[i19] == 0 && bArr[i18 - 1] == 0 && b14 == 1) {
                    m93433a(zArr);
                    return i19;
                }
                i18 -= 2;
            }
            i18 += 3;
        }
        zArr[0] = i16 <= 2 ? !(i16 != 2 ? !(zArr[1] && bArr[i17] == 1) : !(zArr[2] && bArr[i15 + (-2)] == 0 && bArr[i17] == 1)) : bArr[i15 + (-3)] == 0 && bArr[i15 + (-2)] == 0 && bArr[i17] == 1;
        zArr[1] = i16 <= 1 ? zArr[2] && bArr[i17] == 0 : bArr[i15 + (-2)] == 0 && bArr[i17] == 0;
        zArr[2] = bArr[i17] == 0;
        return i15;
    }

    /* renamed from: d */
    public static int m93436d(byte[] bArr, int i14, int i15) {
        while (i14 < i15 - 2) {
            if (bArr[i14] == 0 && bArr[i14 + 1] == 0 && bArr[i14 + 2] == 3) {
                return i14;
            }
            i14++;
        }
        return i15;
    }

    /* renamed from: e */
    public static int m93437e(byte[] bArr, int i14) {
        return (bArr[i14 + 3] & 126) >> 1;
    }

    /* renamed from: f */
    public static int m93438f(byte[] bArr, int i14) {
        return bArr[i14 + 3] & 31;
    }

    /* renamed from: g */
    public static boolean m93439g(String str, byte b14) {
        return ("video/avc".equals(str) && (b14 & 31) == 6) || ("video/hevc".equals(str) && ((b14 & 126) >> 1) == 39);
    }

    /* renamed from: h */
    public static a m93440h(byte[] bArr, int i14, int i15) {
        return m93441i(bArr, i14 + 2, i15);
    }

    /* renamed from: i */
    public static a m93441i(byte[] bArr, int i14, int i15) {
        int i16;
        int i17;
        int i18;
        int i19;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        C31362b c31362b = new C31362b(bArr, i14, i15);
        c31362b.m93461l(4);
        int iM93454e = c31362b.m93454e(3);
        c31362b.m93460k();
        int iM93454e2 = c31362b.m93454e(2);
        boolean zM93453d = c31362b.m93453d();
        int iM93454e3 = c31362b.m93454e(5);
        int i29 = 0;
        for (int i34 = 0; i34 < 32; i34++) {
            if (c31362b.m93453d()) {
                i29 |= 1 << i34;
            }
        }
        int[] iArr = new int[6];
        for (int i35 = 0; i35 < 6; i35++) {
            iArr[i35] = c31362b.m93454e(8);
        }
        int iM93454e4 = c31362b.m93454e(8);
        int i36 = 0;
        for (int i37 = 0; i37 < iM93454e; i37++) {
            if (c31362b.m93453d()) {
                i36 += 89;
            }
            if (c31362b.m93453d()) {
                i36 += 8;
            }
        }
        c31362b.m93461l(i36);
        if (iM93454e > 0) {
            c31362b.m93461l((8 - iM93454e) * 2);
        }
        int iM93457h = c31362b.m93457h();
        int iM93457h2 = c31362b.m93457h();
        if (iM93457h2 == 3) {
            c31362b.m93460k();
        }
        int iM93457h3 = c31362b.m93457h();
        int iM93457h4 = c31362b.m93457h();
        if (c31362b.m93453d()) {
            int iM93457h5 = c31362b.m93457h();
            int iM93457h6 = c31362b.m93457h();
            int iM93457h7 = c31362b.m93457h();
            int iM93457h8 = c31362b.m93457h();
            iM93457h3 -= ((iM93457h2 == 1 || iM93457h2 == 2) ? 2 : 1) * (iM93457h5 + iM93457h6);
            iM93457h4 -= (iM93457h2 == 1 ? 2 : 1) * (iM93457h7 + iM93457h8);
        }
        int iM93457h9 = c31362b.m93457h();
        int iM93457h10 = c31362b.m93457h();
        int iM93457h11 = c31362b.m93457h();
        for (int i38 = c31362b.m93453d() ? 0 : iM93454e; i38 <= iM93454e; i38++) {
            c31362b.m93457h();
            c31362b.m93457h();
            c31362b.m93457h();
        }
        c31362b.m93457h();
        c31362b.m93457h();
        c31362b.m93457h();
        c31362b.m93457h();
        c31362b.m93457h();
        c31362b.m93457h();
        if (c31362b.m93453d() && c31362b.m93453d()) {
            m93446n(c31362b);
        }
        c31362b.m93461l(2);
        if (c31362b.m93453d()) {
            c31362b.m93461l(8);
            c31362b.m93457h();
            c31362b.m93457h();
            c31362b.m93460k();
        }
        m93448p(c31362b);
        if (c31362b.m93453d()) {
            int iM93457h12 = c31362b.m93457h();
            for (int i39 = 0; i39 < iM93457h12; i39++) {
                c31362b.m93461l(iM93457h11 + 5);
            }
        }
        c31362b.m93461l(2);
        float f14 = 1.0f;
        if (c31362b.m93453d()) {
            if (c31362b.m93453d()) {
                int iM93454e5 = c31362b.m93454e(8);
                if (iM93454e5 == 255) {
                    int iM93454e6 = c31362b.m93454e(16);
                    int iM93454e7 = c31362b.m93454e(16);
                    if (iM93454e6 != 0 && iM93454e7 != 0) {
                        f14 = iM93454e6 / iM93454e7;
                    }
                } else {
                    float[] fArr = f117455b;
                    if (iM93454e5 < fArr.length) {
                        f14 = fArr[iM93454e5];
                    } else {
                        C4203p.m19342h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM93454e5);
                    }
                }
            }
            if (c31362b.m93453d()) {
                c31362b.m93460k();
            }
            if (c31362b.m93453d()) {
                c31362b.m93461l(3);
                i28 = c31362b.m93453d() ? 1 : 2;
                if (c31362b.m93453d()) {
                    int iM93454e8 = c31362b.m93454e(8);
                    int iM93454e9 = c31362b.m93454e(8);
                    c31362b.m93461l(8);
                    int iM70651j = C24013j.m70651j(iM93454e8);
                    int iM70652k = C24013j.m70652k(iM93454e9);
                    i27 = iM70651j;
                    i26 = iM70652k;
                } else {
                    i26 = -1;
                    i27 = -1;
                }
            } else {
                i26 = -1;
                i27 = -1;
                i28 = -1;
            }
            if (c31362b.m93453d()) {
                c31362b.m93457h();
                c31362b.m93457h();
            }
            c31362b.m93460k();
            if (c31362b.m93453d()) {
                iM93457h4 *= 2;
            }
            i25 = i26;
            i19 = i27;
            i24 = i28;
            i16 = iM93457h;
            i17 = iM93457h3;
            i18 = iM93457h4;
        } else {
            i16 = iM93457h;
            i17 = iM93457h3;
            i18 = iM93457h4;
            i19 = -1;
            i24 = -1;
            i25 = -1;
        }
        return new a(iM93454e2, zM93453d, iM93454e3, i29, iM93457h2, iM93457h9, iM93457h10, iArr, iM93454e4, i16, i17, i18, f14, i19, i24, i25);
    }

    /* renamed from: j */
    public static b m93442j(byte[] bArr, int i14, int i15) {
        return m93443k(bArr, i14 + 1, i15);
    }

    /* renamed from: k */
    public static b m93443k(byte[] bArr, int i14, int i15) {
        C31362b c31362b = new C31362b(bArr, i14, i15);
        int iM93457h = c31362b.m93457h();
        int iM93457h2 = c31362b.m93457h();
        c31362b.m93460k();
        return new b(iM93457h, iM93457h2, c31362b.m93453d());
    }

    /* renamed from: l */
    public static c m93444l(byte[] bArr, int i14, int i15) {
        return m93445m(bArr, i14 + 1, i15);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a8  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p279h5.C31361a.c m93445m(byte[] r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p279h5.C31361a.m93445m(byte[], int, int):h5.a$c");
    }

    /* renamed from: n */
    public static void m93446n(C31362b c31362b) {
        for (int i14 = 0; i14 < 4; i14++) {
            int i15 = 0;
            while (i15 < 6) {
                int i16 = 1;
                if (c31362b.m93453d()) {
                    int iMin = Math.min(64, 1 << ((i14 << 1) + 4));
                    if (i14 > 1) {
                        c31362b.m93456g();
                    }
                    for (int i17 = 0; i17 < iMin; i17++) {
                        c31362b.m93456g();
                    }
                } else {
                    c31362b.m93457h();
                }
                if (i14 == 3) {
                    i16 = 3;
                }
                i15 += i16;
            }
        }
    }

    /* renamed from: o */
    public static void m93447o(C31362b c31362b, int i14) {
        int iM93456g = 8;
        int i15 = 8;
        for (int i16 = 0; i16 < i14; i16++) {
            if (iM93456g != 0) {
                iM93456g = ((c31362b.m93456g() + i15) + 256) % 256;
            }
            if (iM93456g != 0) {
                i15 = iM93456g;
            }
        }
    }

    /* renamed from: p */
    public static void m93448p(C31362b c31362b) {
        int iM93457h = c31362b.m93457h();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < iM93457h; i16++) {
            if (i16 == 0 || !c31362b.m93453d()) {
                int iM93457h2 = c31362b.m93457h();
                int iM93457h3 = c31362b.m93457h();
                int[] iArr2 = new int[iM93457h2];
                int i17 = 0;
                while (i17 < iM93457h2) {
                    iArr2[i17] = (i17 > 0 ? iArr2[i17 - 1] : 0) - (c31362b.m93457h() + 1);
                    c31362b.m93460k();
                    i17++;
                }
                int[] iArr3 = new int[iM93457h3];
                int i18 = 0;
                while (i18 < iM93457h3) {
                    iArr3[i18] = (i18 > 0 ? iArr3[i18 - 1] : 0) + c31362b.m93457h() + 1;
                    c31362b.m93460k();
                    i18++;
                }
                i14 = iM93457h2;
                iArr = iArr2;
                i15 = iM93457h3;
                iArrCopyOf = iArr3;
            } else {
                int i19 = i14 + i15;
                int iM93457h4 = (1 - ((c31362b.m93453d() ? 1 : 0) * 2)) * (c31362b.m93457h() + 1);
                int i24 = i19 + 1;
                boolean[] zArr = new boolean[i24];
                for (int i25 = 0; i25 <= i19; i25++) {
                    if (c31362b.m93453d()) {
                        zArr[i25] = true;
                    } else {
                        zArr[i25] = c31362b.m93453d();
                    }
                }
                int[] iArr4 = new int[i24];
                int[] iArr5 = new int[i24];
                int i26 = 0;
                for (int i27 = i15 - 1; i27 >= 0; i27--) {
                    int i28 = iArrCopyOf[i27] + iM93457h4;
                    if (i28 < 0 && zArr[i14 + i27]) {
                        iArr4[i26] = i28;
                        i26++;
                    }
                }
                if (iM93457h4 < 0 && zArr[i19]) {
                    iArr4[i26] = iM93457h4;
                    i26++;
                }
                for (int i29 = 0; i29 < i14; i29++) {
                    int i34 = iArr[i29] + iM93457h4;
                    if (i34 < 0 && zArr[i29]) {
                        iArr4[i26] = i34;
                        i26++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i26);
                int i35 = 0;
                for (int i36 = i14 - 1; i36 >= 0; i36--) {
                    int i37 = iArr[i36] + iM93457h4;
                    if (i37 > 0 && zArr[i36]) {
                        iArr5[i35] = i37;
                        i35++;
                    }
                }
                if (iM93457h4 > 0 && zArr[i19]) {
                    iArr5[i35] = iM93457h4;
                    i35++;
                }
                for (int i38 = 0; i38 < i15; i38++) {
                    int i39 = iArrCopyOf[i38] + iM93457h4;
                    if (i39 > 0 && zArr[i14 + i38]) {
                        iArr5[i35] = i39;
                        i35++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i35);
                iArr = iArrCopyOf2;
                i14 = i26;
                i15 = i35;
            }
        }
    }

    /* renamed from: q */
    public static int m93449q(byte[] bArr, int i14) {
        int i15;
        synchronized (f117456c) {
            int iM93436d = 0;
            int i16 = 0;
            while (iM93436d < i14) {
                try {
                    iM93436d = m93436d(bArr, iM93436d, i14);
                    if (iM93436d < i14) {
                        int[] iArr = f117457d;
                        if (iArr.length <= i16) {
                            f117457d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f117457d[i16] = iM93436d;
                        iM93436d += 3;
                        i16++;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            i15 = i14 - i16;
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 0; i19 < i16; i19++) {
                int i24 = f117457d[i19] - i18;
                System.arraycopy(bArr, i18, bArr, i17, i24);
                int i25 = i17 + i24;
                int i26 = i25 + 1;
                bArr[i25] = 0;
                i17 = i25 + 2;
                bArr[i26] = 0;
                i18 += i24 + 3;
            }
            System.arraycopy(bArr, i18, bArr, i17, i15 - i17);
        }
        return i15;
    }
}
