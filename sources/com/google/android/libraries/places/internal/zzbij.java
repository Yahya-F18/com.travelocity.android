package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbij implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzazp zzb;
    final /* synthetic */ zzawq zzc;
    final /* synthetic */ zzbjd zzd;

    public zzbij(zzbjd zzbjdVar, zzaxs zzaxsVar, zzazp zzazpVar, zzawq zzawqVar) {
        this.zza = zzaxsVar;
        this.zzb = zzazpVar;
        this.zzc = zzawqVar;
        this.zzd = zzbjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zzad(true);
        this.zzd.zzX().zzc(this.zza, this.zzb, this.zzc);
    }
}
