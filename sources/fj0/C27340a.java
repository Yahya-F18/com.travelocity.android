package fj0;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: LongStringUtils.java */
/* renamed from: fj0.a */
/* loaded from: classes17.dex */
public class C27340a {

    /* renamed from: a */
    public static final byte[] f100546a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: a */
    public static byte[] m81259a(int i14) {
        if (i14 > 16) {
            i14 = 32;
        } else if (i14 < 16) {
            i14 = 16;
        }
        return new byte[i14];
    }

    /* renamed from: b */
    public static void m81260b(long j14, int i14, int i15, byte[] bArr) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j14) >>> 2;
        Arrays.fill(bArr, i14, (i15 - 16) + i14 + iNumberOfLeadingZeros, (byte) 48);
        for (int i16 = 0; i16 < 16 - iNumberOfLeadingZeros; i16++) {
            bArr[((i14 + i15) - 1) - i16] = f100546a[(int) (15 & j14)];
            j14 >>>= 4;
        }
    }

    /* renamed from: c */
    public static NumberFormatException m81261c(CharSequence charSequence) {
        return new NumberFormatException(String.format("String value %s exceeds range of unsigned long.", charSequence));
    }

    /* renamed from: d */
    public static long m81262d(String str) throws NumberFormatException {
        int i14;
        if (str == null) {
            throw new NumberFormatException("s can't be null");
        }
        int length = str.length();
        if (length <= 0) {
            throw new NumberFormatException("Empty input string");
        }
        int i15 = 0;
        if (str.charAt(0) == '-') {
            throw new NumberFormatException(String.format("Illegal leading minus sign on unsigned string %s.", str));
        }
        if (length <= 18) {
            return Long.parseLong(str);
        }
        if (length > 20) {
            throw m81261c(str);
        }
        int i16 = 0;
        long j14 = 0;
        while (true) {
            i14 = length - 1;
            if (i15 >= i14) {
                break;
            }
            int iDigit = Character.digit(str.charAt(i15), 10);
            i16 |= iDigit;
            j14 = (j14 * 10) + iDigit;
            i15++;
        }
        int iDigit2 = Character.digit(str.charAt(i14), 10);
        if ((i16 | iDigit2) < 0) {
            throw new NumberFormatException("Illegal character in " + str);
        }
        if (j14 > 1844674407370955161L) {
            throw m81261c(str);
        }
        long j15 = j14 * 10;
        long j16 = iDigit2 + j15;
        if (j15 >= 0 || j16 < 0) {
            return j16;
        }
        throw m81261c(str);
    }

    /* renamed from: e */
    public static String m81263e(long j14, int i14) {
        byte[] bArrM81259a = m81259a(i14);
        m81260b(j14, 0, bArrM81259a.length, bArrM81259a);
        return new String(bArrM81259a, StandardCharsets.US_ASCII);
    }

    /* renamed from: f */
    public static String m81264f(long j14, long j15, int i14) {
        if (i14 <= 16) {
            return m81263e(j15, i14);
        }
        byte[] bArrM81259a = m81259a(i14);
        m81260b(j14, 0, 16, bArrM81259a);
        m81260b(j15, 16, 16, bArrM81259a);
        return new String(bArrM81259a, StandardCharsets.US_ASCII);
    }
}
