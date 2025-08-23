package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbat implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzawq zzb;
    final /* synthetic */ zzbav zzc;

    public zzbat(zzbav zzbavVar, zzaxs zzaxsVar, zzawq zzawqVar) {
        this.zza = zzaxsVar;
        this.zzb = zzawqVar;
        this.zzc = zzbavVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzf().zzc(this.zza, this.zzb);
    }
}
