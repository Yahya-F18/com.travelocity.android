package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbam implements Runnable {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbaw zzb;

    public zzbam(zzbaw zzbawVar, Object obj) {
        this.zza = obj;
        this.zzb = zzbawVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzk().zze(this.zza);
    }
}
