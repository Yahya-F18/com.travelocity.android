package com.google.android.libraries.places.internal;

import java.util.HashSet;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbeq extends zzbjd {
    final /* synthetic */ zzawu zza;
    final /* synthetic */ zzatg zzb;
    final /* synthetic */ zzaug zzc;
    final /* synthetic */ zzber zzd;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzbeq(zzber zzberVar, zzawu zzawuVar, zzawq zzawqVar, zzatg zzatgVar, zzbje zzbjeVar, zzbdb zzbdbVar, zzaug zzaugVar) {
        this.zza = zzawuVar;
        this.zzb = zzatgVar;
        this.zzc = zzaugVar;
        this.zzd = zzberVar;
        zzbfs zzbfsVar = zzberVar.zzb;
        super(zzawuVar, zzawqVar, zzbfsVar.zzad(), zzbfsVar.zzae(), zzbfsVar.zzaf(), zzbfsVar.zzp(zzatgVar), zzberVar.zzb.zzu().zzb(), zzbjeVar, zzbdbVar, zzberVar.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzbjd
    public final zzaxs zze() {
        zzbfr zzbfrVarZzL = this.zzd.zzb.zzL();
        synchronized (zzbfrVarZzL.zza) {
            try {
                zzaxs zzaxsVar = zzbfrVarZzL.zzc;
                if (zzaxsVar != null) {
                    return zzaxsVar;
                }
                zzbfrVarZzL.zzb.add(this);
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjd
    public final void zzg() {
        zzaxs zzaxsVar;
        zzbfr zzbfrVarZzL = this.zzd.zzb.zzL();
        synchronized (zzbfrVarZzL.zza) {
            try {
                zzbfrVarZzL.zzb.remove(this);
                if (zzbfrVarZzL.zzb.isEmpty()) {
                    zzaxsVar = zzbfrVarZzL.zzc;
                    zzbfrVarZzL.zzb = new HashSet();
                } else {
                    zzaxsVar = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (zzaxsVar != null) {
            zzbfrVarZzL.zzd.zzK().zzd(zzaxsVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjd
    public final zzazo zzh(zzawq zzawqVar, zzatp zzatpVar, int i14, boolean z14) {
        zzatg zzatgVarZzf = this.zzb.zzf(zzatpVar);
        zzats[] zzatsVarArrZzf = zzbda.zzf(zzatgVarZzf, zzawqVar, i14, z14);
        zzaug zzaugVarZzb = this.zzc.zzb();
        try {
            return this.zzd.zzb.zzK().zzb(this.zza, zzawqVar, zzatgVarZzf, zzatsVarArrZzf);
        } finally {
            this.zzc.zzc(zzaugVarZzb);
        }
    }
}
