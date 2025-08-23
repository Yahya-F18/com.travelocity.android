package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbz implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzbca zzb;

    public zzbbz(zzbca zzbcaVar, boolean z14) {
        this.zza = z14;
        this.zzb = zzbcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza) {
            zzbcg zzbcgVar = this.zzb.zza;
            zzbcgVar.zzf = true;
            if (zzbcgVar.zzi() > 0) {
                zzbcgVar.zzk().m165331f().m165332g();
            }
        }
        this.zzb.zza.zzl(false);
    }
}
