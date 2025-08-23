package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbs implements Runnable {
    final /* synthetic */ zzawq zza;
    final /* synthetic */ zzbbu zzb;

    public zzbbs(zzbbu zzbbuVar, zzawq zzawqVar) {
        this.zza = zzawqVar;
        this.zzb = zzbbuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zza(this.zza);
    }
}
