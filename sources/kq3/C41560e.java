package kq3;

import bq3.C6899a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.zxing.WriterException;
import jq3.C37814c;
import jq3.EnumC37812a;
import okhttp3.internal.p482ws.WebSocketProtocol;

/* compiled from: MatrixUtil.java */
/* renamed from: kq3.e */
/* loaded from: classes11.dex */
public final class C41560e {

    /* renamed from: a */
    public static final int[][] f165154a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    public static final int[][] f165155b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    public static final int[][] f165156c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, ModuleDescriptor.MODULE_VERSION, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: d */
    public static final int[][] f165157d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: a */
    public static void m131001a(C6899a c6899a, EnumC37812a enumC37812a, C37814c c37814c, int i14, C41557b c41557b) throws WriterException {
        m131003c(c41557b);
        m131004d(c37814c, c41557b);
        m131012l(enumC37812a, i14, c41557b);
        m131019s(c37814c, c41557b);
        m131006f(c6899a, i14, c41557b);
    }

    /* renamed from: b */
    public static int m131002b(int i14, int i15) {
        if (i15 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM131014n = m131014n(i15);
        int iM131014n2 = i14 << (iM131014n - 1);
        while (m131014n(iM131014n2) >= iM131014n) {
            iM131014n2 ^= i15 << (m131014n(iM131014n2) - iM131014n);
        }
        return iM131014n2;
    }

    /* renamed from: c */
    public static void m131003c(C41557b c41557b) {
        c41557b.m130964a((byte) -1);
    }

    /* renamed from: d */
    public static void m131004d(C37814c c37814c, C41557b c41557b) throws WriterException {
        m131010j(c41557b);
        m131005e(c41557b);
        m131018r(c37814c, c41557b);
        m131011k(c41557b);
    }

    /* renamed from: e */
    public static void m131005e(C41557b c41557b) throws WriterException {
        if (c41557b.m130965b(8, c41557b.m130967d() - 8) == 0) {
            throw new WriterException();
        }
        c41557b.m130969f(8, c41557b.m130967d() - 8, 1);
    }

    /* renamed from: f */
    public static void m131006f(C6899a c6899a, int i14, C41557b c41557b) throws WriterException {
        boolean zM29653g;
        int iM130968e = c41557b.m130968e() - 1;
        int iM130967d = c41557b.m130967d() - 1;
        int i15 = 0;
        int i16 = -1;
        while (iM130968e > 0) {
            if (iM130968e == 6) {
                iM130968e--;
            }
            while (iM130967d >= 0 && iM130967d < c41557b.m130967d()) {
                for (int i17 = 0; i17 < 2; i17++) {
                    int i18 = iM130968e - i17;
                    if (m131015o(c41557b.m130965b(i18, iM130967d))) {
                        if (i15 < c6899a.m29654h()) {
                            zM29653g = c6899a.m29653g(i15);
                            i15++;
                        } else {
                            zM29653g = false;
                        }
                        if (i14 != -1 && C41559d.m130998f(i14, i18, iM130967d)) {
                            zM29653g = !zM29653g;
                        }
                        c41557b.m130970g(i18, iM130967d, zM29653g);
                    }
                }
                iM130967d += i16;
            }
            i16 = -i16;
            iM130967d += i16;
            iM130968e -= 2;
        }
        if (i15 == c6899a.m29654h()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i15 + '/' + c6899a.m29654h());
    }

    /* renamed from: g */
    public static void m131007g(int i14, int i15, C41557b c41557b) throws WriterException {
        for (int i16 = 0; i16 < 8; i16++) {
            int i17 = i14 + i16;
            if (!m131015o(c41557b.m130965b(i17, i15))) {
                throw new WriterException();
            }
            c41557b.m130969f(i17, i15, 0);
        }
    }

    /* renamed from: h */
    public static void m131008h(int i14, int i15, C41557b c41557b) {
        for (int i16 = 0; i16 < 5; i16++) {
            int[] iArr = f165155b[i16];
            for (int i17 = 0; i17 < 5; i17++) {
                c41557b.m130969f(i14 + i17, i15 + i16, iArr[i17]);
            }
        }
    }

    /* renamed from: i */
    public static void m131009i(int i14, int i15, C41557b c41557b) {
        for (int i16 = 0; i16 < 7; i16++) {
            int[] iArr = f165154a[i16];
            for (int i17 = 0; i17 < 7; i17++) {
                c41557b.m130969f(i14 + i17, i15 + i16, iArr[i17]);
            }
        }
    }

    /* renamed from: j */
    public static void m131010j(C41557b c41557b) throws WriterException {
        int length = f165154a[0].length;
        m131009i(0, 0, c41557b);
        m131009i(c41557b.m130968e() - length, 0, c41557b);
        m131009i(0, c41557b.m130968e() - length, c41557b);
        m131007g(0, 7, c41557b);
        m131007g(c41557b.m130968e() - 8, 7, c41557b);
        m131007g(0, c41557b.m130968e() - 8, c41557b);
        m131013m(7, 0, c41557b);
        m131013m(c41557b.m130967d() - 8, 0, c41557b);
        m131013m(7, c41557b.m130967d() - 7, c41557b);
    }

    /* renamed from: k */
    public static void m131011k(C41557b c41557b) {
        int i14 = 8;
        while (i14 < c41557b.m130968e() - 8) {
            int i15 = i14 + 1;
            int i16 = i15 % 2;
            if (m131015o(c41557b.m130965b(i14, 6))) {
                c41557b.m130969f(i14, 6, i16);
            }
            if (m131015o(c41557b.m130965b(6, i14))) {
                c41557b.m130969f(6, i14, i16);
            }
            i14 = i15;
        }
    }

    /* renamed from: l */
    public static void m131012l(EnumC37812a enumC37812a, int i14, C41557b c41557b) throws WriterException {
        C6899a c6899a = new C6899a();
        m131016p(enumC37812a, i14, c6899a);
        for (int i15 = 0; i15 < c6899a.m29654h(); i15++) {
            boolean zM29653g = c6899a.m29653g((c6899a.m29654h() - 1) - i15);
            int[] iArr = f165157d[i15];
            c41557b.m130970g(iArr[0], iArr[1], zM29653g);
            if (i15 < 8) {
                c41557b.m130970g((c41557b.m130968e() - i15) - 1, 8, zM29653g);
            } else {
                c41557b.m130970g(8, (c41557b.m130967d() - 7) + (i15 - 8), zM29653g);
            }
        }
    }

    /* renamed from: m */
    public static void m131013m(int i14, int i15, C41557b c41557b) throws WriterException {
        for (int i16 = 0; i16 < 7; i16++) {
            int i17 = i15 + i16;
            if (!m131015o(c41557b.m130965b(i14, i17))) {
                throw new WriterException();
            }
            c41557b.m130969f(i14, i17, 0);
        }
    }

    /* renamed from: n */
    public static int m131014n(int i14) {
        return 32 - Integer.numberOfLeadingZeros(i14);
    }

    /* renamed from: o */
    public static boolean m131015o(int i14) {
        return i14 == -1;
    }

    /* renamed from: p */
    public static void m131016p(EnumC37812a enumC37812a, int i14, C6899a c6899a) throws WriterException {
        if (!C41561f.m131020b(i14)) {
            throw new WriterException("Invalid mask pattern");
        }
        int iM113220a = (enumC37812a.m113220a() << 3) | i14;
        c6899a.m29650d(iM113220a, 5);
        c6899a.m29650d(m131002b(iM113220a, 1335), 10);
        C6899a c6899a2 = new C6899a();
        c6899a2.m29650d(21522, 15);
        c6899a.m29657l(c6899a2);
        if (c6899a.m29654h() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c6899a.m29654h());
    }

    /* renamed from: q */
    public static void m131017q(C37814c c37814c, C6899a c6899a) throws WriterException {
        c6899a.m29650d(c37814c.m113228f(), 6);
        c6899a.m29650d(m131002b(c37814c.m113228f(), 7973), 12);
        if (c6899a.m29654h() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c6899a.m29654h());
    }

    /* renamed from: r */
    public static void m131018r(C37814c c37814c, C41557b c41557b) {
        if (c37814c.m113228f() < 2) {
            return;
        }
        int[] iArr = f165156c[c37814c.m113228f() - 1];
        for (int i14 : iArr) {
            if (i14 >= 0) {
                for (int i15 : iArr) {
                    if (i15 >= 0 && m131015o(c41557b.m130965b(i15, i14))) {
                        m131008h(i15 - 2, i14 - 2, c41557b);
                    }
                }
            }
        }
    }

    /* renamed from: s */
    public static void m131019s(C37814c c37814c, C41557b c41557b) throws WriterException {
        if (c37814c.m113228f() < 7) {
            return;
        }
        C6899a c6899a = new C6899a();
        m131017q(c37814c, c6899a);
        int i14 = 17;
        for (int i15 = 0; i15 < 6; i15++) {
            for (int i16 = 0; i16 < 3; i16++) {
                boolean zM29653g = c6899a.m29653g(i14);
                i14--;
                c41557b.m130970g(i15, (c41557b.m130967d() - 11) + i16, zM29653g);
                c41557b.m130970g((c41557b.m130967d() - 11) + i16, i15, zM29653g);
            }
        }
    }
}
