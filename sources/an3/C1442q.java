package an3;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: Poly1305.java */
/* renamed from: an3.q */
/* loaded from: classes10.dex */
public class C1442q {
    /* renamed from: a */
    public static byte[] m4571a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jM4573c = m4573c(bArr, 0, 0) & 67108863;
        int i14 = 3;
        int i15 = 2;
        long jM4573c2 = m4573c(bArr, 3, 2) & 67108611;
        long jM4573c3 = m4573c(bArr, 6, 4) & 67092735;
        long jM4573c4 = m4573c(bArr, 9, 6) & 66076671;
        long jM4573c5 = m4573c(bArr, 12, 8) & 1048575;
        long j14 = jM4573c2 * 5;
        long j15 = jM4573c3 * 5;
        long j16 = jM4573c4 * 5;
        long j17 = jM4573c5 * 5;
        byte[] bArr3 = new byte[17];
        long j18 = 0;
        int i16 = 0;
        long j19 = 0;
        long j24 = 0;
        long j25 = 0;
        long j26 = 0;
        while (i16 < bArr2.length) {
            m4572b(bArr3, bArr2, i16);
            long jM4573c6 = j26 + m4573c(bArr3, 0, 0);
            long jM4573c7 = j18 + m4573c(bArr3, i14, i15);
            long jM4573c8 = j19 + m4573c(bArr3, 6, 4);
            long jM4573c9 = j24 + m4573c(bArr3, 9, 6);
            long j27 = jM4573c2;
            long jM4573c10 = j25 + (m4573c(bArr3, 12, 8) | (bArr3[16] << 24));
            long j28 = (jM4573c6 * jM4573c) + (jM4573c7 * j17) + (jM4573c8 * j16) + (jM4573c9 * j15) + (jM4573c10 * j14);
            long j29 = (jM4573c6 * j27) + (jM4573c7 * jM4573c) + (jM4573c8 * j17) + (jM4573c9 * j16) + (jM4573c10 * j15);
            long j34 = (jM4573c6 * jM4573c3) + (jM4573c7 * j27) + (jM4573c8 * jM4573c) + (jM4573c9 * j17) + (jM4573c10 * j16);
            long j35 = (jM4573c6 * jM4573c4) + (jM4573c7 * jM4573c3) + (jM4573c8 * j27) + (jM4573c9 * jM4573c) + (jM4573c10 * j17);
            long j36 = (jM4573c6 * jM4573c5) + (jM4573c7 * jM4573c4) + (jM4573c8 * jM4573c3) + (jM4573c9 * j27) + (jM4573c10 * jM4573c);
            long j37 = j29 + (j28 >> 26);
            long j38 = j34 + (j37 >> 26);
            j19 = j38 & 67108863;
            long j39 = j35 + (j38 >> 26);
            j24 = j39 & 67108863;
            long j44 = j36 + (j39 >> 26);
            j25 = j44 & 67108863;
            long j45 = (j28 & 67108863) + ((j44 >> 26) * 5);
            j26 = j45 & 67108863;
            j18 = (j37 & 67108863) + (j45 >> 26);
            i16 += 16;
            jM4573c2 = j27;
            i14 = 3;
            i15 = 2;
        }
        long j46 = j19 + (j18 >> 26);
        long j47 = j46 & 67108863;
        long j48 = j24 + (j46 >> 26);
        long j49 = j48 & 67108863;
        long j54 = j25 + (j48 >> 26);
        long j55 = j54 & 67108863;
        long j56 = j26 + ((j54 >> 26) * 5);
        long j57 = j56 & 67108863;
        long j58 = (j18 & 67108863) + (j56 >> 26);
        long j59 = j57 + 5;
        long j64 = j59 & 67108863;
        long j65 = (j59 >> 26) + j58;
        long j66 = j47 + (j65 >> 26);
        long j67 = j49 + (j66 >> 26);
        long j68 = j67 & 67108863;
        long j69 = (j55 + (j67 >> 26)) - 67108864;
        long j74 = j69 >> 63;
        long j75 = j57 & j74;
        long j76 = j58 & j74;
        long j77 = j47 & j74;
        long j78 = j49 & j74;
        long j79 = j55 & j74;
        long j84 = ~j74;
        long j85 = (j65 & 67108863 & j84) | j76;
        long j86 = (j66 & 67108863 & j84) | j77;
        long j87 = (j68 & j84) | j78;
        long j88 = j79 | (j69 & j84);
        long j89 = (j75 | (j64 & j84) | (j85 << 26)) & 4294967295L;
        long j94 = ((j85 >> 6) | (j86 << 20)) & 4294967295L;
        long j95 = ((j86 >> 12) | (j87 << 14)) & 4294967295L;
        long j96 = ((j87 >> 18) | (j88 << 8)) & 4294967295L;
        long jM4574d = j89 + m4574d(bArr, 16);
        long j97 = jM4574d & 4294967295L;
        long jM4574d2 = j94 + m4574d(bArr, 20) + (jM4574d >> 32);
        long j98 = jM4574d2 & 4294967295L;
        long jM4574d3 = j95 + m4574d(bArr, 24) + (jM4574d2 >> 32);
        long j99 = jM4574d3 & 4294967295L;
        long jM4574d4 = (j96 + m4574d(bArr, 28) + (jM4574d3 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m4575e(bArr4, j97, 0);
        m4575e(bArr4, j98, 4);
        m4575e(bArr4, j99, 8);
        m4575e(bArr4, jM4574d4, 12);
        return bArr4;
    }

    /* renamed from: b */
    public static void m4572b(byte[] bArr, byte[] bArr2, int i14) {
        int iMin = Math.min(16, bArr2.length - i14);
        System.arraycopy(bArr2, i14, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    /* renamed from: c */
    public static long m4573c(byte[] bArr, int i14, int i15) {
        return (m4574d(bArr, i14) >> i15) & 67108863;
    }

    /* renamed from: d */
    public static long m4574d(byte[] bArr, int i14) {
        return (((bArr[i14 + 3] & 255) << 24) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16)) & 4294967295L;
    }

    /* renamed from: e */
    public static void m4575e(byte[] bArr, long j14, int i14) {
        int i15 = 0;
        while (i15 < 4) {
            bArr[i14 + i15] = (byte) (255 & j14);
            i15++;
            j14 >>= 8;
        }
    }

    /* renamed from: f */
    public static void m4576f(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!C1432g.m4538b(m4571a(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
