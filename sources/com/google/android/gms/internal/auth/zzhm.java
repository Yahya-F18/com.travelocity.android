package com.google.android.gms.internal.auth;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzhm extends zzhl {
    @Override // com.google.android.gms.internal.auth.zzhl
    public final int zza(int i14, byte[] bArr, int i15, int i16) {
        while (i15 < i16 && bArr[i15] >= 0) {
            i15++;
        }
        if (i15 >= i16) {
            return 0;
        }
        while (i15 < i16) {
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 >= 0) {
                i15 = i17;
            } else {
                if (b14 < -32) {
                    if (i17 >= i16) {
                        return b14;
                    }
                    if (b14 >= -62) {
                        i15 += 2;
                        if (bArr[i17] > -65) {
                        }
                    }
                    return -1;
                }
                if (b14 >= -16) {
                    if (i17 >= i16 - 2) {
                        return zzhn.zza(bArr, i17, i16);
                    }
                    int i18 = i15 + 2;
                    byte b15 = bArr[i17];
                    if (b15 <= -65 && (((b14 << 28) + (b15 + 112)) >> 30) == 0) {
                        int i19 = i15 + 3;
                        if (bArr[i18] <= -65) {
                            i15 += 4;
                            if (bArr[i19] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i17 >= i16 - 1) {
                    return zzhn.zza(bArr, i17, i16);
                }
                int i24 = i15 + 2;
                byte b16 = bArr[i17];
                if (b16 > -65 || (b14 == -32 && b16 < -96)) {
                    return -1;
                }
                if (b14 == -19 && b16 >= -96) {
                    return -1;
                }
                i15 += 3;
                if (bArr[i24] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
