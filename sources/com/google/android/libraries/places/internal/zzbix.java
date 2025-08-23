package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbix implements Runnable {
    final /* synthetic */ zzbjb zza;
    final /* synthetic */ zzbja zzb;

    public zzbix(zzbja zzbjaVar, zzbjb zzbjbVar) {
        this.zza = zzbjbVar;
        this.zzb = zzbjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb.zzq(this.zza);
    }
}
