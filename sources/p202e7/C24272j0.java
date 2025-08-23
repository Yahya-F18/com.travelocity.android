package p202e7;

import androidx.media3.common.util.C4212y;

/* compiled from: TsUtil.java */
/* renamed from: e7.j0 */
/* loaded from: classes12.dex */
public final class C24272j0 {
    /* renamed from: a */
    public static int m71611a(byte[] bArr, int i14, int i15) {
        while (i14 < i15 && bArr[i14] != 71) {
            i14++;
        }
        return i14;
    }

    /* renamed from: b */
    public static boolean m71612b(byte[] bArr, int i14, int i15, int i16) {
        int i17 = 0;
        for (int i18 = -4; i18 <= 4; i18++) {
            int i19 = (i18 * 188) + i16;
            if (i19 < i14 || i19 >= i15 || bArr[i19] != 71) {
                i17 = 0;
            } else {
                i17++;
                if (i17 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static long m71613c(C4212y c4212y, int i14, int i15) {
        c4212y.m19401U(i14);
        if (c4212y.m19404a() < 5) {
            return -9223372036854775807L;
        }
        int iM19420q = c4212y.m19420q();
        if ((8388608 & iM19420q) != 0 || ((2096896 & iM19420q) >> 8) != i15 || (iM19420q & 32) == 0 || c4212y.m19388H() < 7 || c4212y.m19404a() < 7 || (c4212y.m19388H() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        c4212y.m19415l(bArr, 0, 6);
        return m71614d(bArr);
    }

    /* renamed from: d */
    public static long m71614d(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
