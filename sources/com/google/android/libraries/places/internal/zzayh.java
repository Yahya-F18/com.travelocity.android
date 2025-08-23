package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzayh implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzazp zzb;
    final /* synthetic */ zzawq zzc;
    final /* synthetic */ zzayi zzd;

    public zzayh(zzayi zzayiVar, zzaxs zzaxsVar, zzazp zzazpVar, zzawq zzawqVar) {
        this.zza = zzaxsVar;
        this.zzb = zzazpVar;
        this.zzc = zzawqVar;
        this.zzd = zzayiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zzk(this.zza, this.zzb, this.zzc);
    }
}
