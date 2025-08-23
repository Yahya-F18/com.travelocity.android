package com.google.android.gms.internal.auth;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzhn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhl zzb;

    static {
        if (zzhj.zzu() && zzhj.zzv()) {
            int i14 = zzds.zza;
        }
        zzb = new zzhm();
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i14, int i15) {
        int i16 = i15 - i14;
        byte b14 = bArr[i14 - 1];
        if (i16 == 0) {
            if (b14 > -12) {
                return -1;
            }
            return b14;
        }
        if (i16 == 1) {
            byte b15 = bArr[i14];
            if (b14 > -12 || b15 > -65) {
                return -1;
            }
            return (b15 << 8) ^ b14;
        }
        if (i16 != 2) {
            throw new AssertionError();
        }
        byte b16 = bArr[i14];
        byte b17 = bArr[i14 + 1];
        if (b14 > -12 || b16 > -65 || b17 > -65) {
            return -1;
        }
        return (b17 << 16) ^ ((b16 << 8) ^ b14);
    }

    public static boolean zzb(byte[] bArr) {
        return zzb.zzb(bArr, 0, bArr.length);
    }

    public static boolean zzc(byte[] bArr, int i14, int i15) {
        return zzb.zzb(bArr, i14, i15);
    }
}
