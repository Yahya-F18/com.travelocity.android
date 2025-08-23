package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdm implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbea zzb;

    public zzbdm(zzbea zzbeaVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaub zzaubVarZzc = this.zzb.zzE().zzc();
        zzaub zzaubVar = zzaub.SHUTDOWN;
        if (zzaubVarZzc == zzaubVar) {
            return;
        }
        this.zzb.zzG(this.zza);
        zzbea zzbeaVar = this.zzb;
        zzbge zzbgeVarZzC = zzbeaVar.zzC();
        zzbeaVar.zzD(null);
        this.zzb.zzB(null);
        this.zzb.zzh(zzaubVar);
        this.zzb.zzr().zzd();
        if (this.zzb.zzy().isEmpty()) {
            this.zzb.zzi();
        }
        this.zzb.zzk();
        zzbea zzbeaVar2 = this.zzb;
        if (zzbeaVar2.zzu() != null) {
            zzbeaVar2.zzu().zza();
            zzbea zzbeaVar3 = this.zzb;
            zzbeaVar3.zzw().zzd(this.zza);
            this.zzb.zzv(null);
            this.zzb.zzx(null);
        }
        if (zzbgeVarZzC != null) {
            zzbgeVarZzC.zzd(this.zza);
        }
        zzbac zzbacVarZzA = zzbeaVar.zzA();
        if (zzbacVarZzA != null) {
            zzbacVarZzA.zzd(this.zza);
        }
    }
}
