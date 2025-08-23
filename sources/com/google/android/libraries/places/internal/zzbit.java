package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbit implements Runnable {
    final /* synthetic */ zzawq zza;
    final /* synthetic */ zzbja zzb;

    public zzbit(zzbja zzbjaVar, zzawq zzawqVar) {
        this.zza = zzawqVar;
        this.zzb = zzbjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzX().zza(this.zza);
    }
}
