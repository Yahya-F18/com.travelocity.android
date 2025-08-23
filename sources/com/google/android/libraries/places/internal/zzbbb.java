package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbb extends zzbbv {
    final /* synthetic */ zzbbd zza;
    private final zzavv zzb;
    private final zzaug zzc = zzaug.zza();
    private final zzats[] zzd;

    public /* synthetic */ zzbbb(zzbbd zzbbdVar, zzavv zzavvVar, zzats[] zzatsVarArr, byte[] bArr) {
        this.zza = zzbbdVar;
        this.zzb = zzavvVar;
        this.zzd = zzatsVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzbbv
    public final void zze(zzaxs zzaxsVar) {
        int i14 = 0;
        while (true) {
            zzats[] zzatsVarArr = this.zzd;
            if (i14 >= zzatsVarArr.length) {
                return;
            }
            zzats zzatsVar = zzatsVarArr[i14];
            i14++;
        }
    }

    public final /* synthetic */ Runnable zzg(zzazr zzazrVar) {
        zzaug zzaugVarZzb = this.zzc.zzb();
        try {
            zzavv zzavvVar = this.zzb;
            zzazo zzazoVarZzb = zzazrVar.zzb(zzavvVar.zzc(), zzavvVar.zzb(), zzavvVar.zza(), this.zzd);
            this.zzc.zzc(zzaugVarZzb);
            return zzj(zzazoVarZzb);
        } catch (Throwable th4) {
            this.zzc.zzc(zzaugVarZzb);
            throw th4;
        }
    }

    public final /* synthetic */ zzavv zzh() {
        return this.zzb;
    }

    public final /* synthetic */ zzats[] zzi() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzbbv, com.google.android.libraries.places.internal.zzazo
    public final void zzl(zzaxs zzaxsVar) {
        super.zzl(zzaxsVar);
        synchronized (this.zza.zzh()) {
            try {
                zzbbd zzbbdVar = this.zza;
                if (zzbbdVar.zzk() != null) {
                    boolean zRemove = zzbbdVar.zzn().remove(this);
                    if (!this.zza.zzf() && zRemove) {
                        zzbbd zzbbdVar2 = this.zza;
                        zzbbdVar2.zzi().zzb(zzbbdVar2.zzj());
                        if (this.zza.zzo().zzb != null) {
                            zzbbd zzbbdVar3 = this.zza;
                            zzbbdVar3.zzi().zzb(zzbbdVar3.zzk());
                            this.zza.zzl(null);
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.zza.zzi().zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbbv, com.google.android.libraries.places.internal.zzazo
    public final void zzn(zzbdg zzbdgVar) {
        if (this.zzb.zza().zzk()) {
            zzbdgVar.zza("wait_for_ready");
        }
        super.zzn(zzbdgVar);
    }
}
