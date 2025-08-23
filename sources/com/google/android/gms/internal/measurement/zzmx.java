package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzmx {
    private static final zzmx zza = new zzmx(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzmx() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzmx zzc() {
        return zza;
    }

    public static zzmx zzd() {
        return new zzmx();
    }

    private final void zzf() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmx)) {
            return false;
        }
        zzmx zzmxVar = (zzmx) obj;
        int i14 = this.zzb;
        if (i14 == zzmxVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzmxVar.zzc;
            int i15 = 0;
            while (true) {
                if (i15 >= i14) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzmxVar.zzd;
                    int i16 = this.zzb;
                    for (int i17 = 0; i17 < i16; i17++) {
                        if (objArr[i17].equals(objArr2[i17])) {
                        }
                    }
                    return true;
                }
                if (iArr[i15] != iArr2[i15]) {
                    break;
                }
                i15++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i14 = this.zzb;
        int i15 = (i14 + 527) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i16 = 17;
        for (int i17 = 0; i17 < i14; i17++) {
            i16 = (i16 * 31) + iArr[i17];
        }
        int i18 = (i15 + i16) * 31;
        Object[] objArr = this.zzd;
        int i19 = this.zzb;
        for (int i24 = 0; i24 < i19; i24++) {
            iHashCode = (iHashCode * 31) + objArr[i24].hashCode();
        }
        return i18 + iHashCode;
    }

    public final int zza() {
        int iZze;
        int i14 = this.zze;
        if (i14 != -1) {
            return i14;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.zzb; i16++) {
            int i17 = this.zzc[i16];
            int i18 = i17 >>> 3;
            int i19 = i17 & 7;
            if (i19 == 0) {
                iZze = zzjn.zze(i18, ((Long) this.zzd[i16]).longValue());
            } else if (i19 == 1) {
                iZze = zzjn.zza(i18, ((Long) this.zzd[i16]).longValue());
            } else if (i19 == 2) {
                iZze = zzjn.zza(i18, (zziy) this.zzd[i16]);
            } else if (i19 == 3) {
                iZze = (zzjn.zzf(i18) << 1) + ((zzmx) this.zzd[i16]).zza();
            } else {
                if (i19 != 5) {
                    throw new IllegalStateException(zzkp.zza());
                }
                iZze = zzjn.zzb(i18, ((Integer) this.zzd[i16]).intValue());
            }
            i15 += iZze;
        }
        this.zze = i15;
        return i15;
    }

    public final int zzb() {
        int i14 = this.zze;
        if (i14 != -1) {
            return i14;
        }
        int iZzb = 0;
        for (int i15 = 0; i15 < this.zzb; i15++) {
            iZzb += zzjn.zzb(this.zzc[i15] >>> 3, (zziy) this.zzd[i15]);
        }
        this.zze = iZzb;
        return iZzb;
    }

    public final void zze() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    private zzmx(int i14, int[] iArr, Object[] objArr, boolean z14) {
        this.zze = -1;
        this.zzb = i14;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z14;
    }

    public final void zzb(zznl zznlVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zznlVar.zza() == 1) {
            for (int i14 = 0; i14 < this.zzb; i14++) {
                zza(this.zzc[i14], this.zzd[i14], zznlVar);
            }
            return;
        }
        for (int i15 = this.zzb - 1; i15 >= 0; i15--) {
            zza(this.zzc[i15], this.zzd[i15], zznlVar);
        }
    }

    public final zzmx zza(zzmx zzmxVar) {
        if (zzmxVar.equals(zza)) {
            return this;
        }
        zzf();
        int i14 = this.zzb + zzmxVar.zzb;
        zza(i14);
        System.arraycopy(zzmxVar.zzc, 0, this.zzc, this.zzb, zzmxVar.zzb);
        System.arraycopy(zzmxVar.zzd, 0, this.zzd, this.zzb, zzmxVar.zzb);
        this.zzb = i14;
        return this;
    }

    public static zzmx zza(zzmx zzmxVar, zzmx zzmxVar2) {
        int i14 = zzmxVar.zzb + zzmxVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzmxVar.zzc, i14);
        System.arraycopy(zzmxVar2.zzc, 0, iArrCopyOf, zzmxVar.zzb, zzmxVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzmxVar.zzd, i14);
        System.arraycopy(zzmxVar2.zzd, 0, objArrCopyOf, zzmxVar.zzb, zzmxVar2.zzb);
        return new zzmx(i14, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zza(int i14) {
        int[] iArr = this.zzc;
        if (i14 > iArr.length) {
            int i15 = this.zzb;
            int i16 = i15 + (i15 / 2);
            if (i16 >= i14) {
                i14 = i16;
            }
            if (i14 < 8) {
                i14 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i14);
            this.zzd = Arrays.copyOf(this.zzd, i14);
        }
    }

    public final void zza(StringBuilder sb4, int i14) {
        for (int i15 = 0; i15 < this.zzb; i15++) {
            zzlr.zza(sb4, i14, String.valueOf(this.zzc[i15] >>> 3), this.zzd[i15]);
        }
    }

    public final void zza(int i14, Object obj) {
        zzf();
        zza(this.zzb + 1);
        int[] iArr = this.zzc;
        int i15 = this.zzb;
        iArr[i15] = i14;
        this.zzd[i15] = obj;
        this.zzb = i15 + 1;
    }

    public final void zza(zznl zznlVar) throws IOException {
        if (zznlVar.zza() == 2) {
            for (int i14 = this.zzb - 1; i14 >= 0; i14--) {
                zznlVar.zza(this.zzc[i14] >>> 3, this.zzd[i14]);
            }
            return;
        }
        for (int i15 = 0; i15 < this.zzb; i15++) {
            zznlVar.zza(this.zzc[i15] >>> 3, this.zzd[i15]);
        }
    }

    private static void zza(int i14, Object obj, zznl zznlVar) throws IOException {
        int i15 = i14 >>> 3;
        int i16 = i14 & 7;
        if (i16 == 0) {
            zznlVar.zzb(i15, ((Long) obj).longValue());
            return;
        }
        if (i16 == 1) {
            zznlVar.zza(i15, ((Long) obj).longValue());
            return;
        }
        if (i16 == 2) {
            zznlVar.zza(i15, (zziy) obj);
            return;
        }
        if (i16 != 3) {
            if (i16 == 5) {
                zznlVar.zzb(i15, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzkp.zza());
        }
        if (zznlVar.zza() == 1) {
            zznlVar.zzb(i15);
            ((zzmx) obj).zzb(zznlVar);
            zznlVar.zza(i15);
        } else {
            zznlVar.zza(i15);
            ((zzmx) obj).zzb(zznlVar);
            zznlVar.zzb(i15);
        }
    }
}
