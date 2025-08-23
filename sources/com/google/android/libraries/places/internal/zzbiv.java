package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbiv implements Runnable {
    final /* synthetic */ zzbin zza;
    final /* synthetic */ zzbjb zzb;
    final /* synthetic */ zzbja zzc;

    public zzbiv(zzbja zzbjaVar, zzbin zzbinVar, zzbjb zzbjbVar) {
        this.zza = zzbinVar;
        this.zzb = zzbjbVar;
        this.zzc = zzbjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zza) {
            zzbin zzbinVar = this.zza;
            if (zzbinVar.zzc) {
                return;
            }
            zzbinVar.zzb();
            zzbja zzbjaVar = this.zzc;
            zzbjaVar.zzb.zzD().execute(new zzbiu(this, this.zzb));
        }
    }
}
