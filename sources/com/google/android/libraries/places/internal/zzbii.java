package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbii implements Runnable {
    final /* synthetic */ zzbjd zza;

    public zzbii(zzbjd zzbjdVar) {
        this.zza = zzbjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbjd zzbjdVar = this.zza;
        if (zzbjdVar.zzac()) {
            return;
        }
        zzbjdVar.zzX().zzd();
    }
}
