package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazl extends zzbaf {
    final /* synthetic */ zzazm zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzazl(zzazm zzazmVar, zzbol zzbolVar) {
        super(zzazmVar.zza.zzl());
        this.zza = zzazmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbaf
    public final void zza() {
        int i14 = zzbom.zza;
        zzazm zzazmVar = this.zza;
        if (zzazmVar.zzg() != null) {
            return;
        }
        try {
            zzazmVar.zzf().zzd();
        } catch (Throwable th4) {
            this.zza.zze(zzaxs.zzb.zzd(th4).zze("Failed to call onReady."));
        }
    }
}
