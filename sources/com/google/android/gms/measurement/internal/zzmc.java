package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzmc implements Runnable {
    private final /* synthetic */ zzlw zza;
    private final /* synthetic */ long zzb;
    private final /* synthetic */ zzlz zzc;

    public zzmc(zzlz zzlzVar, zzlw zzlwVar, long j14) {
        this.zza = zzlwVar;
        this.zzb = j14;
        this.zzc = zzlzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza(this.zza, false, this.zzb);
        zzlz zzlzVar = this.zzc;
        zzlzVar.zza = null;
        zzlzVar.zzq().zza((zzlw) null);
    }
}
