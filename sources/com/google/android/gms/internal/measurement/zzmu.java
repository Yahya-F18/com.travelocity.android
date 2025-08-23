package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
abstract class zzmu<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t14);

    public abstract B zza();

    public abstract T zza(T t14, T t15);

    public abstract void zza(B b14, int i14, int i15);

    public abstract void zza(B b14, int i14, long j14);

    public abstract void zza(B b14, int i14, zziy zziyVar);

    public abstract void zza(B b14, int i14, T t14);

    public abstract void zza(T t14, zznl zznlVar) throws IOException;

    public abstract boolean zza(zzmf zzmfVar);

    public final boolean zza(B b14, zzmf zzmfVar, int i14) throws IOException {
        int iZzd = zzmfVar.zzd();
        int i15 = iZzd >>> 3;
        int i16 = iZzd & 7;
        if (i16 == 0) {
            zzb(b14, i15, zzmfVar.zzl());
            return true;
        }
        if (i16 == 1) {
            zza((zzmu<T, B>) b14, i15, zzmfVar.zzk());
            return true;
        }
        if (i16 == 2) {
            zza((zzmu<T, B>) b14, i15, zzmfVar.zzp());
            return true;
        }
        if (i16 != 3) {
            if (i16 == 4) {
                if (i14 != 0) {
                    return false;
                }
                throw zzkp.zzb();
            }
            if (i16 != 5) {
                throw zzkp.zza();
            }
            zza((zzmu<T, B>) b14, i15, zzmfVar.zzf());
            return true;
        }
        B bZza = zza();
        int i17 = 4 | (i15 << 3);
        int i18 = i14 + 1;
        if (i18 >= zza) {
            throw zzkp.zzh();
        }
        while (zzmfVar.zzc() != Integer.MAX_VALUE && zza((zzmu<T, B>) bZza, zzmfVar, i18)) {
        }
        if (i17 != zzmfVar.zzd()) {
            throw zzkp.zzb();
        }
        zza((zzmu<T, B>) b14, i15, (int) zze(bZza));
        return true;
    }

    public abstract int zzb(T t14);

    public abstract void zzb(B b14, int i14, long j14);

    public abstract void zzb(T t14, zznl zznlVar) throws IOException;

    public abstract void zzb(Object obj, B b14);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t14);

    public abstract T zzd(Object obj);

    public abstract T zze(B b14);

    public abstract void zzf(Object obj);
}
