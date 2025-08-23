package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbal implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbaw zzb;

    public zzbal(zzbaw zzbawVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbawVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaxs zzaxsVar = this.zza;
        this.zzb.zzk().zzc(zzaxsVar.zzh(), zzaxsVar.zzi());
    }
}
