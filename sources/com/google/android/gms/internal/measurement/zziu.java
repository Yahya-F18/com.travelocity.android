package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkg;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zziu {
    private static volatile int zza = 100;

    public static double zza(byte[] bArr, int i14) {
        return Double.longBitsToDouble(zzd(bArr, i14));
    }

    public static float zzb(byte[] bArr, int i14) {
        return Float.intBitsToFloat(zzc(bArr, i14));
    }

    public static int zzc(byte[] bArr, int i14) {
        return ((bArr[i14 + 3] & 255) << 24) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16);
    }

    public static int zzd(byte[] bArr, int i14, zzit zzitVar) {
        int i15 = i14 + 1;
        long j14 = bArr[i14];
        if (j14 >= 0) {
            zzitVar.zzb = j14;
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
        zzitVar.zzb = j15;
        return i16;
    }

    public static int zza(byte[] bArr, int i14, zzit zzitVar) throws zzkp {
        int iZzc = zzc(bArr, i14, zzitVar);
        int i15 = zzitVar.zza;
        if (i15 < 0) {
            throw zzkp.zzf();
        }
        if (i15 > bArr.length - iZzc) {
            throw zzkp.zzi();
        }
        if (i15 == 0) {
            zzitVar.zzc = zziy.zza;
            return iZzc;
        }
        zzitVar.zzc = zziy.zza(bArr, iZzc, i15);
        return iZzc + i15;
    }

    public static int zzb(zzme<?> zzmeVar, int i14, byte[] bArr, int i15, int i16, zzkm<?> zzkmVar, zzit zzitVar) throws IOException {
        int iZza = zza(zzmeVar, bArr, i15, i16, zzitVar);
        zzkmVar.add(zzitVar.zzc);
        while (iZza < i16) {
            int iZzc = zzc(bArr, iZza, zzitVar);
            if (i14 != zzitVar.zza) {
                break;
            }
            iZza = zza(zzmeVar, bArr, iZzc, i16, zzitVar);
            zzkmVar.add(zzitVar.zzc);
        }
        return iZza;
    }

    public static int zzc(byte[] bArr, int i14, zzit zzitVar) {
        int i15 = i14 + 1;
        byte b14 = bArr[i14];
        if (b14 < 0) {
            return zza(b14, bArr, i15, zzitVar);
        }
        zzitVar.zza = b14;
        return i15;
    }

    public static long zzd(byte[] bArr, int i14) {
        return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
    }

    public static int zzb(byte[] bArr, int i14, zzit zzitVar) throws zzkp {
        int iZzc = zzc(bArr, i14, zzitVar);
        int i15 = zzitVar.zza;
        if (i15 < 0) {
            throw zzkp.zzf();
        }
        if (i15 == 0) {
            zzitVar.zzc = "";
            return iZzc;
        }
        zzitVar.zzc = zzna.zzb(bArr, iZzc, i15);
        return iZzc + i15;
    }

    public static int zza(int i14, byte[] bArr, int i15, int i16, Object obj, zzlm zzlmVar, zzmu<zzmx, zzmx> zzmuVar, zzit zzitVar) throws IOException {
        if (zzitVar.zzd.zza(zzlmVar, i14 >>> 3) == null) {
            return zza(i14, bArr, i15, i16, zzlq.zzc(obj), zzitVar);
        }
        zzkg.zzb zzbVar = (zzkg.zzb) obj;
        zzbVar.zza();
        zzjw<zzkg.zze> zzjwVar = zzbVar.zzc;
        throw new NoSuchMethodError();
    }

    private static <T> int zza(zzme<T> zzmeVar, byte[] bArr, int i14, int i15, int i16, zzit zzitVar) throws IOException {
        T tZza = zzmeVar.zza();
        int iZza = zza(tZza, zzmeVar, bArr, i14, i15, i16, zzitVar);
        zzmeVar.zzd(tZza);
        zzitVar.zzc = tZza;
        return iZza;
    }

    public static int zza(zzme<?> zzmeVar, int i14, byte[] bArr, int i15, int i16, zzkm<Object> zzkmVar, zzit zzitVar) throws IOException {
        int i17 = (i14 & (-8)) | 4;
        int iZza = zza(zzmeVar, bArr, i15, i16, i17, zzitVar);
        zzkmVar.add(zzitVar.zzc);
        while (iZza < i16) {
            int iZzc = zzc(bArr, iZza, zzitVar);
            if (i14 != zzitVar.zza) {
                break;
            }
            iZza = zza(zzmeVar, bArr, iZzc, i16, i17, zzitVar);
            zzkmVar.add(zzitVar.zzc);
        }
        return iZza;
    }

    public static <T> int zza(zzme<T> zzmeVar, byte[] bArr, int i14, int i15, zzit zzitVar) throws IOException {
        T tZza = zzmeVar.zza();
        int iZza = zza(tZza, zzmeVar, bArr, i14, i15, zzitVar);
        zzmeVar.zzd(tZza);
        zzitVar.zzc = tZza;
        return iZza;
    }

    public static int zza(byte[] bArr, int i14, zzkm<?> zzkmVar, zzit zzitVar) throws IOException {
        zzkh zzkhVar = (zzkh) zzkmVar;
        int iZzc = zzc(bArr, i14, zzitVar);
        int i15 = zzitVar.zza + iZzc;
        while (iZzc < i15) {
            iZzc = zzc(bArr, iZzc, zzitVar);
            zzkhVar.zzd(zzitVar.zza);
        }
        if (iZzc == i15) {
            return iZzc;
        }
        throw zzkp.zzi();
    }

    public static int zza(int i14, byte[] bArr, int i15, int i16, zzmx zzmxVar, zzit zzitVar) throws zzkp {
        if ((i14 >>> 3) == 0) {
            throw zzkp.zzc();
        }
        int i17 = i14 & 7;
        if (i17 == 0) {
            int iZzd = zzd(bArr, i15, zzitVar);
            zzmxVar.zza(i14, Long.valueOf(zzitVar.zzb));
            return iZzd;
        }
        if (i17 == 1) {
            zzmxVar.zza(i14, Long.valueOf(zzd(bArr, i15)));
            return i15 + 8;
        }
        if (i17 == 2) {
            int iZzc = zzc(bArr, i15, zzitVar);
            int i18 = zzitVar.zza;
            if (i18 >= 0) {
                if (i18 > bArr.length - iZzc) {
                    throw zzkp.zzi();
                }
                if (i18 == 0) {
                    zzmxVar.zza(i14, zziy.zza);
                } else {
                    zzmxVar.zza(i14, zziy.zza(bArr, iZzc, i18));
                }
                return iZzc + i18;
            }
            throw zzkp.zzf();
        }
        if (i17 != 3) {
            if (i17 == 5) {
                zzmxVar.zza(i14, Integer.valueOf(zzc(bArr, i15)));
                return i15 + 4;
            }
            throw zzkp.zzc();
        }
        zzmx zzmxVarZzd = zzmx.zzd();
        int i19 = (i14 & (-8)) | 4;
        int i24 = zzitVar.zze + 1;
        zzitVar.zze = i24;
        zza(i24);
        int i25 = 0;
        while (true) {
            if (i15 >= i16) {
                break;
            }
            int iZzc2 = zzc(bArr, i15, zzitVar);
            i25 = zzitVar.zza;
            if (i25 == i19) {
                i15 = iZzc2;
                break;
            }
            i15 = zza(i25, bArr, iZzc2, i16, zzmxVarZzd, zzitVar);
        }
        zzitVar.zze--;
        if (i15 <= i16 && i25 == i19) {
            zzmxVar.zza(i14, zzmxVarZzd);
            return i15;
        }
        throw zzkp.zzg();
    }

    public static int zza(int i14, byte[] bArr, int i15, zzit zzitVar) {
        int i16 = i14 & 127;
        int i17 = i15 + 1;
        byte b14 = bArr[i15];
        if (b14 >= 0) {
            zzitVar.zza = i16 | (b14 << 7);
            return i17;
        }
        int i18 = i16 | ((b14 & Byte.MAX_VALUE) << 7);
        int i19 = i15 + 2;
        byte b15 = bArr[i17];
        if (b15 >= 0) {
            zzitVar.zza = i18 | (b15 << 14);
            return i19;
        }
        int i24 = i18 | ((b15 & Byte.MAX_VALUE) << 14);
        int i25 = i15 + 3;
        byte b16 = bArr[i19];
        if (b16 >= 0) {
            zzitVar.zza = i24 | (b16 << 21);
            return i25;
        }
        int i26 = i24 | ((b16 & Byte.MAX_VALUE) << 21);
        int i27 = i15 + 4;
        byte b17 = bArr[i25];
        if (b17 >= 0) {
            zzitVar.zza = i26 | (b17 << 28);
            return i27;
        }
        int i28 = i26 | ((b17 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i29 = i27 + 1;
            if (bArr[i27] >= 0) {
                zzitVar.zza = i28;
                return i29;
            }
            i27 = i29;
        }
    }

    public static int zza(int i14, byte[] bArr, int i15, int i16, zzkm<?> zzkmVar, zzit zzitVar) {
        zzkh zzkhVar = (zzkh) zzkmVar;
        int iZzc = zzc(bArr, i15, zzitVar);
        zzkhVar.zzd(zzitVar.zza);
        while (iZzc < i16) {
            int iZzc2 = zzc(bArr, iZzc, zzitVar);
            if (i14 != zzitVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzitVar);
            zzkhVar.zzd(zzitVar.zza);
        }
        return iZzc;
    }

    public static <T> int zza(Object obj, zzme<T> zzmeVar, byte[] bArr, int i14, int i15, int i16, zzit zzitVar) throws IOException {
        int i17 = zzitVar.zze + 1;
        zzitVar.zze = i17;
        zza(i17);
        int iZza = ((zzlq) zzmeVar).zza((zzlq) obj, bArr, i14, i15, i16, zzitVar);
        zzitVar.zze--;
        zzitVar.zzc = obj;
        return iZza;
    }

    public static <T> int zza(Object obj, zzme<T> zzmeVar, byte[] bArr, int i14, int i15, zzit zzitVar) throws IOException {
        int iZza = i14 + 1;
        int i16 = bArr[i14];
        if (i16 < 0) {
            iZza = zza(i16, bArr, iZza, zzitVar);
            i16 = zzitVar.zza;
        }
        int i17 = iZza;
        if (i16 >= 0 && i16 <= i15 - i17) {
            int i18 = zzitVar.zze + 1;
            zzitVar.zze = i18;
            zza(i18);
            int i19 = i17 + i16;
            zzmeVar.zza(obj, bArr, i17, i19, zzitVar);
            zzitVar.zze--;
            zzitVar.zzc = obj;
            return i19;
        }
        throw zzkp.zzi();
    }

    public static int zza(int i14, byte[] bArr, int i15, int i16, zzit zzitVar) throws zzkp {
        if ((i14 >>> 3) == 0) {
            throw zzkp.zzc();
        }
        int i17 = i14 & 7;
        if (i17 == 0) {
            return zzd(bArr, i15, zzitVar);
        }
        if (i17 == 1) {
            return i15 + 8;
        }
        if (i17 == 2) {
            return zzc(bArr, i15, zzitVar) + zzitVar.zza;
        }
        if (i17 != 3) {
            if (i17 == 5) {
                return i15 + 4;
            }
            throw zzkp.zzc();
        }
        int i18 = (i14 & (-8)) | 4;
        int i19 = 0;
        while (i15 < i16) {
            i15 = zzc(bArr, i15, zzitVar);
            i19 = zzitVar.zza;
            if (i19 == i18) {
                break;
            }
            i15 = zza(i19, bArr, i15, i16, zzitVar);
        }
        if (i15 > i16 || i19 != i18) {
            throw zzkp.zzg();
        }
        return i15;
    }

    private static void zza(int i14) throws zzkp {
        if (i14 >= zza) {
            throw zzkp.zzh();
        }
    }
}
