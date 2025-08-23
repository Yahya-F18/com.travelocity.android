package com.google.android.gms.internal.measurement;

import okio.Utf8;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zznc {
    private static boolean zza(byte b14) {
        return b14 > -65;
    }

    public static /* synthetic */ void zza(byte b14, byte b15, byte b16, byte b17, char[] cArr, int i14) throws zzkp {
        if (zza(b15) || (((b14 << 28) + (b15 + 112)) >> 30) != 0 || zza(b16) || zza(b17)) {
            throw zzkp.zzd();
        }
        int i15 = ((b14 & 7) << 18) | ((b15 & Utf8.REPLACEMENT_BYTE) << 12) | ((b16 & Utf8.REPLACEMENT_BYTE) << 6) | (b17 & Utf8.REPLACEMENT_BYTE);
        cArr[i14] = (char) ((i15 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        cArr[i14 + 1] = (char) ((i15 & 1023) + Utf8.LOG_SURROGATE_HEADER);
    }

    public static /* synthetic */ void zza(byte b14, char[] cArr, int i14) {
        cArr[i14] = (char) b14;
    }

    public static /* synthetic */ void zza(byte b14, byte b15, byte b16, char[] cArr, int i14) throws zzkp {
        if (!zza(b15) && ((b14 != -32 || b15 >= -96) && ((b14 != -19 || b15 < -96) && !zza(b16)))) {
            cArr[i14] = (char) (((b14 & 15) << 12) | ((b15 & Utf8.REPLACEMENT_BYTE) << 6) | (b16 & Utf8.REPLACEMENT_BYTE));
            return;
        }
        throw zzkp.zzd();
    }

    public static /* synthetic */ void zza(byte b14, byte b15, char[] cArr, int i14) throws zzkp {
        if (b14 >= -62 && !zza(b15)) {
            cArr[i14] = (char) (((b14 & 31) << 6) | (b15 & Utf8.REPLACEMENT_BYTE));
            return;
        }
        throw zzkp.zzd();
    }
}
