package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzma implements zzlz {
    private final zzks zza;
    private final zzkn zzb;

    public zzma(zzks zzksVar, zzkn zzknVar) {
        this.zza = zzksVar;
        this.zzb = zzknVar;
    }

    @Override // com.google.android.libraries.places.internal.zzlz
    public final void zza(zzly zzlyVar) {
        zzacm zzacmVarZza = zzacp.zza();
        zzacmVarZza.zza(zzlyVar.zzd());
        zzacmVarZza.zzb(zzlyVar.zze());
        zzacmVarZza.zzc(zzlyVar.zzf());
        zzacmVarZza.zzd(zzlyVar.zzg());
        zzacmVarZza.zze(zzlyVar.zzh());
        zzacmVarZza.zzf(zzlyVar.zzi());
        zzacmVarZza.zzg(zzlyVar.zzj());
        zzacmVarZza.zzh(zzlyVar.zzk().length());
        zzacmVarZza.zzi(zzlyVar.zzl());
        zzacmVarZza.zzj(zzlyVar.zzm());
        zzacmVarZza.zzk(zzlyVar.zzn());
        zzacmVarZza.zzl(zzlyVar.zzo());
        if (zzlyVar.zza() == zzlc.FRAGMENT) {
            zzacmVarZza.zzm(2);
        } else if (zzlyVar.zza() == zzlc.INTENT) {
            zzacmVarZza.zzm(3);
        } else {
            zzacmVarZza.zzm(1);
        }
        if (zzlyVar.zzb() == AutocompleteActivityMode.FULLSCREEN) {
            zzacmVarZza.zzn(2);
        } else if (zzlyVar.zzb() == AutocompleteActivityMode.OVERLAY) {
            zzacmVarZza.zzn(1);
        }
        zzacp zzacpVar = (zzacp) zzacmVarZza.zzx();
        zzacv zzacvVarZzb = zzkt.zzb(this.zzb, 2, 2, com.google.android.libraries.places.api.auth.zzb.zza);
        zzacvVarZzb.zzm(10);
        zzacvVarZzb.zze(zzacpVar);
        this.zza.zza(zzkt.zza((zzadc) zzacvVarZzb.zzx()));
    }
}
