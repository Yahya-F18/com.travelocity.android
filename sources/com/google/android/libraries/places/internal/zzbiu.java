package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbiu implements Runnable {
    final /* synthetic */ zzbjb zza;
    final /* synthetic */ zzbiv zzb;

    public zzbiu(zzbiv zzbivVar, zzbjb zzbjbVar) {
        this.zza = zzbjbVar;
        this.zzb = zzbivVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzc.zzb.zzq(this.zza);
    }
}
