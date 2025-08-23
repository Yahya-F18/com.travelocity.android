package com.google.android.gms.internal.auth;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzdu {
    public static int zza(byte[] bArr, int i14, zzdt zzdtVar) throws zzfb {
        int iZzh = zzh(bArr, i14, zzdtVar);
        int i15 = zzdtVar.zza;
        if (i15 < 0) {
            throw zzfb.zzc();
        }
        if (i15 > bArr.length - iZzh) {
            throw zzfb.zzf();
        }
        if (i15 == 0) {
            zzdtVar.zzc = zzef.zzb;
            return iZzh;
        }
        zzdtVar.zzc = zzef.zzk(bArr, iZzh, i15);
        return iZzh + i15;
    }

    public static int zzb(byte[] bArr, int i14) {
        int i15 = bArr[i14] & 255;
        int i16 = bArr[i14 + 1] & 255;
        int i17 = bArr[i14 + 2] & 255;
        return ((bArr[i14 + 3] & 255) << 24) | (i16 << 8) | i15 | (i17 << 16);
    }

    public static int zzc(zzgi zzgiVar, byte[] bArr, int i14, int i15, int i16, zzdt zzdtVar) throws IOException {
        Object objZzd = zzgiVar.zzd();
        int iZzl = zzl(objZzd, zzgiVar, bArr, i14, i15, i16, zzdtVar);
        zzgiVar.zze(objZzd);
        zzdtVar.zzc = objZzd;
        return iZzl;
    }

    public static int zzd(zzgi zzgiVar, byte[] bArr, int i14, int i15, zzdt zzdtVar) throws IOException {
        Object objZzd = zzgiVar.zzd();
        int iZzm = zzm(objZzd, zzgiVar, bArr, i14, i15, zzdtVar);
        zzgiVar.zze(objZzd);
        zzdtVar.zzc = objZzd;
        return iZzm;
    }

    public static int zze(zzgi zzgiVar, int i14, byte[] bArr, int i15, int i16, zzez zzezVar, zzdt zzdtVar) throws IOException {
        int iZzd = zzd(zzgiVar, bArr, i15, i16, zzdtVar);
        zzezVar.add(zzdtVar.zzc);
        while (iZzd < i16) {
            int iZzh = zzh(bArr, iZzd, zzdtVar);
            if (i14 != zzdtVar.zza) {
                break;
            }
            iZzd = zzd(zzgiVar, bArr, iZzh, i16, zzdtVar);
            zzezVar.add(zzdtVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i14, zzez zzezVar, zzdt zzdtVar) throws IOException {
        zzew zzewVar = (zzew) zzezVar;
        int iZzh = zzh(bArr, i14, zzdtVar);
        int i15 = zzdtVar.zza + iZzh;
        while (iZzh < i15) {
            iZzh = zzh(bArr, iZzh, zzdtVar);
            zzewVar.zze(zzdtVar.zza);
        }
        if (iZzh == i15) {
            return iZzh;
        }
        throw zzfb.zzf();
    }

    public static int zzg(int i14, byte[] bArr, int i15, int i16, zzha zzhaVar, zzdt zzdtVar) throws zzfb {
        if ((i14 >>> 3) == 0) {
            throw zzfb.zza();
        }
        int i17 = i14 & 7;
        if (i17 == 0) {
            int iZzk = zzk(bArr, i15, zzdtVar);
            zzhaVar.zzh(i14, Long.valueOf(zzdtVar.zzb));
            return iZzk;
        }
        if (i17 == 1) {
            zzhaVar.zzh(i14, Long.valueOf(zzn(bArr, i15)));
            return i15 + 8;
        }
        if (i17 == 2) {
            int iZzh = zzh(bArr, i15, zzdtVar);
            int i18 = zzdtVar.zza;
            if (i18 < 0) {
                throw zzfb.zzc();
            }
            if (i18 > bArr.length - iZzh) {
                throw zzfb.zzf();
            }
            if (i18 == 0) {
                zzhaVar.zzh(i14, zzef.zzb);
            } else {
                zzhaVar.zzh(i14, zzef.zzk(bArr, iZzh, i18));
            }
            return iZzh + i18;
        }
        if (i17 != 3) {
            if (i17 != 5) {
                throw zzfb.zza();
            }
            zzhaVar.zzh(i14, Integer.valueOf(zzb(bArr, i15)));
            return i15 + 4;
        }
        int i19 = (i14 & (-8)) | 4;
        zzha zzhaVarZzd = zzha.zzd();
        int i24 = 0;
        while (true) {
            if (i15 >= i16) {
                break;
            }
            int iZzh2 = zzh(bArr, i15, zzdtVar);
            i24 = zzdtVar.zza;
            if (i24 == i19) {
                i15 = iZzh2;
                break;
            }
            i15 = zzg(i24, bArr, iZzh2, i16, zzhaVarZzd, zzdtVar);
        }
        if (i15 > i16 || i24 != i19) {
            throw zzfb.zzd();
        }
        zzhaVar.zzh(i14, zzhaVarZzd);
        return i15;
    }

    public static int zzh(byte[] bArr, int i14, zzdt zzdtVar) {
        int i15 = i14 + 1;
        byte b14 = bArr[i14];
        if (b14 < 0) {
            return zzi(b14, bArr, i15, zzdtVar);
        }
        zzdtVar.zza = b14;
        return i15;
    }

    public static int zzi(int i14, byte[] bArr, int i15, zzdt zzdtVar) {
        byte b14 = bArr[i15];
        int i16 = i15 + 1;
        int i17 = i14 & 127;
        if (b14 >= 0) {
            zzdtVar.zza = i17 | (b14 << 7);
            return i16;
        }
        int i18 = i17 | ((b14 & Byte.MAX_VALUE) << 7);
        int i19 = i15 + 2;
        byte b15 = bArr[i16];
        if (b15 >= 0) {
            zzdtVar.zza = i18 | (b15 << 14);
            return i19;
        }
        int i24 = i18 | ((b15 & Byte.MAX_VALUE) << 14);
        int i25 = i15 + 3;
        byte b16 = bArr[i19];
        if (b16 >= 0) {
            zzdtVar.zza = i24 | (b16 << 21);
            return i25;
        }
        int i26 = i24 | ((b16 & Byte.MAX_VALUE) << 21);
        int i27 = i15 + 4;
        byte b17 = bArr[i25];
        if (b17 >= 0) {
            zzdtVar.zza = i26 | (b17 << 28);
            return i27;
        }
        int i28 = i26 | ((b17 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i29 = i27 + 1;
            if (bArr[i27] >= 0) {
                zzdtVar.zza = i28;
                return i29;
            }
            i27 = i29;
        }
    }

    public static int zzj(int i14, byte[] bArr, int i15, int i16, zzez zzezVar, zzdt zzdtVar) {
        zzew zzewVar = (zzew) zzezVar;
        int iZzh = zzh(bArr, i15, zzdtVar);
        zzewVar.zze(zzdtVar.zza);
        while (iZzh < i16) {
            int iZzh2 = zzh(bArr, iZzh, zzdtVar);
            if (i14 != zzdtVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzdtVar);
            zzewVar.zze(zzdtVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i14, zzdt zzdtVar) {
        long j14 = bArr[i14];
        int i15 = i14 + 1;
        if (j14 >= 0) {
            zzdtVar.zzb = j14;
            return i15;
        }
        int i16 = i14 + 2;
        byte b14 = bArr[i15];
        long j15 = (j14 & 127) | ((b14 & Byte.MAX_VALUE) << 7);
        int i17 = 7;
        while (b14 < 0) {
            int i18 = i16 + 1;
            i17 += 7;
            j15 |= (r10 & Byte.MAX_VALUE) << i17;
            b14 = bArr[i16];
            i16 = i18;
        }
        zzdtVar.zzb = j15;
        return i16;
    }

    public static int zzl(Object obj, zzgi zzgiVar, byte[] bArr, int i14, int i15, int i16, zzdt zzdtVar) throws IOException {
        int iZzb = ((zzga) zzgiVar).zzb(obj, bArr, i14, i15, i16, zzdtVar);
        zzdtVar.zzc = obj;
        return iZzb;
    }

    public static int zzm(Object obj, zzgi zzgiVar, byte[] bArr, int i14, int i15, zzdt zzdtVar) throws IOException {
        int iZzi = i14 + 1;
        int i16 = bArr[i14];
        if (i16 < 0) {
            iZzi = zzi(i16, bArr, iZzi, zzdtVar);
            i16 = zzdtVar.zza;
        }
        int i17 = iZzi;
        if (i16 < 0 || i16 > i15 - i17) {
            throw zzfb.zzf();
        }
        int i18 = i17 + i16;
        zzgiVar.zzg(obj, bArr, i17, i18, zzdtVar);
        zzdtVar.zzc = obj;
        return i18;
    }

    public static long zzn(byte[] bArr, int i14) {
        return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48) | ((bArr[i14 + 7] & 255) << 56);
    }
}
