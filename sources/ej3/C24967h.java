package ej3;

import com.expedia.bookings.utils.Constants;
import java.math.BigDecimal;

/* compiled from: NumberInput.java */
/* renamed from: ej3.h */
/* loaded from: classes9.dex */
public final class C24967h {

    /* renamed from: a */
    public static final String f89818a = String.valueOf(Long.MIN_VALUE).substring(1);

    /* renamed from: b */
    public static final String f89819b = String.valueOf(Long.MAX_VALUE);

    /* renamed from: a */
    public static boolean m74196a(String str, boolean z14) {
        String str2 = z14 ? f89818a : f89819b;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i14 = 0; i14 < length; i14++) {
            int iCharAt = str.charAt(i14) - str2.charAt(i14);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m74197b(char[] cArr, int i14, int i15, boolean z14) {
        String str = z14 ? f89818a : f89819b;
        int length = str.length();
        if (i15 < length) {
            return true;
        }
        if (i15 > length) {
            return false;
        }
        for (int i16 = 0; i16 < length; i16++) {
            int iCharAt = cArr[i14 + i16] - str.charAt(i16);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static int m74198c(String str, int i14) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i14;
        }
        int i15 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i15 = 1;
        }
        while (i15 < length) {
            char cCharAt2 = strTrim.charAt(i15);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (int) m74203h(strTrim);
                } catch (NumberFormatException unused) {
                    return i14;
                }
            }
            i15++;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return i14;
        }
    }

    /* renamed from: d */
    public static long m74199d(String str, long j14) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j14;
        }
        int i14 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i14 = 1;
        }
        while (i14 < length) {
            char cCharAt2 = strTrim.charAt(i14);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) m74203h(strTrim);
                } catch (NumberFormatException unused) {
                    return j14;
                }
            }
            i14++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return j14;
        }
    }

    /* renamed from: e */
    public static BigDecimal m74200e(String str) throws NumberFormatException {
        return C24960a.m74125b(str);
    }

    /* renamed from: f */
    public static BigDecimal m74201f(char[] cArr) throws NumberFormatException {
        return C24960a.m74126c(cArr);
    }

    /* renamed from: g */
    public static BigDecimal m74202g(char[] cArr, int i14, int i15) throws NumberFormatException {
        return C24960a.m74127d(cArr, i14, i15);
    }

    /* renamed from: h */
    public static double m74203h(String str) throws NumberFormatException {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0072, code lost:
    
        return java.lang.Integer.parseInt(r10);
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m74204i(java.lang.String r10) {
        /*
            r0 = 0
            char r1 = r10.charAt(r0)
            int r2 = r10.length()
            r3 = 45
            r4 = 1
            if (r1 != r3) goto Lf
            r0 = r4
        Lf:
            r3 = 2
            r5 = 10
            if (r0 == 0) goto L24
            if (r2 == r4) goto L1f
            if (r2 <= r5) goto L19
            goto L1f
        L19:
            char r1 = r10.charAt(r4)
            r4 = r3
            goto L2d
        L1f:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L24:
            r6 = 9
            if (r2 <= r6) goto L2d
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L2d:
            r6 = 57
            if (r1 > r6) goto L82
            r7 = 48
            if (r1 >= r7) goto L36
            goto L82
        L36:
            int r1 = r1 - r7
            if (r4 >= r2) goto L7d
            int r8 = r4 + 1
            char r9 = r10.charAt(r4)
            if (r9 > r6) goto L78
            if (r9 >= r7) goto L44
            goto L78
        L44:
            int r1 = r1 * 10
            int r9 = r9 - r7
            int r1 = r1 + r9
            if (r8 >= r2) goto L7d
            int r4 = r4 + r3
            char r3 = r10.charAt(r8)
            if (r3 > r6) goto L73
            if (r3 >= r7) goto L54
            goto L73
        L54:
            int r1 = r1 * 10
            int r3 = r3 - r7
            int r1 = r1 + r3
            if (r4 >= r2) goto L7d
        L5a:
            int r3 = r4 + 1
            char r4 = r10.charAt(r4)
            if (r4 > r6) goto L6e
            if (r4 >= r7) goto L65
            goto L6e
        L65:
            int r1 = r1 * r5
            int r4 = r4 + (-48)
            int r1 = r1 + r4
            if (r3 < r2) goto L6c
            goto L7d
        L6c:
            r4 = r3
            goto L5a
        L6e:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L73:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L78:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        L7d:
            if (r0 == 0) goto L81
            int r10 = -r1
            return r10
        L81:
            return r1
        L82:
            int r10 = java.lang.Integer.parseInt(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ej3.C24967h.m74204i(java.lang.String):int");
    }

    /* renamed from: j */
    public static int m74205j(char[] cArr, int i14, int i15) {
        int i16 = cArr[(i14 + i15) - 1] - '0';
        switch (i15) {
            case 9:
                i16 += (cArr[i14] - '0') * 100000000;
                i14++;
            case 8:
                i16 += (cArr[i14] - '0') * 10000000;
                i14++;
            case 7:
                i16 += (cArr[i14] - '0') * 1000000;
                i14++;
            case 6:
                i16 += (cArr[i14] - '0') * 100000;
                i14++;
            case 5:
                i16 += (cArr[i14] - '0') * Constants.LX_LAST_PAGE_INDEX;
                i14++;
            case 4:
                i16 += (cArr[i14] - '0') * 1000;
                i14++;
            case 3:
                i16 += (cArr[i14] - '0') * 100;
                i14++;
            case 2:
                return i16 + ((cArr[i14] - '0') * 10);
            default:
                return i16;
        }
    }

    /* renamed from: k */
    public static long m74206k(String str) {
        return str.length() <= 9 ? m74204i(str) : Long.parseLong(str);
    }

    /* renamed from: l */
    public static long m74207l(char[] cArr, int i14, int i15) {
        int i16 = i15 - 9;
        return (m74205j(cArr, i14, i16) * 1000000000) + m74205j(cArr, i14 + i16, 9);
    }
}
