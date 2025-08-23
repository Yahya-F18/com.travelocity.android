package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzad extends zzaa {
    private zzfw.zze zzg;
    private final /* synthetic */ zzx zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzad(zzx zzxVar, String str, int i14, zzfw.zze zzeVar) {
        super(str, i14);
        this.zzh = zzxVar;
        this.zzg = zzeVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    public final int zza() {
        return this.zzg.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    public final boolean zzc() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zza(Long l14, Long l15, zzgf.zzp zzpVar, boolean z14) {
        Object[] objArr = com.google.android.gms.internal.measurement.zzoh.zza() && this.zzh.zze().zzf(this.zza, zzbn.zzbx);
        boolean zZzf = this.zzg.zzf();
        boolean zZzg = this.zzg.zzg();
        boolean zZzh = this.zzg.zzh();
        Object[] objArr2 = zZzf || zZzg || zZzh;
        Boolean boolZza = null;
        boolZza = null;
        boolZza = null;
        boolZza = null;
        boolZza = null;
        if (z14 && objArr2 != true) {
            this.zzh.zzj().zzq().zza("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zzi() ? Integer.valueOf(this.zzg.zza()) : null);
            return true;
        }
        zzfw.zzc zzcVarZzb = this.zzg.zzb();
        boolean zZzf2 = zzcVarZzb.zzf();
        if (zzpVar.zzk()) {
            if (zzcVarZzb.zzh()) {
                boolZza = zzaa.zza(zzaa.zza(zzpVar.zzc(), zzcVarZzb.zzc()), zZzf2);
            } else {
                this.zzh.zzj().zzr().zza("No number filter for long property. property", this.zzh.zzi().zzc(zzpVar.zzg()));
            }
        } else if (zzpVar.zzi()) {
            if (zzcVarZzb.zzh()) {
                boolZza = zzaa.zza(zzaa.zza(zzpVar.zza(), zzcVarZzb.zzc()), zZzf2);
            } else {
                this.zzh.zzj().zzr().zza("No number filter for double property. property", this.zzh.zzi().zzc(zzpVar.zzg()));
            }
        } else if (!zzpVar.zzm()) {
            this.zzh.zzj().zzr().zza("User property has no value, property", this.zzh.zzi().zzc(zzpVar.zzg()));
        } else if (zzcVarZzb.zzj()) {
            boolZza = zzaa.zza(zzaa.zza(zzpVar.zzh(), zzcVarZzb.zzd(), this.zzh.zzj()), zZzf2);
        } else if (!zzcVarZzb.zzh()) {
            this.zzh.zzj().zzr().zza("No string or number filter defined. property", this.zzh.zzi().zzc(zzpVar.zzg()));
        } else if (zzpj.zzb(zzpVar.zzh())) {
            boolZza = zzaa.zza(zzaa.zza(zzpVar.zzh(), zzcVarZzb.zzc()), zZzf2);
        } else {
            this.zzh.zzj().zzr().zza("Invalid user property value for Numeric number filter. property, value", this.zzh.zzi().zzc(zzpVar.zzg()), zzpVar.zzh());
        }
        this.zzh.zzj().zzq().zza("Property filter result", boolZza == null ? "null" : boolZza);
        if (boolZza == null) {
            return false;
        }
        this.zzc = Boolean.TRUE;
        if (zZzh && !boolZza.booleanValue()) {
            return true;
        }
        if (!z14 || this.zzg.zzf()) {
            this.zzd = boolZza;
        }
        if (boolZza.booleanValue() && objArr2 != false && zzpVar.zzl()) {
            long jZzd = zzpVar.zzd();
            if (l14 != null) {
                jZzd = l14.longValue();
            }
            if (objArr != false && this.zzg.zzf() && !this.zzg.zzg() && l15 != null) {
                jZzd = l15.longValue();
            }
            if (this.zzg.zzg()) {
                this.zzf = Long.valueOf(jZzd);
            } else {
                this.zze = Long.valueOf(jZzd);
            }
        }
        return true;
    }
}
