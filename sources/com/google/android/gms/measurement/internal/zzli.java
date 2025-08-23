package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzli implements Runnable {
    private final /* synthetic */ zzjj zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ boolean zzc;
    private final /* synthetic */ zzju zzd;

    public zzli(zzju zzjuVar, zzjj zzjjVar, long j14, boolean z14) {
        this.zza = zzjjVar;
        this.zzb = j14;
        this.zzc = z14;
        this.zzd = zzjuVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.zzd.zza(this.zza);
        zzju.zza(this.zzd, this.zza, this.zzb, false, this.zzc);
    }
}
