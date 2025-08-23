package kq3;

import bq3.C6899a;
import bq3.EnumC6901c;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.zxing.WriterException;
import cq3.C20526a;
import cq3.C20528c;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import jq3.C37814c;
import jq3.EnumC37812a;
import jq3.EnumC37813b;

/* compiled from: Encoder.java */
/* renamed from: kq3.c */
/* loaded from: classes11.dex */
public final class C41558c {

    /* renamed from: a */
    public static final int[] f165152a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* compiled from: Encoder.java */
    /* renamed from: kq3.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f165153a;

        static {
            int[] iArr = new int[EnumC37813b.values().length];
            f165153a = iArr;
            try {
                iArr[EnumC37813b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f165153a[EnumC37813b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f165153a[EnumC37813b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f165153a[EnumC37813b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static void m130971a(String str, C6899a c6899a, String str2) throws WriterException, UnsupportedEncodingException {
        try {
            for (byte b14 : str.getBytes(str2)) {
                c6899a.m29650d(b14, 8);
            }
        } catch (UnsupportedEncodingException e14) {
            throw new WriterException(e14);
        }
    }

    /* renamed from: b */
    public static void m130972b(CharSequence charSequence, C6899a c6899a) throws WriterException {
        int length = charSequence.length();
        int i14 = 0;
        while (i14 < length) {
            int iM130986p = m130986p(charSequence.charAt(i14));
            if (iM130986p == -1) {
                throw new WriterException();
            }
            int i15 = i14 + 1;
            if (i15 < length) {
                int iM130986p2 = m130986p(charSequence.charAt(i15));
                if (iM130986p2 == -1) {
                    throw new WriterException();
                }
                c6899a.m29650d((iM130986p * 45) + iM130986p2, 11);
                i14 += 2;
            } else {
                c6899a.m29650d(iM130986p, 6);
                i14 = i15;
            }
        }
    }

    /* renamed from: c */
    public static void m130973c(String str, EnumC37813b enumC37813b, C6899a c6899a, String str2) throws WriterException, UnsupportedEncodingException {
        int i14 = a.f165153a[enumC37813b.ordinal()];
        if (i14 == 1) {
            m130978h(str, c6899a);
            return;
        }
        if (i14 == 2) {
            m130972b(str, c6899a);
        } else if (i14 == 3) {
            m130971a(str, c6899a, str2);
        } else {
            if (i14 != 4) {
                throw new WriterException("Invalid mode: ".concat(String.valueOf(enumC37813b)));
            }
            m130975e(str, c6899a);
        }
    }

    /* renamed from: d */
    public static void m130974d(EnumC6901c enumC6901c, C6899a c6899a) {
        c6899a.m29650d(EnumC37813b.ECI.m113221a(), 4);
        c6899a.m29650d(enumC6901c.m29668b(), 8);
    }

    /* renamed from: e */
    public static void m130975e(String str, C6899a c6899a) throws WriterException, UnsupportedEncodingException {
        int i14;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i15 = 0; i15 < length; i15 += 2) {
                int i16 = ((bytes[i15] & 255) << 8) | (bytes[i15 + 1] & 255);
                int i17 = 33088;
                if (i16 >= 33088 && i16 <= 40956) {
                    i14 = i16 - i17;
                } else if (i16 < 57408 || i16 > 60351) {
                    i14 = -1;
                } else {
                    i17 = 49472;
                    i14 = i16 - i17;
                }
                if (i14 == -1) {
                    throw new WriterException("Invalid byte sequence");
                }
                c6899a.m29650d(((i14 >> 8) * 192) + (i14 & SuggestionResultType.REGION), 13);
            }
        } catch (UnsupportedEncodingException e14) {
            throw new WriterException(e14);
        }
    }

    /* renamed from: f */
    public static void m130976f(int i14, C37814c c37814c, EnumC37813b enumC37813b, C6899a c6899a) throws WriterException {
        int iM113222b = enumC37813b.m113222b(c37814c);
        int i15 = 1 << iM113222b;
        if (i14 < i15) {
            c6899a.m29650d(i14, iM113222b);
            return;
        }
        throw new WriterException(i14 + " is bigger than " + (i15 - 1));
    }

    /* renamed from: g */
    public static void m130977g(EnumC37813b enumC37813b, C6899a c6899a) {
        c6899a.m29650d(enumC37813b.m113221a(), 4);
    }

    /* renamed from: h */
    public static void m130978h(CharSequence charSequence, C6899a c6899a) {
        int length = charSequence.length();
        int i14 = 0;
        while (i14 < length) {
            int iCharAt = charSequence.charAt(i14) - '0';
            int i15 = i14 + 2;
            if (i15 < length) {
                c6899a.m29650d((iCharAt * 100) + ((charSequence.charAt(i14 + 1) - '0') * 10) + (charSequence.charAt(i15) - '0'), 10);
                i14 += 3;
            } else {
                i14++;
                if (i14 < length) {
                    c6899a.m29650d((iCharAt * 10) + (charSequence.charAt(i14) - '0'), 7);
                    i14 = i15;
                } else {
                    c6899a.m29650d(iCharAt, 4);
                }
            }
        }
    }

    /* renamed from: i */
    public static int m130979i(EnumC37813b enumC37813b, C6899a c6899a, C6899a c6899a2, C37814c c37814c) {
        return c6899a.m29654h() + enumC37813b.m113222b(c37814c) + c6899a2.m29654h();
    }

    /* renamed from: j */
    public static int m130980j(C41557b c41557b) {
        return C41559d.m130993a(c41557b) + C41559d.m130995c(c41557b) + C41559d.m130996d(c41557b) + C41559d.m130997e(c41557b);
    }

    /* renamed from: k */
    public static int m130981k(C6899a c6899a, EnumC37812a enumC37812a, C37814c c37814c, C41557b c41557b) throws WriterException {
        int i14 = Integer.MAX_VALUE;
        int i15 = -1;
        for (int i16 = 0; i16 < 8; i16++) {
            C41560e.m131001a(c6899a, enumC37812a, c37814c, i16, c41557b);
            int iM130980j = m130980j(c41557b);
            if (iM130980j < i14) {
                i15 = i16;
                i14 = iM130980j;
            }
        }
        return i15;
    }

    /* renamed from: l */
    public static EnumC37813b m130982l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m130989s(str)) {
            return EnumC37813b.KANJI;
        }
        boolean z14 = false;
        boolean z15 = false;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z15 = true;
            } else {
                if (m130986p(cCharAt) == -1) {
                    return EnumC37813b.BYTE;
                }
                z14 = true;
            }
        }
        return z14 ? EnumC37813b.ALPHANUMERIC : z15 ? EnumC37813b.NUMERIC : EnumC37813b.BYTE;
    }

    /* renamed from: m */
    public static C37814c m130983m(int i14, EnumC37812a enumC37812a) throws WriterException {
        for (int i15 = 1; i15 <= 40; i15++) {
            C37814c c37814cM113224e = C37814c.m113224e(i15);
            if (m130992v(i14, c37814cM113224e, enumC37812a)) {
                return c37814cM113224e;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kq3.C41561f m130984n(java.lang.String r6, jq3.EnumC37812a r7, java.util.Map<yp3.EnumC85885c, ?> r8) throws com.google.zxing.WriterException, java.io.UnsupportedEncodingException {
        /*
            if (r8 == 0) goto Lc
            yp3.c r0 = yp3.EnumC85885c.CHARACTER_SET
            boolean r0 = r8.containsKey(r0)
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 == 0) goto L1a
            yp3.c r1 = yp3.EnumC85885c.CHARACTER_SET
            java.lang.Object r1 = r8.get(r1)
            java.lang.String r1 = r1.toString()
            goto L1c
        L1a:
            java.lang.String r1 = "ISO-8859-1"
        L1c:
            jq3.b r2 = m130982l(r6, r1)
            bq3.a r3 = new bq3.a
            r3.<init>()
            jq3.b r4 = jq3.EnumC37813b.BYTE
            if (r2 != r4) goto L34
            if (r0 == 0) goto L34
            bq3.c r0 = bq3.EnumC6901c.m29667a(r1)
            if (r0 == 0) goto L34
            m130974d(r0, r3)
        L34:
            if (r8 == 0) goto L55
            yp3.c r0 = yp3.EnumC85885c.GS1_FORMAT
            boolean r5 = r8.containsKey(r0)
            if (r5 == 0) goto L55
            java.lang.Object r0 = r8.get(r0)
            java.lang.String r0 = r0.toString()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L55
            jq3.b r0 = jq3.EnumC37813b.FNC1_FIRST_POSITION
            m130977g(r0, r3)
        L55:
            m130977g(r2, r3)
            bq3.a r0 = new bq3.a
            r0.<init>()
            m130973c(r6, r2, r0, r1)
            if (r8 == 0) goto L8d
            yp3.c r1 = yp3.EnumC85885c.QR_VERSION
            boolean r5 = r8.containsKey(r1)
            if (r5 == 0) goto L8d
            java.lang.Object r8 = r8.get(r1)
            java.lang.String r8 = r8.toString()
            int r8 = java.lang.Integer.parseInt(r8)
            jq3.c r8 = jq3.C37814c.m113224e(r8)
            int r1 = m130979i(r2, r3, r0, r8)
            boolean r1 = m130992v(r1, r8, r7)
            if (r1 == 0) goto L85
            goto L91
        L85:
            com.google.zxing.WriterException r6 = new com.google.zxing.WriterException
            java.lang.String r7 = "Data too big for requested version"
            r6.<init>(r7)
            throw r6
        L8d:
            jq3.c r8 = m130990t(r7, r2, r3, r0)
        L91:
            bq3.a r1 = new bq3.a
            r1.<init>()
            r1.m29649c(r3)
            if (r2 != r4) goto La0
            int r6 = r0.m29655i()
            goto La4
        La0:
            int r6 = r6.length()
        La4:
            m130976f(r6, r8, r2, r1)
            r1.m29649c(r0)
            jq3.c$b r6 = r8.m113226c(r7)
            int r0 = r8.m113227d()
            int r3 = r6.m113234d()
            int r0 = r0 - r3
            m130991u(r0, r1)
            int r3 = r8.m113227d()
            int r6 = r6.m113233c()
            bq3.a r6 = m130988r(r1, r3, r0, r6)
            kq3.f r0 = new kq3.f
            r0.<init>()
            r0.m131022c(r7)
            r0.m131025f(r2)
            r0.m131026g(r8)
            int r1 = r8.m113225b()
            kq3.b r2 = new kq3.b
            r2.<init>(r1, r1)
            int r1 = m130981k(r6, r7, r8, r2)
            r0.m131023d(r1)
            kq3.C41560e.m131001a(r6, r7, r8, r1, r2)
            r0.m131024e(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kq3.C41558c.m130984n(java.lang.String, jq3.a, java.util.Map):kq3.f");
    }

    /* renamed from: o */
    public static byte[] m130985o(byte[] bArr, int i14) {
        int length = bArr.length;
        int[] iArr = new int[length + i14];
        for (int i15 = 0; i15 < length; i15++) {
            iArr[i15] = bArr[i15] & 255;
        }
        new C20528c(C20526a.f70496l).m59871b(iArr, i14);
        byte[] bArr2 = new byte[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            bArr2[i16] = (byte) iArr[length + i16];
        }
        return bArr2;
    }

    /* renamed from: p */
    public static int m130986p(int i14) {
        int[] iArr = f165152a;
        if (i14 < iArr.length) {
            return iArr[i14];
        }
        return -1;
    }

    /* renamed from: q */
    public static void m130987q(int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2) throws WriterException {
        if (i17 >= i16) {
            throw new WriterException("Block ID too large");
        }
        int i18 = i14 % i16;
        int i19 = i16 - i18;
        int i24 = i14 / i16;
        int i25 = i24 + 1;
        int i26 = i15 / i16;
        int i27 = i26 + 1;
        int i28 = i24 - i26;
        int i29 = i25 - i27;
        if (i28 != i29) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i16 != i19 + i18) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i14 != ((i26 + i28) * i19) + ((i27 + i29) * i18)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i17 < i19) {
            iArr[0] = i26;
            iArr2[0] = i28;
        } else {
            iArr[0] = i27;
            iArr2[0] = i29;
        }
    }

    /* renamed from: r */
    public static C6899a m130988r(C6899a c6899a, int i14, int i15, int i16) throws WriterException {
        if (c6899a.m29655i() != i15) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i16);
        int i17 = 0;
        int i18 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i17 < i16) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i19 = i14;
            int i24 = i15;
            int i25 = i16;
            m130987q(i19, i24, i25, i17, iArr, iArr2);
            int i26 = iArr[0];
            byte[] bArr = new byte[i26];
            c6899a.m29656k(i18 << 3, bArr, 0, i26);
            byte[] bArrM130985o = m130985o(bArr, iArr2[0]);
            arrayList.add(new C41556a(bArr, bArrM130985o));
            iMax = Math.max(iMax, i26);
            iMax2 = Math.max(iMax2, bArrM130985o.length);
            i18 += iArr[0];
            i17++;
            i14 = i19;
            i15 = i24;
            i16 = i25;
        }
        int i27 = i14;
        if (i15 != i18) {
            throw new WriterException("Data bytes does not match offset");
        }
        C6899a c6899a2 = new C6899a();
        for (int i28 = 0; i28 < iMax; i28++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrM130962a = ((C41556a) it.next()).m130962a();
                if (i28 < bArrM130962a.length) {
                    c6899a2.m29650d(bArrM130962a[i28], 8);
                }
            }
        }
        for (int i29 = 0; i29 < iMax2; i29++) {
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                byte[] bArrM130963b = ((C41556a) it4.next()).m130963b();
                if (i29 < bArrM130963b.length) {
                    c6899a2.m29650d(bArrM130963b[i29], 8);
                }
            }
        }
        if (i27 == c6899a2.m29655i()) {
            return c6899a2;
        }
        throw new WriterException("Interleaving error: " + i27 + " and " + c6899a2.m29655i() + " differ.");
    }

    /* renamed from: s */
    public static boolean m130989s(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i14 = 0; i14 < length; i14 += 2) {
                int i15 = bytes[i14] & 255;
                if ((i15 < 129 || i15 > 159) && (i15 < 224 || i15 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* renamed from: t */
    public static C37814c m130990t(EnumC37812a enumC37812a, EnumC37813b enumC37813b, C6899a c6899a, C6899a c6899a2) throws WriterException {
        return m130983m(m130979i(enumC37813b, c6899a, c6899a2, m130983m(m130979i(enumC37813b, c6899a, c6899a2, C37814c.m113224e(1)), enumC37812a)), enumC37812a);
    }

    /* renamed from: u */
    public static void m130991u(int i14, C6899a c6899a) throws WriterException {
        int i15 = i14 << 3;
        if (c6899a.m29654h() > i15) {
            throw new WriterException("data bits cannot fit in the QR Code" + c6899a.m29654h() + " > " + i15);
        }
        for (int i16 = 0; i16 < 4 && c6899a.m29654h() < i15; i16++) {
            c6899a.m29648a(false);
        }
        int iM29654h = c6899a.m29654h() & 7;
        if (iM29654h > 0) {
            while (iM29654h < 8) {
                c6899a.m29648a(false);
                iM29654h++;
            }
        }
        int iM29655i = i14 - c6899a.m29655i();
        for (int i17 = 0; i17 < iM29655i; i17++) {
            c6899a.m29650d((i17 & 1) == 0 ? 236 : 17, 8);
        }
        if (c6899a.m29654h() != i15) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    /* renamed from: v */
    public static boolean m130992v(int i14, C37814c c37814c, EnumC37812a enumC37812a) {
        return c37814c.m113227d() - c37814c.m113226c(enumC37812a).m113234d() >= (i14 + 7) / 8;
    }
}
