package com.google.android.gms.internal.fido;

import java.math.RoundingMode;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public final class zzgh {
    public static int zza(int i14, int i15, RoundingMode roundingMode) {
        roundingMode.getClass();
        if (i15 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i16 = i14 / i15;
        int i17 = i14 - (i15 * i16);
        if (i17 == 0) {
            return i16;
        }
        int i18 = ((i14 ^ i15) >> 31) | 1;
        switch (zzgg.zza[roundingMode.ordinal()]) {
            case 1:
                zzgi.zza(false);
                return i16;
            case 2:
                return i16;
            case 3:
                if (i18 >= 0) {
                    return i16;
                }
                break;
            case 4:
                break;
            case 5:
                if (i18 <= 0) {
                    return i16;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i17);
                int iAbs2 = iAbs - (Math.abs(i15) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if ((i16 & 1 & (roundingMode != RoundingMode.HALF_EVEN ? 0 : 1)) == 0) {
                            return i16;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i16;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i16 + i18;
    }

    public static int zzb(int i14, RoundingMode roundingMode) {
        if (i14 <= 0) {
            throw new IllegalArgumentException("x (0) must be > 0");
        }
        switch (zzgg.zza[roundingMode.ordinal()]) {
            case 1:
                zzgi.zza(((i14 + (-1)) & i14) == 0);
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i14 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i14);
                return (31 - iNumberOfLeadingZeros) + ((((-1257966797) >>> iNumberOfLeadingZeros) - i14) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i14);
    }
}
