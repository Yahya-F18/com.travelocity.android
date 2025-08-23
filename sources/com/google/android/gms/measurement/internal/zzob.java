package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzob implements Runnable {
    private long zza;
    private long zzb;
    private final /* synthetic */ zzny zzc;

    public zzob(zzny zznyVar, long j14, long j15) {
        this.zzc = zznyVar;
        this.zza = j14;
        this.zzb = j15;
    }

    public static /* synthetic */ void zza(zzob zzobVar) throws IllegalStateException {
        zzny zznyVar = zzobVar.zzc;
        long j14 = zzobVar.zza;
        long j15 = zzobVar.zzb;
        zznyVar.zza.zzv();
        zznyVar.zza.zzj().zzc().zza("Application going to the background");
        zznyVar.zza.zzk().zzn.zza(true);
        zznyVar.zza.zza(true);
        if (!zznyVar.zza.zze().zzx()) {
            zznyVar.zza.zza(false, false, j15);
            zznyVar.zza.zzb.zzb(j15);
        }
        zznyVar.zza.zzj().zzp().zza("Application backgrounded at: timestamp_millis", Long.valueOf(j14));
        zznyVar.zza.zzm().zzao();
        if (zznyVar.zza.zze().zza(zzbn.zzcm)) {
            long jZzc = zznyVar.zza.zzs().zzd(zznyVar.zza.zza().getPackageName(), zznyVar.zza.zze().zzr()) ? 1000L : zznyVar.zza.zze().zzc(zznyVar.zza.zza().getPackageName(), zzbn.zzz);
            zznyVar.zza.zzj().zzq().zza("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jZzc));
            zznyVar.zza.zzo().zza(jZzc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzc.zza.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzoa
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                zzob.zza(this.zza);
            }
        });
    }
}
