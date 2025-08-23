package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazi extends zzbaf {
    final /* synthetic */ zzawq zza;
    final /* synthetic */ zzazm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzazi(zzazm zzazmVar, zzbol zzbolVar, zzawq zzawqVar) {
        super(zzazmVar.zza.zzl());
        this.zza = zzawqVar;
        this.zzb = zzazmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbaf
    public final void zza() {
        int i14 = zzbom.zza;
        zzazm zzazmVar = this.zzb;
        if (zzazmVar.zzg() != null) {
            return;
        }
        try {
            zzazmVar.zzf().zza(this.zza);
        } catch (Throwable th4) {
            this.zzb.zze(zzaxs.zzb.zzd(th4).zze("Failed to read headers"));
        }
    }
}
