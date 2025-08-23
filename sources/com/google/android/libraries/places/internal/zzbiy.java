package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbiy implements Runnable {
    final /* synthetic */ zzbka zza;
    final /* synthetic */ zzbja zzb;

    public zzbiy(zzbja zzbjaVar, zzbka zzbkaVar) {
        this.zza = zzbkaVar;
        this.zzb = zzbjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzX().zzb(this.zza);
    }
}
