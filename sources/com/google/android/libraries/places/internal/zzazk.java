package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazk extends zzbaf {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzawq zzb;
    final /* synthetic */ zzazm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzazk(zzazm zzazmVar, zzbol zzbolVar, zzaxs zzaxsVar, zzawq zzawqVar) {
        super(zzazmVar.zza.zzl());
        this.zza = zzaxsVar;
        this.zzb = zzawqVar;
        this.zzc = zzazmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbaf
    public final void zza() {
        int i14 = zzbom.zza;
        this.zzc.zza.zzm().zzb();
        zzaxs zzaxsVarZzg = this.zza;
        zzawq zzawqVar = this.zzb;
        zzazm zzazmVar = this.zzc;
        if (zzazmVar.zzg() != null) {
            zzaxsVarZzg = zzazmVar.zzg();
            zzawqVar = new zzawq();
        }
        try {
            this.zzc.zzf().zzc(zzaxsVarZzg, zzawqVar);
        } finally {
            this.zzc.zza.zzk().zzb(zzaxsVarZzg.zzj());
        }
    }
}
