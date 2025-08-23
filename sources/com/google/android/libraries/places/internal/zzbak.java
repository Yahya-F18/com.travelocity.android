package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbak implements Runnable {
    final /* synthetic */ zzatk zza;
    final /* synthetic */ zzawq zzb;
    final /* synthetic */ zzbaw zzc;

    public zzbak(zzbaw zzbawVar, zzatk zzatkVar, zzawq zzawqVar) {
        this.zza = zzatkVar;
        this.zzb = zzawqVar;
        this.zzc = zzbawVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzk().zza(this.zza, this.zzb);
    }
}
