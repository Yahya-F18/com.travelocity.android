package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbq implements Runnable {
    final /* synthetic */ zzbka zza;
    final /* synthetic */ zzbbu zzb;

    public zzbbq(zzbbu zzbbuVar, zzbka zzbkaVar) {
        this.zza = zzbkaVar;
        this.zzb = zzbbuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zzb(this.zza);
    }
}
