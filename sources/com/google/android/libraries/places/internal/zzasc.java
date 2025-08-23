package com.google.android.libraries.places.internal;

import okio.Utf8;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzasc {
    public static /* synthetic */ boolean zza(byte b14) {
        return b14 >= 0;
    }

    public static /* synthetic */ void zzb(byte b14, byte b15, char[] cArr, int i14) throws zzaqa {
        if (b14 < -62 || zze(b15)) {
            throw new zzaqa("Protocol message had invalid UTF-8.");
        }
        cArr[i14] = (char) (((b14 & 31) << 6) | (b15 & Utf8.REPLACEMENT_BYTE));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[PHI: r2
  0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void zzc(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.android.libraries.places.internal.zzaqa {
        /*
            boolean r0 = zze(r3)
            if (r0 != 0) goto L2c
            r0 = -96
            r1 = -32
            if (r2 != r1) goto Lf
            if (r3 < r0) goto L2c
            r2 = r1
        Lf:
            r1 = -19
            if (r2 != r1) goto L16
            if (r3 >= r0) goto L2c
            r2 = r1
        L16:
            boolean r0 = zze(r4)
            if (r0 != 0) goto L2c
            r2 = r2 & 15
            r3 = r3 & 63
            r4 = r4 & 63
            int r2 = r2 << 12
            int r3 = r3 << 6
            r2 = r2 | r3
            r2 = r2 | r4
            char r2 = (char) r2
            r5[r6] = r2
            return
        L2c:
            com.google.android.libraries.places.internal.zzaqa r2 = new com.google.android.libraries.places.internal.zzaqa
            java.lang.String r3 = "Protocol message had invalid UTF-8."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzasc.zzc(byte, byte, byte, char[], int):void");
    }

    public static /* synthetic */ void zzd(byte b14, byte b15, byte b16, byte b17, char[] cArr, int i14) throws zzaqa {
        if (zze(b15) || (((b14 << 28) + (b15 + 112)) >> 30) != 0 || zze(b16) || zze(b17)) {
            throw new zzaqa("Protocol message had invalid UTF-8.");
        }
        int i15 = ((b14 & 7) << 18) | ((b15 & Utf8.REPLACEMENT_BYTE) << 12) | ((b16 & Utf8.REPLACEMENT_BYTE) << 6) | (b17 & Utf8.REPLACEMENT_BYTE);
        cArr[i14] = (char) ((i15 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        cArr[i14 + 1] = (char) ((i15 & 1023) + Utf8.LOG_SURROGATE_HEADER);
    }

    private static boolean zze(byte b14) {
        return b14 > -65;
    }
}
