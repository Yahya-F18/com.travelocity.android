package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzarv {
    private static final zzarv zza = new zzarv(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzarv(int i14, int[] iArr, Object[] objArr, boolean z14) {
        this.zze = -1;
        this.zzb = i14;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z14;
    }

    public static zzarv zza() {
        return zza;
    }

    public static zzarv zzb() {
        return new zzarv(0, new int[8], new Object[8], true);
    }

    public static zzarv zzc(zzarv zzarvVar, zzarv zzarvVar2) {
        int i14 = zzarvVar.zzb + zzarvVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzarvVar.zzc, i14);
        System.arraycopy(zzarvVar2.zzc, 0, iArrCopyOf, zzarvVar.zzb, zzarvVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzarvVar.zzd, i14);
        System.arraycopy(zzarvVar2.zzd, 0, objArrCopyOf, zzarvVar.zzb, zzarvVar2.zzb);
        return new zzarv(i14, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zzm(int i14) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzarv)) {
            return false;
        }
        zzarv zzarvVar = (zzarv) obj;
        int i14 = this.zzb;
        if (i14 == zzarvVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzarvVar.zzc;
            int i15 = 0;
            while (true) {
                if (i15 >= i14) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzarvVar.zzd;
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
        int i15 = i14 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i16 = 17;
        for (int i17 = 0; i17 < i14; i17++) {
            i16 = (i16 * 31) + iArr[i17];
        }
        int i18 = ((i15 * 31) + i16) * 31;
        Object[] objArr = this.zzd;
        int i19 = this.zzb;
        for (int i24 = 0; i24 < i19; i24++) {
            iHashCode = (iHashCode * 31) + objArr[i24].hashCode();
        }
        return i18 + iHashCode;
    }

    public final void zzd() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zze() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzf(zzash zzashVar) throws IOException {
        for (int i14 = 0; i14 < this.zzb; i14++) {
            zzashVar.zzv(this.zzc[i14] >>> 3, this.zzd[i14]);
        }
    }

    public final void zzg(zzash zzashVar) throws IOException {
        if (this.zzb != 0) {
            for (int i14 = 0; i14 < this.zzb; i14++) {
                int i15 = this.zzc[i14];
                Object obj = this.zzd[i14];
                int i16 = i15 & 7;
                int i17 = i15 >>> 3;
                if (i16 == 0) {
                    zzashVar.zzc(i17, ((Long) obj).longValue());
                } else if (i16 == 1) {
                    zzashVar.zzj(i17, ((Long) obj).longValue());
                } else if (i16 == 2) {
                    zzashVar.zzn(i17, (zzaok) obj);
                } else if (i16 == 3) {
                    zzashVar.zzt(i17);
                    ((zzarv) obj).zzg(zzashVar);
                    zzashVar.zzu(i17);
                } else {
                    if (i16 != 5) {
                        throw new RuntimeException(new zzapz("Protocol message tag had invalid wire type."));
                    }
                    zzashVar.zzk(i17, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int zzh() {
        int i14 = this.zze;
        if (i14 != -1) {
            return i14;
        }
        int iZzz = 0;
        for (int i15 = 0; i15 < this.zzb; i15++) {
            int i16 = this.zzc[i15] >>> 3;
            zzaok zzaokVar = (zzaok) this.zzd[i15];
            int iZzz2 = zzaot.zzz(8);
            int iZzz3 = zzaot.zzz(16) + zzaot.zzz(i16);
            int iZzz4 = zzaot.zzz(24);
            int iZzc = zzaokVar.zzc();
            iZzz += iZzz2 + iZzz2 + iZzz3 + iZzz4 + zzaot.zzz(iZzc) + iZzc;
        }
        this.zze = iZzz;
        return iZzz;
    }

    public final int zzi() {
        int iZzz;
        int iZzA;
        int iZzz2;
        int i14 = this.zze;
        if (i14 != -1) {
            return i14;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.zzb; i16++) {
            int i17 = this.zzc[i16];
            int i18 = i17 >>> 3;
            int i19 = i17 & 7;
            if (i19 != 0) {
                if (i19 == 1) {
                    ((Long) this.zzd[i16]).getClass();
                    iZzz2 = zzaot.zzz(i18 << 3) + 8;
                } else if (i19 == 2) {
                    int i24 = i18 << 3;
                    zzaok zzaokVar = (zzaok) this.zzd[i16];
                    int iZzz3 = zzaot.zzz(i24);
                    int iZzc = zzaokVar.zzc();
                    iZzz2 = iZzz3 + zzaot.zzz(iZzc) + iZzc;
                } else if (i19 == 3) {
                    int iZzz4 = zzaot.zzz(i18 << 3);
                    iZzz = iZzz4 + iZzz4;
                    iZzA = ((zzarv) this.zzd[i16]).zzi();
                } else {
                    if (i19 != 5) {
                        throw new IllegalStateException(new zzapz("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i16]).getClass();
                    iZzz2 = zzaot.zzz(i18 << 3) + 4;
                }
                i15 += iZzz2;
            } else {
                int i25 = i18 << 3;
                long jLongValue = ((Long) this.zzd[i16]).longValue();
                iZzz = zzaot.zzz(i25);
                iZzA = zzaot.zzA(jLongValue);
            }
            iZzz2 = iZzz + iZzA;
            i15 += iZzz2;
        }
        this.zze = i15;
        return i15;
    }

    public final void zzj(StringBuilder sb4, int i14) {
        for (int i15 = 0; i15 < this.zzb; i15++) {
            zzaqw.zzb(sb4, i14, String.valueOf(this.zzc[i15] >>> 3), this.zzd[i15]);
        }
    }

    public final void zzk(int i14, Object obj) {
        zze();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i15 = this.zzb;
        iArr[i15] = i14;
        this.zzd[i15] = obj;
        this.zzb = i15 + 1;
    }

    public final zzarv zzl(zzarv zzarvVar) {
        if (zzarvVar.equals(zza)) {
            return this;
        }
        zze();
        int i14 = this.zzb + zzarvVar.zzb;
        zzm(i14);
        System.arraycopy(zzarvVar.zzc, 0, this.zzc, this.zzb, zzarvVar.zzb);
        System.arraycopy(zzarvVar.zzd, 0, this.zzd, this.zzb, zzarvVar.zzb);
        this.zzb = i14;
        return this;
    }

    private zzarv() {
        this(0, new int[8], new Object[8], true);
    }
}
