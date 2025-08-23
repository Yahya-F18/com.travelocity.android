package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzna {
    private static final zznb zza;

    static {
        if (zzmz.zzc()) {
            zzmz.zzd();
        }
        zza = new zzne();
    }

    public static /* synthetic */ int zza(byte[] bArr, int i14, int i15) {
        byte b14 = bArr[i14 - 1];
        int i16 = i15 - i14;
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

    public static String zzb(byte[] bArr, int i14, int i15) throws zzkp {
        return zza.zza(bArr, i14, i15);
    }

    public static boolean zzc(byte[] bArr, int i14, int i15) {
        return zza.zza(0, bArr, i14, i15) == 0;
    }

    public static int zza(String str, byte[] bArr, int i14, int i15) {
        return zza.zza(str, bArr, i14, i15);
    }

    public static int zza(String str) {
        int length = str.length();
        int i14 = 0;
        int i15 = 0;
        while (i15 < length && str.charAt(i15) < 128) {
            i15++;
        }
        int i16 = length;
        while (true) {
            if (i15 >= length) {
                break;
            }
            char cCharAt = str.charAt(i15);
            if (cCharAt < 2048) {
                i16 += (127 - cCharAt) >>> 31;
                i15++;
            } else {
                int length2 = str.length();
                while (i15 < length2) {
                    char cCharAt2 = str.charAt(i15);
                    if (cCharAt2 < 2048) {
                        i14 += (127 - cCharAt2) >>> 31;
                    } else {
                        i14 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i15) < 65536) {
                                throw new zznd(i15, length2);
                            }
                            i15++;
                        }
                    }
                    i15++;
                }
                i16 += i14;
            }
        }
        if (i16 >= length) {
            return i16;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i16 + 4294967296L));
    }
}
