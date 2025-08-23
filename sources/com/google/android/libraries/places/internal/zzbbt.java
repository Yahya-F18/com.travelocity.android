package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbt implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzazp zzb;
    final /* synthetic */ zzawq zzc;
    final /* synthetic */ zzbbu zzd;

    public zzbbt(zzbbu zzbbuVar, zzaxs zzaxsVar, zzazp zzazpVar, zzawq zzawqVar) {
        this.zza = zzaxsVar;
        this.zzb = zzazpVar;
        this.zzc = zzawqVar;
        this.zzd = zzbbuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zzf().zzc(this.zza, this.zzb, this.zzc);
    }
}
