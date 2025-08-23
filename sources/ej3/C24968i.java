package ej3;

import com.expedia.bookings.utils.Constants;

/* compiled from: NumberOutput.java */
/* renamed from: ej3.i */
/* loaded from: classes9.dex */
public final class C24968i {

    /* renamed from: a */
    public static int f89820a = 1000000;

    /* renamed from: b */
    public static int f89821b = 1000000000;

    /* renamed from: c */
    public static long f89822c = 1000000000;

    /* renamed from: d */
    public static long f89823d = -2147483648L;

    /* renamed from: e */
    public static long f89824e = 2147483647L;

    /* renamed from: f */
    public static final String f89825f = String.valueOf(Integer.MIN_VALUE);

    /* renamed from: g */
    public static final String f89826g = String.valueOf(Long.MIN_VALUE);

    /* renamed from: h */
    public static final int[] f89827h = new int[1000];

    /* renamed from: i */
    public static final String[] f89828i;

    /* renamed from: j */
    public static final String[] f89829j;

    static {
        int i14 = 0;
        for (int i15 = 0; i15 < 10; i15++) {
            for (int i16 = 0; i16 < 10; i16++) {
                int i17 = 0;
                while (i17 < 10) {
                    f89827h[i14] = ((i15 + 48) << 16) | ((i16 + 48) << 8) | (i17 + 48);
                    i17++;
                    i14++;
                }
            }
        }
        f89828i = new String[]{"0", "1", "2", Constants.PROMOTION_ID, "4", "5", "6", "7", "8", "9", "10"};
        f89829j = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    /* renamed from: a */
    public static int m74208a(int i14, byte[] bArr, int i15) {
        int i16 = f89827h[i14];
        bArr[i15] = (byte) (i16 >> 16);
        int i17 = i15 + 2;
        bArr[i15 + 1] = (byte) (i16 >> 8);
        int i18 = i15 + 3;
        bArr[i17] = (byte) i16;
        return i18;
    }

    /* renamed from: b */
    public static int m74209b(int i14, char[] cArr, int i15) {
        int i16 = f89827h[i14];
        cArr[i15] = (char) (i16 >> 16);
        int i17 = i15 + 2;
        cArr[i15 + 1] = (char) ((i16 >> 8) & 127);
        int i18 = i15 + 3;
        cArr[i17] = (char) (i16 & 127);
        return i18;
    }

    /* renamed from: c */
    public static int m74210c(int i14, byte[] bArr, int i15) {
        int i16 = f89827h[i14];
        if (i14 > 9) {
            if (i14 > 99) {
                bArr[i15] = (byte) (i16 >> 16);
                i15++;
            }
            bArr[i15] = (byte) (i16 >> 8);
            i15++;
        }
        int i17 = i15 + 1;
        bArr[i15] = (byte) i16;
        return i17;
    }

    /* renamed from: d */
    public static int m74211d(int i14, char[] cArr, int i15) {
        int i16 = f89827h[i14];
        if (i14 > 9) {
            if (i14 > 99) {
                cArr[i15] = (char) (i16 >> 16);
                i15++;
            }
            cArr[i15] = (char) ((i16 >> 8) & 127);
            i15++;
        }
        int i17 = i15 + 1;
        cArr[i15] = (char) (i16 & 127);
        return i17;
    }

    /* renamed from: e */
    public static int m74212e(int i14, byte[] bArr, int i15) {
        int i16 = i14 / 1000;
        int i17 = i14 - (i16 * 1000);
        int i18 = i16 / 1000;
        int i19 = i16 - (i18 * 1000);
        int[] iArr = f89827h;
        int i24 = iArr[i18];
        bArr[i15] = (byte) (i24 >> 16);
        bArr[i15 + 1] = (byte) (i24 >> 8);
        bArr[i15 + 2] = (byte) i24;
        int i25 = iArr[i19];
        bArr[i15 + 3] = (byte) (i25 >> 16);
        bArr[i15 + 4] = (byte) (i25 >> 8);
        bArr[i15 + 5] = (byte) i25;
        int i26 = iArr[i17];
        bArr[i15 + 6] = (byte) (i26 >> 16);
        int i27 = i15 + 8;
        bArr[i15 + 7] = (byte) (i26 >> 8);
        int i28 = i15 + 9;
        bArr[i27] = (byte) i26;
        return i28;
    }

    /* renamed from: f */
    public static int m74213f(int i14, char[] cArr, int i15) {
        int i16 = i14 / 1000;
        int i17 = i14 - (i16 * 1000);
        int i18 = i16 / 1000;
        int[] iArr = f89827h;
        int i19 = iArr[i18];
        cArr[i15] = (char) (i19 >> 16);
        cArr[i15 + 1] = (char) ((i19 >> 8) & 127);
        cArr[i15 + 2] = (char) (i19 & 127);
        int i24 = iArr[i16 - (i18 * 1000)];
        cArr[i15 + 3] = (char) (i24 >> 16);
        cArr[i15 + 4] = (char) ((i24 >> 8) & 127);
        cArr[i15 + 5] = (char) (i24 & 127);
        int i25 = iArr[i17];
        cArr[i15 + 6] = (char) (i25 >> 16);
        int i26 = i15 + 8;
        cArr[i15 + 7] = (char) ((i25 >> 8) & 127);
        int i27 = i15 + 9;
        cArr[i26] = (char) (i25 & 127);
        return i27;
    }

    /* renamed from: g */
    public static int m74214g(byte[] bArr, int i14) {
        int length = f89825f.length();
        int i15 = 0;
        while (i15 < length) {
            bArr[i14] = (byte) f89825f.charAt(i15);
            i15++;
            i14++;
        }
        return i14;
    }

    /* renamed from: h */
    public static int m74215h(char[] cArr, int i14) {
        String str = f89825f;
        int length = str.length();
        str.getChars(0, length, cArr, i14);
        return i14 + length;
    }

    /* renamed from: i */
    public static int m74216i(byte[] bArr, int i14) {
        int length = f89826g.length();
        int i15 = 0;
        while (i15 < length) {
            bArr[i14] = (byte) f89826g.charAt(i15);
            i15++;
            i14++;
        }
        return i14;
    }

    /* renamed from: j */
    public static int m74217j(char[] cArr, int i14) {
        String str = f89826g;
        int length = str.length();
        str.getChars(0, length, cArr, i14);
        return i14 + length;
    }

    /* renamed from: k */
    public static int m74218k(int i14, byte[] bArr, int i15) {
        if (i14 < f89820a) {
            if (i14 < 1000) {
                return m74210c(i14, bArr, i15);
            }
            int i16 = i14 / 1000;
            return m74220m(bArr, i15, i16, i14 - (i16 * 1000));
        }
        int i17 = i14 / 1000;
        int i18 = i14 - (i17 * 1000);
        int i19 = i17 / 1000;
        int i24 = i17 - (i19 * 1000);
        int iM74210c = m74210c(i19, bArr, i15);
        int[] iArr = f89827h;
        int i25 = iArr[i24];
        bArr[iM74210c] = (byte) (i25 >> 16);
        bArr[iM74210c + 1] = (byte) (i25 >> 8);
        bArr[iM74210c + 2] = (byte) i25;
        int i26 = iArr[i18];
        bArr[iM74210c + 3] = (byte) (i26 >> 16);
        int i27 = iM74210c + 5;
        bArr[iM74210c + 4] = (byte) (i26 >> 8);
        int i28 = iM74210c + 6;
        bArr[i27] = (byte) i26;
        return i28;
    }

    /* renamed from: l */
    public static int m74219l(int i14, char[] cArr, int i15) {
        if (i14 < f89820a) {
            if (i14 < 1000) {
                return m74211d(i14, cArr, i15);
            }
            int i16 = i14 / 1000;
            return m74221n(cArr, i15, i16, i14 - (i16 * 1000));
        }
        int i17 = i14 / 1000;
        int i18 = i14 - (i17 * 1000);
        int i19 = i17 / 1000;
        int i24 = i17 - (i19 * 1000);
        int iM74211d = m74211d(i19, cArr, i15);
        int[] iArr = f89827h;
        int i25 = iArr[i24];
        cArr[iM74211d] = (char) (i25 >> 16);
        cArr[iM74211d + 1] = (char) ((i25 >> 8) & 127);
        cArr[iM74211d + 2] = (char) (i25 & 127);
        int i26 = iArr[i18];
        cArr[iM74211d + 3] = (char) (i26 >> 16);
        int i27 = iM74211d + 5;
        cArr[iM74211d + 4] = (char) ((i26 >> 8) & 127);
        int i28 = iM74211d + 6;
        cArr[i27] = (char) (i26 & 127);
        return i28;
    }

    /* renamed from: m */
    public static int m74220m(byte[] bArr, int i14, int i15, int i16) {
        int[] iArr = f89827h;
        int i17 = iArr[i15];
        if (i15 > 9) {
            if (i15 > 99) {
                bArr[i14] = (byte) (i17 >> 16);
                i14++;
            }
            bArr[i14] = (byte) (i17 >> 8);
            i14++;
        }
        bArr[i14] = (byte) i17;
        int i18 = iArr[i16];
        bArr[i14 + 1] = (byte) (i18 >> 16);
        int i19 = i14 + 3;
        bArr[i14 + 2] = (byte) (i18 >> 8);
        int i24 = i14 + 4;
        bArr[i19] = (byte) i18;
        return i24;
    }

    /* renamed from: n */
    public static int m74221n(char[] cArr, int i14, int i15, int i16) {
        int[] iArr = f89827h;
        int i17 = iArr[i15];
        if (i15 > 9) {
            if (i15 > 99) {
                cArr[i14] = (char) (i17 >> 16);
                i14++;
            }
            cArr[i14] = (char) ((i17 >> 8) & 127);
            i14++;
        }
        cArr[i14] = (char) (i17 & 127);
        int i18 = iArr[i16];
        cArr[i14 + 1] = (char) (i18 >> 16);
        int i19 = i14 + 3;
        cArr[i14 + 2] = (char) ((i18 >> 8) & 127);
        int i24 = i14 + 4;
        cArr[i19] = (char) (i18 & 127);
        return i24;
    }

    /* renamed from: o */
    public static boolean m74222o(double d14) {
        return Double.isNaN(d14) || Double.isInfinite(d14);
    }

    /* renamed from: p */
    public static boolean m74223p(float f14) {
        return Float.isNaN(f14) || Float.isInfinite(f14);
    }

    /* renamed from: q */
    public static int m74224q(int i14, byte[] bArr, int i15) {
        int i16;
        if (i14 < 0) {
            if (i14 == Integer.MIN_VALUE) {
                return m74214g(bArr, i15);
            }
            bArr[i15] = 45;
            i14 = -i14;
            i15++;
        }
        if (i14 < f89820a) {
            if (i14 >= 1000) {
                int i17 = i14 / 1000;
                return m74208a(i14 - (i17 * 1000), bArr, m74210c(i17, bArr, i15));
            }
            if (i14 >= 10) {
                return m74210c(i14, bArr, i15);
            }
            int i18 = i15 + 1;
            bArr[i15] = (byte) (i14 + 48);
            return i18;
        }
        int i19 = f89821b;
        if (i14 < i19) {
            int i24 = i14 / 1000;
            int i25 = i24 / 1000;
            return m74208a(i14 - (i24 * 1000), bArr, m74208a(i24 - (i25 * 1000), bArr, m74210c(i25, bArr, i15)));
        }
        int i26 = i14 - i19;
        if (i26 >= i19) {
            i26 -= i19;
            i16 = i15 + 1;
            bArr[i15] = 50;
        } else {
            i16 = i15 + 1;
            bArr[i15] = 49;
        }
        return m74212e(i26, bArr, i16);
    }

    /* renamed from: r */
    public static int m74225r(int i14, char[] cArr, int i15) {
        int i16;
        if (i14 < 0) {
            if (i14 == Integer.MIN_VALUE) {
                return m74215h(cArr, i15);
            }
            cArr[i15] = '-';
            i14 = -i14;
            i15++;
        }
        if (i14 < f89820a) {
            if (i14 >= 1000) {
                int i17 = i14 / 1000;
                return m74209b(i14 - (i17 * 1000), cArr, m74211d(i17, cArr, i15));
            }
            if (i14 >= 10) {
                return m74211d(i14, cArr, i15);
            }
            cArr[i15] = (char) (i14 + 48);
            return i15 + 1;
        }
        int i18 = f89821b;
        if (i14 < i18) {
            int i19 = i14 / 1000;
            int i24 = i19 / 1000;
            return m74209b(i14 - (i19 * 1000), cArr, m74209b(i19 - (i24 * 1000), cArr, m74211d(i24, cArr, i15)));
        }
        int i25 = i14 - i18;
        if (i25 >= i18) {
            i25 -= i18;
            i16 = i15 + 1;
            cArr[i15] = '2';
        } else {
            i16 = i15 + 1;
            cArr[i15] = '1';
        }
        return m74213f(i25, cArr, i16);
    }

    /* renamed from: s */
    public static int m74226s(long j14, byte[] bArr, int i14) {
        int iM74212e;
        if (j14 < 0) {
            if (j14 > f89823d) {
                return m74224q((int) j14, bArr, i14);
            }
            if (j14 == Long.MIN_VALUE) {
                return m74216i(bArr, i14);
            }
            bArr[i14] = 45;
            j14 = -j14;
            i14++;
        } else if (j14 <= f89824e) {
            return m74224q((int) j14, bArr, i14);
        }
        long j15 = f89822c;
        long j16 = j14 / j15;
        long j17 = j14 - (j16 * j15);
        if (j16 < j15) {
            iM74212e = m74218k((int) j16, bArr, i14);
        } else {
            long j18 = j16 / j15;
            int iM74210c = m74210c((int) j18, bArr, i14);
            iM74212e = m74212e((int) (j16 - (j15 * j18)), bArr, iM74210c);
        }
        return m74212e((int) j17, bArr, iM74212e);
    }

    /* renamed from: t */
    public static int m74227t(long j14, char[] cArr, int i14) {
        int iM74213f;
        if (j14 < 0) {
            if (j14 > f89823d) {
                return m74225r((int) j14, cArr, i14);
            }
            if (j14 == Long.MIN_VALUE) {
                return m74217j(cArr, i14);
            }
            cArr[i14] = '-';
            j14 = -j14;
            i14++;
        } else if (j14 <= f89824e) {
            return m74225r((int) j14, cArr, i14);
        }
        long j15 = f89822c;
        long j16 = j14 / j15;
        long j17 = j14 - (j16 * j15);
        if (j16 < j15) {
            iM74213f = m74219l((int) j16, cArr, i14);
        } else {
            long j18 = j16 / j15;
            int iM74211d = m74211d((int) j18, cArr, i14);
            iM74213f = m74213f((int) (j16 - (j15 * j18)), cArr, iM74211d);
        }
        return m74213f((int) j17, cArr, iM74213f);
    }

    /* renamed from: u */
    public static String m74228u(double d14) {
        return Double.toString(d14);
    }

    /* renamed from: v */
    public static String m74229v(float f14) {
        return Float.toString(f14);
    }

    /* renamed from: w */
    public static String m74230w(int i14) {
        String[] strArr = f89828i;
        if (i14 < strArr.length) {
            if (i14 >= 0) {
                return strArr[i14];
            }
            int i15 = (-i14) - 1;
            String[] strArr2 = f89829j;
            if (i15 < strArr2.length) {
                return strArr2[i15];
            }
        }
        return Integer.toString(i14);
    }

    /* renamed from: x */
    public static String m74231x(long j14) {
        return (j14 > 2147483647L || j14 < -2147483648L) ? Long.toString(j14) : m74230w((int) j14);
    }
}
