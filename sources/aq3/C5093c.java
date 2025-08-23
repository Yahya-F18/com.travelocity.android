package aq3;

import bq3.C6899a;
import bq3.C6900b;
import cq3.C20526a;
import cq3.C20528c;

/* compiled from: Encoder.java */
/* renamed from: aq3.c */
/* loaded from: classes11.dex */
public final class C5093c {

    /* renamed from: a */
    public static final int[] f27633a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: a */
    public static int[] m24052a(C6899a c6899a, int i14, int i15) {
        int[] iArr = new int[i15];
        int iM29654h = c6899a.m29654h() / i14;
        for (int i16 = 0; i16 < iM29654h; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 |= c6899a.m29653g((i16 * i14) + i18) ? 1 << ((i14 - i18) - 1) : 0;
            }
            iArr[i16] = i17;
        }
        return iArr;
    }

    /* renamed from: b */
    public static void m24053b(C6900b c6900b, int i14, int i15) {
        for (int i16 = 0; i16 < i15; i16 += 2) {
            int i17 = i14 - i16;
            int i18 = i17;
            while (true) {
                int i19 = i14 + i16;
                if (i18 <= i19) {
                    c6900b.m29664h(i18, i17);
                    c6900b.m29664h(i18, i19);
                    c6900b.m29664h(i17, i18);
                    c6900b.m29664h(i19, i18);
                    i18++;
                }
            }
        }
        int i24 = i14 - i15;
        c6900b.m29664h(i24, i24);
        int i25 = i24 + 1;
        c6900b.m29664h(i25, i24);
        c6900b.m29664h(i24, i25);
        int i26 = i14 + i15;
        c6900b.m29664h(i26, i24);
        c6900b.m29664h(i26, i25);
        c6900b.m29664h(i26, i26 - 1);
    }

    /* renamed from: c */
    public static void m24054c(C6900b c6900b, boolean z14, int i14, C6899a c6899a) {
        int i15 = i14 / 2;
        int i16 = 0;
        if (z14) {
            while (i16 < 7) {
                int i17 = (i15 - 3) + i16;
                if (c6899a.m29653g(i16)) {
                    c6900b.m29664h(i17, i15 - 5);
                }
                if (c6899a.m29653g(i16 + 7)) {
                    c6900b.m29664h(i15 + 5, i17);
                }
                if (c6899a.m29653g(20 - i16)) {
                    c6900b.m29664h(i17, i15 + 5);
                }
                if (c6899a.m29653g(27 - i16)) {
                    c6900b.m29664h(i15 - 5, i17);
                }
                i16++;
            }
            return;
        }
        while (i16 < 10) {
            int i18 = (i15 - 5) + i16 + (i16 / 5);
            if (c6899a.m29653g(i16)) {
                c6900b.m29664h(i18, i15 - 7);
            }
            if (c6899a.m29653g(i16 + 10)) {
                c6900b.m29664h(i15 + 7, i18);
            }
            if (c6899a.m29653g(29 - i16)) {
                c6900b.m29664h(i18, i15 + 7);
            }
            if (c6899a.m29653g(39 - i16)) {
                c6900b.m29664h(i15 - 7, i18);
            }
            i16++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static C5091a m24055d(byte[] bArr, int i14, int i15) {
        C6899a c6899aM24059h;
        int i16;
        boolean z14;
        int iAbs;
        int iM24060i;
        int i17;
        int i18;
        C6899a c6899aM24064a = new C5094d(bArr).m24064a();
        int iM29654h = ((c6899aM24064a.m29654h() * i14) / 100) + 11;
        int iM29654h2 = c6899aM24064a.m29654h() + iM29654h;
        int i19 = 1;
        if (i15 == 0) {
            C6899a c6899aM24059h2 = null;
            int i24 = 0;
            int i25 = 0;
            while (i24 <= 32) {
                boolean z15 = i24 <= 3 ? i19 : 0;
                int i26 = z15 != 0 ? i24 + 1 : i24;
                int iM24060i2 = m24060i(i26, z15);
                if (iM29654h2 <= iM24060i2) {
                    if (c6899aM24059h2 == null || i25 != f27633a[i26]) {
                        int i27 = f27633a[i26];
                        i25 = i27;
                        c6899aM24059h2 = m24059h(c6899aM24064a, i27);
                    }
                    int i28 = iM24060i2 - (iM24060i2 % i25);
                    if ((z15 == 0 || c6899aM24059h2.m29654h() <= (i25 << 6)) && c6899aM24059h2.m29654h() + iM29654h <= i28) {
                        c6899aM24059h = c6899aM24059h2;
                        i16 = i25;
                        z14 = z15;
                        iAbs = i26;
                        iM24060i = iM24060i2;
                    }
                }
                i24++;
                i19 = i19;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        z14 = i15 < 0;
        iAbs = Math.abs(i15);
        if (iAbs > (z14 ? 4 : 32)) {
            throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i15)));
        }
        iM24060i = m24060i(iAbs, z14);
        i16 = f27633a[iAbs];
        int i29 = iM24060i - (iM24060i % i16);
        c6899aM24059h = m24059h(c6899aM24064a, i16);
        if (c6899aM24059h.m29654h() + iM29654h > i29) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        if (z14 && c6899aM24059h.m29654h() > (i16 << 6)) {
            throw new IllegalArgumentException("Data to large for user specified layer");
        }
        C6899a c6899aM24056e = m24056e(c6899aM24059h, iM24060i, i16);
        int iM29654h3 = c6899aM24059h.m29654h() / i16;
        C6899a c6899aM24057f = m24057f(z14, iAbs, iM29654h3);
        int i34 = (z14 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i34];
        int i35 = 2;
        if (z14) {
            for (int i36 = 0; i36 < i34; i36++) {
                iArr[i36] = i36;
            }
            i17 = i34;
        } else {
            int i37 = i34 / 2;
            i17 = i34 + 1 + (((i37 - 1) / 15) * 2);
            int i38 = i17 / 2;
            for (int i39 = 0; i39 < i37; i39++) {
                iArr[(i37 - i39) - i19] = (i38 - r14) - 1;
                iArr[i37 + i39] = (i39 / 15) + i39 + i38 + i19;
            }
        }
        C6900b c6900b = new C6900b(i17);
        int i44 = 0;
        for (int i45 = 0; i45 < iAbs; i45++) {
            int i46 = ((iAbs - i45) << i35) + (z14 ? 9 : 12);
            for (int i47 = 0; i47 < i46; i47++) {
                int i48 = i47 << 1;
                int i49 = 0;
                while (i49 < i35) {
                    int i54 = i19;
                    if (c6899aM24056e.m29653g(i44 + i48 + i49)) {
                        int i55 = i45 << 1;
                        i18 = i35;
                        c6900b.m29664h(iArr[i55 + i49], iArr[i55 + i47]);
                    } else {
                        i18 = i35;
                    }
                    if (c6899aM24056e.m29653g((i46 << 1) + i44 + i48 + i49)) {
                        int i56 = i45 << 1;
                        c6900b.m29664h(iArr[i56 + i47], iArr[((i34 - 1) - i56) - i49]);
                    }
                    if (c6899aM24056e.m29653g((i46 << 2) + i44 + i48 + i49)) {
                        int i57 = (i34 - 1) - (i45 << 1);
                        c6900b.m29664h(iArr[i57 - i49], iArr[i57 - i47]);
                    }
                    if (c6899aM24056e.m29653g((i46 * 6) + i44 + i48 + i49)) {
                        int i58 = i45 << 1;
                        c6900b.m29664h(iArr[((i34 - 1) - i58) - i47], iArr[i58 + i49]);
                    }
                    i49++;
                    i19 = i54;
                    i35 = i18;
                }
            }
            i44 += i46 << 3;
        }
        m24054c(c6900b, z14, i17, c6899aM24057f);
        if (z14) {
            m24053b(c6900b, i17 / 2, 5);
        } else {
            int i59 = i17 / 2;
            m24053b(c6900b, i59, 7);
            int i64 = 0;
            int i65 = 0;
            while (i65 < (i34 / 2) - 1) {
                for (int i66 = i59 & 1; i66 < i17; i66 += 2) {
                    int i67 = i59 - i64;
                    c6900b.m29664h(i67, i66);
                    int i68 = i59 + i64;
                    c6900b.m29664h(i68, i66);
                    c6900b.m29664h(i66, i67);
                    c6900b.m29664h(i66, i68);
                }
                i65 += 15;
                i64 += 16;
            }
        }
        C5091a c5091a = new C5091a();
        c5091a.m24047c(z14);
        c5091a.m24050f(i17);
        c5091a.m24048d(iAbs);
        c5091a.m24046b(iM29654h3);
        c5091a.m24049e(c6900b);
        return c5091a;
    }

    /* renamed from: e */
    public static C6899a m24056e(C6899a c6899a, int i14, int i15) {
        int iM29654h = c6899a.m29654h() / i15;
        C20528c c20528c = new C20528c(m24058g(i15));
        int i16 = i14 / i15;
        int[] iArrM24052a = m24052a(c6899a, i15, i16);
        c20528c.m59871b(iArrM24052a, i16 - iM29654h);
        C6899a c6899a2 = new C6899a();
        c6899a2.m29650d(0, i14 % i15);
        for (int i17 : iArrM24052a) {
            c6899a2.m29650d(i17, i15);
        }
        return c6899a2;
    }

    /* renamed from: f */
    public static C6899a m24057f(boolean z14, int i14, int i15) {
        C6899a c6899a = new C6899a();
        if (z14) {
            c6899a.m29650d(i14 - 1, 2);
            c6899a.m29650d(i15 - 1, 6);
            return m24056e(c6899a, 28, 4);
        }
        c6899a.m29650d(i14 - 1, 5);
        c6899a.m29650d(i15 - 1, 11);
        return m24056e(c6899a, 40, 4);
    }

    /* renamed from: g */
    public static C20526a m24058g(int i14) {
        if (i14 == 4) {
            return C20526a.f70495k;
        }
        if (i14 == 6) {
            return C20526a.f70494j;
        }
        if (i14 == 8) {
            return C20526a.f70498n;
        }
        if (i14 == 10) {
            return C20526a.f70493i;
        }
        if (i14 == 12) {
            return C20526a.f70492h;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i14)));
    }

    /* renamed from: h */
    public static C6899a m24059h(C6899a c6899a, int i14) {
        C6899a c6899a2 = new C6899a();
        int iM29654h = c6899a.m29654h();
        int i15 = (1 << i14) - 2;
        int i16 = 0;
        while (i16 < iM29654h) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                int i19 = i16 + i18;
                if (i19 >= iM29654h || c6899a.m29653g(i19)) {
                    i17 |= 1 << ((i14 - 1) - i18);
                }
            }
            int i24 = i17 & i15;
            if (i24 == i15) {
                c6899a2.m29650d(i24, i14);
            } else if (i24 == 0) {
                c6899a2.m29650d(i17 | 1, i14);
            } else {
                c6899a2.m29650d(i17, i14);
                i16 += i14;
            }
            i16--;
            i16 += i14;
        }
        return c6899a2;
    }

    /* renamed from: i */
    public static int m24060i(int i14, boolean z14) {
        return ((z14 ? 88 : 112) + (i14 << 4)) * i14;
    }
}
