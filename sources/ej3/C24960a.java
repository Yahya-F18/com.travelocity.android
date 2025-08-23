package ej3;

import java.math.BigDecimal;
import java.util.Arrays;

/* compiled from: BigDecimalParser.java */
/* renamed from: ej3.a */
/* loaded from: classes9.dex */
public final class C24960a {

    /* renamed from: a */
    public final char[] f89781a;

    public C24960a(char[] cArr) {
        this.f89781a = cArr;
    }

    /* renamed from: b */
    public static BigDecimal m74125b(String str) {
        return m74126c(str.toCharArray());
    }

    /* renamed from: c */
    public static BigDecimal m74126c(char[] cArr) {
        int length = cArr.length;
        try {
            return length < 500 ? new BigDecimal(cArr) : new C24960a(cArr).m74129e(length / 10);
        } catch (NumberFormatException e14) {
            String message = e14.getMessage();
            if (message == null) {
                message = "Not a valid number representation";
            }
            throw new NumberFormatException("Value \"" + new String(cArr) + "\" can not be represented as `java.math.BigDecimal`, reason: " + message);
        }
    }

    /* renamed from: d */
    public static BigDecimal m74127d(char[] cArr, int i14, int i15) {
        if (i14 > 0 || i15 != cArr.length) {
            cArr = Arrays.copyOfRange(cArr, i14, i15 + i14);
        }
        return m74126c(cArr);
    }

    /* renamed from: a */
    public final int m74128a(int i14, long j14) {
        long j15 = i14 - j14;
        if (j15 <= 2147483647L && j15 >= -2147483648L) {
            return (int) j15;
        }
        throw new NumberFormatException("Scale out of range: " + j15 + " while adjusting scale " + i14 + " to exponent " + j14);
    }

    /* renamed from: e */
    public final BigDecimal m74129e(int i14) throws NumberFormatException {
        int i15;
        BigDecimal bigDecimalM74130f;
        int length = this.f89781a.length;
        int i16 = -1;
        int i17 = -1;
        int iM74128a = 0;
        boolean z14 = false;
        boolean z15 = false;
        int i18 = 0;
        boolean z16 = false;
        for (int i19 = 0; i19 < length; i19++) {
            char c14 = this.f89781a[i19];
            if (c14 != '+') {
                if (c14 == 'E' || c14 == 'e') {
                    if (i16 >= 0) {
                        throw new NumberFormatException("Multiple exponent markers");
                    }
                    i16 = i19;
                } else if (c14 != '-') {
                    if (c14 == '.') {
                        if (i17 >= 0) {
                            throw new NumberFormatException("Multiple decimal points");
                        }
                        i17 = i19;
                    } else if (i17 >= 0 && i16 == -1) {
                        iM74128a++;
                    }
                } else if (i16 >= 0) {
                    if (z15) {
                        throw new NumberFormatException("Multiple signs in exponent");
                    }
                    z15 = true;
                } else {
                    if (z14) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    i18 = i19 + 1;
                    z14 = true;
                    z16 = true;
                }
            } else if (i16 >= 0) {
                if (z15) {
                    throw new NumberFormatException("Multiple signs in exponent");
                }
                z15 = true;
            } else {
                if (z14) {
                    throw new NumberFormatException("Multiple signs in number");
                }
                i18 = i19 + 1;
                z14 = true;
            }
        }
        if (i16 >= 0) {
            i15 = Integer.parseInt(new String(this.f89781a, i16 + 1, (length - i16) - 1));
            iM74128a = m74128a(iM74128a, i15);
            length = i16;
        } else {
            i15 = 0;
        }
        if (i17 >= 0) {
            int i24 = (length - i17) - 1;
            bigDecimalM74130f = m74130f(i18, i17 - i18, i15, i14).add(m74130f(i17 + 1, i24, i15 - i24, i14));
        } else {
            bigDecimalM74130f = m74130f(i18, length - i18, i15, i14);
        }
        if (iM74128a != 0) {
            bigDecimalM74130f = bigDecimalM74130f.setScale(iM74128a);
        }
        return z16 ? bigDecimalM74130f.negate() : bigDecimalM74130f;
    }

    /* renamed from: f */
    public final BigDecimal m74130f(int i14, int i15, int i16, int i17) {
        if (i15 <= i17) {
            return i15 == 0 ? BigDecimal.ZERO : new BigDecimal(this.f89781a, i14, i15).movePointRight(i16);
        }
        int i18 = i15 / 2;
        return m74130f(i14, i18, (i16 + i15) - i18, i17).add(m74130f(i14 + i18, i15 - i18, i16, i17));
    }
}
