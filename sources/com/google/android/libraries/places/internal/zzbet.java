package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbet extends zzaur {
    private final zzavc zza;
    private final zzath zzb;
    private final Executor zzc;
    private final zzawu zzd;
    private final zzaug zze;
    private zzatg zzf;
    private zzatl zzg;

    public zzbet(zzavc zzavcVar, zzath zzathVar, Executor executor, zzawu zzawuVar, zzatg zzatgVar) {
        this.zza = zzavcVar;
        this.zzb = zzathVar;
        this.zzd = zzawuVar;
        executor = zzatgVar.zzj() != null ? zzatgVar.zzj() : executor;
        this.zzc = executor;
        this.zzf = zzatgVar.zze(executor);
        this.zze = zzaug.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzaur, com.google.android.libraries.places.internal.zzatl
    public final void zza(zzatk zzatkVar, zzawq zzawqVar) {
        zzavb zzavbVarZza = this.zza.zza(new zzbhi(this.zzd, zzawqVar, this.zzf, zzbfs.zzi));
        zzaxs zzaxsVarZza = zzavbVarZza.zza();
        if (!zzaxsVarZza.zzj()) {
            this.zzc.execute(new zzbes(this, zzatkVar, zzbda.zzi(zzaxsVarZza)));
            this.zzg = zzbfs.zzai;
        } else {
            zzbga zzbgaVarZze = ((zzbgc) zzavbVarZza.zzb()).zze(this.zzd);
            if (zzbgaVarZze != null) {
                this.zzf = this.zzf.zzh(zzbga.zza, zzbgaVarZze);
            }
            zzatl zzatlVarZza = this.zzb.zza(this.zzd, this.zzf);
            this.zzg = zzatlVarZza;
            zzatlVarZza.zza(zzatkVar, zzawqVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaxi, com.google.android.libraries.places.internal.zzatl
    public final void zzc(String str, Throwable th4) {
        zzatl zzatlVar = this.zzg;
        if (zzatlVar != null) {
            zzatlVar.zzc(str, th4);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaur, com.google.android.libraries.places.internal.zzaxi
    public final zzatl zzf() {
        return this.zzg;
    }

    public final /* synthetic */ zzaug zzg() {
        return this.zze;
    }
}
