package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbjh extends zzaxa {
    final /* synthetic */ zzbji zza;
    private final zzaxa zzb;

    public zzbjh(zzbji zzbjiVar, zzaxa zzaxaVar) {
        this.zza = zzbjiVar;
        this.zzb = zzaxaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzaxa
    public final zzaxs zza(zzaxc zzaxcVar) {
        zzaxs zzaxsVarZza = this.zzb.zza(zzaxcVar);
        if (zzaxsVarZza.zzj()) {
            this.zza.zze().zzb();
            return zzaxsVarZza;
        }
        zzbji zzbjiVar = this.zza;
        zzbjiVar.zze().zza(new zzbjg(zzbjiVar));
        return zzaxsVarZza;
    }
}
