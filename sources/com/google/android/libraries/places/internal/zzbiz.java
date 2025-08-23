package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbiz implements Runnable {
    final /* synthetic */ zzbja zza;

    public zzbiz(zzbja zzbjaVar) {
        this.zza = zzbjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbjd zzbjdVar = this.zza.zzb;
        if (zzbjdVar.zzac()) {
            return;
        }
        zzbjdVar.zzX().zzd();
    }
}
