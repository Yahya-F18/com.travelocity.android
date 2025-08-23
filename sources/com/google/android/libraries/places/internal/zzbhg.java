package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhg extends zzawb {
    private final zzavs zzf;
    private zzavy zzg;
    private zzaub zzh = zzaub.IDLE;

    public zzbhg(zzavs zzavsVar) {
        this.zzf = (zzavs) C52609q.m165297r(zzavsVar, "helper");
    }

    private final void zzh(zzaub zzaubVar, zzavz zzavzVar) {
        this.zzh = zzaubVar;
        this.zzf.zzb(zzaubVar, zzavzVar);
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final zzaxs zzb(zzavx zzavxVar) {
        Boolean bool;
        List listZzc = zzavxVar.zzc();
        if (listZzc.isEmpty()) {
            zzaxs zzaxsVar = zzaxs.zzi;
            String strValueOf = String.valueOf(zzavxVar.zzc());
            String strValueOf2 = String.valueOf(zzavxVar.zzd());
            StringBuilder sb4 = new StringBuilder(strValueOf.length() + 55 + strValueOf2.length());
            sb4.append("NameResolver returned no usable address. addrs=");
            sb4.append(strValueOf);
            sb4.append(", attrs=");
            sb4.append(strValueOf2);
            zzaxs zzaxsVarZze = zzaxsVar.zze(sb4.toString());
            zzc(zzaxsVarZze);
            return zzaxsVarZze;
        }
        if ((zzavxVar.zze() instanceof zzbhc) && (bool = ((zzbhc) zzavxVar.zze()).zza) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(listZzc);
            Collections.shuffle(arrayList, new Random());
            listZzc = arrayList;
        }
        zzavy zzavyVar = this.zzg;
        if (zzavyVar == null) {
            zzavs zzavsVar = this.zzf;
            zzavn zzavnVarZzd = zzavp.zzd();
            zzavnVarZzd.zzb(listZzc);
            zzavy zzavyVarZza = zzavsVar.zza(zzavnVarZzd.zzc());
            zzavyVarZza.zza(new zzbhb(this, zzavyVarZza));
            this.zzg = zzavyVarZza;
            zzh(zzaub.CONNECTING, new zzbhd(zzavu.zza(zzavyVarZza, null)));
            zzavyVarZza.zzc();
        } else {
            zzavyVar.zzd(listZzc);
        }
        return zzaxs.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zzc(zzaxs zzaxsVar) {
        zzavy zzavyVar = this.zzg;
        if (zzavyVar != null) {
            zzavyVar.zzb();
            this.zzg = null;
        }
        zzh(zzaub.TRANSIENT_FAILURE, new zzbhd(zzavu.zzb(zzaxsVar)));
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zzd() {
        zzavy zzavyVar = this.zzg;
        if (zzavyVar != null) {
            zzavyVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzawb
    public final void zze() {
        zzavy zzavyVar = this.zzg;
        if (zzavyVar != null) {
            zzavyVar.zzc();
        }
    }

    public final /* synthetic */ void zzf(zzavy zzavyVar, zzauc zzaucVar) {
        zzavz zzbhdVar;
        zzaub zzaubVarZzc = zzaucVar.zzc();
        if (zzaubVarZzc == zzaub.SHUTDOWN) {
            return;
        }
        zzaub zzaubVar = zzaub.TRANSIENT_FAILURE;
        if (zzaubVarZzc == zzaubVar || zzaubVarZzc == zzaub.IDLE) {
            this.zzf.zzc();
        }
        if (this.zzh == zzaubVar) {
            if (zzaubVarZzc == zzaub.CONNECTING) {
                return;
            }
            if (zzaubVarZzc == zzaub.IDLE) {
                zze();
                return;
            }
        }
        int iOrdinal = zzaubVarZzc.ordinal();
        if (iOrdinal == 0) {
            zzbhdVar = new zzbhd(zzavu.zzd());
        } else if (iOrdinal == 1) {
            zzbhdVar = new zzbhd(zzavu.zza(zzavyVar, null));
        } else if (iOrdinal == 2) {
            zzbhdVar = new zzbhd(zzavu.zzb(zzaucVar.zzd()));
        } else {
            if (iOrdinal != 3) {
                throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(zzaubVarZzc)));
            }
            zzbhdVar = new zzbhf(this, zzavyVar);
        }
        zzh(zzaubVarZzc, zzbhdVar);
    }

    public final /* synthetic */ zzavs zzg() {
        return this.zzf;
    }
}
