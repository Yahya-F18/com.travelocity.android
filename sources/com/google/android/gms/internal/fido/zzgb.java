package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
final class zzgb {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgb(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i14 = 0; i14 < cArr.length; i14++) {
            char c14 = cArr[i14];
            boolean z14 = true;
            zzbm.zzd(c14 < 128, "Non-ASCII character: %s", c14);
            if (bArr[c14] != -1) {
                z14 = false;
            }
            zzbm.zzd(z14, "Duplicate character: %s", c14);
            bArr[c14] = (byte) i14;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgb) {
            zzgb zzgbVar = (zzgb) obj;
            if (this.zzh == zzgbVar.zzh && Arrays.equals(this.zzf, zzgbVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzh ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i14) {
        return this.zzf[i14];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final zzgb zzb() {
        int i14;
        boolean z14;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            char[] cArr = this.zzf;
            if (i16 >= cArr.length) {
                return this;
            }
            if (zzba.zza(cArr[i16])) {
                int i17 = 0;
                while (true) {
                    if (i17 >= cArr.length) {
                        z14 = false;
                        break;
                    }
                    char c14 = cArr[i17];
                    if (c14 >= 'A' && c14 <= 'Z') {
                        z14 = true;
                        break;
                    }
                    i17++;
                }
                zzbm.zzf(!z14, "Cannot call upperCase() on a mixed-case alphabet");
                char[] cArr2 = new char[this.zzf.length];
                while (true) {
                    char[] cArr3 = this.zzf;
                    if (i15 >= cArr3.length) {
                        break;
                    }
                    char c15 = cArr3[i15];
                    if (zzba.zza(c15)) {
                        c15 ^= 32;
                    }
                    cArr2[i15] = (char) c15;
                    i15++;
                }
                zzgb zzgbVar = new zzgb(this.zze.concat(".upperCase()"), cArr2);
                if (!this.zzh || zzgbVar.zzh) {
                    return zzgbVar;
                }
                byte[] bArr = zzgbVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (i14 = 65; i14 <= 90; i14++) {
                    int i18 = i14 | 32;
                    byte[] bArr2 = zzgbVar.zzg;
                    byte b14 = bArr2[i14];
                    byte b15 = bArr2[i18];
                    if (b14 == -1) {
                        bArrCopyOf[i14] = b15;
                    } else {
                        char c16 = (char) i14;
                        char c17 = (char) i18;
                        if (b15 != -1) {
                            throw new IllegalStateException(zzbo.zza("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c16), Character.valueOf(c17)));
                        }
                        bArrCopyOf[i18] = b14;
                    }
                }
                return new zzgb(zzgbVar.zze.concat(".ignoreCase()"), zzgbVar.zzf, bArrCopyOf, true);
            }
            i16++;
        }
    }

    public final boolean zzc(char c14) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    private zzgb(String str, char[] cArr, byte[] bArr, boolean z14) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZzb = zzgh.zzb(length, RoundingMode.UNNECESSARY);
            this.zzb = iZzb;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZzb);
            int i14 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i14;
            this.zzd = iZzb >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i14];
            for (int i15 = 0; i15 < this.zzd; i15++) {
                zArr[zzgh.zza(i15 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = z14;
        } catch (ArithmeticException e14) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e14);
        }
    }
}
