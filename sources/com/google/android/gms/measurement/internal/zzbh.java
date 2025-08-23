package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzbh {
    final String zza;
    final String zzb;
    final long zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final Long zzh;
    final Long zzi;
    final Long zzj;
    final Boolean zzk;

    public zzbh(String str, String str2, long j14, long j15, long j16, long j17, Long l14, Long l15, Long l16, Boolean bool) {
        this(str, str2, 0L, 0L, 0L, j16, 0L, null, null, null, null);
    }

    public final zzbh zza(Long l14, Long l15, Boolean bool) {
        return new zzbh(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, l14, l15, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public zzbh(String str, String str2, long j14, long j15, long j16, long j17, long j18, Long l14, Long l15, Long l16, Boolean bool) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkArgument(j14 >= 0);
        Preconditions.checkArgument(j15 >= 0);
        Preconditions.checkArgument(j16 >= 0);
        Preconditions.checkArgument(j18 >= 0);
        this.zza = str;
        this.zzb = str2;
        this.zzc = j14;
        this.zzd = j15;
        this.zze = j16;
        this.zzf = j17;
        this.zzg = j18;
        this.zzh = l14;
        this.zzi = l15;
        this.zzj = l16;
        this.zzk = bool;
    }

    public final zzbh zza(long j14, long j15) {
        return new zzbh(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, j14, Long.valueOf(j15), this.zzi, this.zzj, this.zzk);
    }

    public final zzbh zza(long j14) {
        return new zzbh(this.zza, this.zzb, this.zzc, this.zzd, this.zze, j14, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk);
    }
}
