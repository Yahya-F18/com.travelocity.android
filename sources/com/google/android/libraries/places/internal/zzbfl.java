package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfl extends zzbaw {
    final zzaug zza;
    final zzawu zzb;
    final zzatg zzc;
    final /* synthetic */ zzbfm zzd;
    private final long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbfl(zzbfm zzbfmVar, zzaug zzaugVar, zzawu zzawuVar, zzatg zzatgVar) {
        super(zzbfmVar.zza.zzp(zzatgVar), zzbfmVar.zza.zzv(), zzatgVar.zzb());
        this.zzd = zzbfmVar;
        this.zza = zzaugVar;
        this.zzb = zzawuVar;
        this.zzc = zzatgVar;
        this.zze = System.nanoTime();
    }

    @Override // com.google.android.libraries.places.internal.zzbaw
    public final void zzg() {
        zzbfk zzbfkVar = new zzbfk(this);
        zzaya zzayaVar = this.zzd.zza.zze;
        zzayaVar.zzb(zzbfkVar);
        zzayaVar.zza();
    }

    public final void zzl() {
        zzaug zzaugVarZzb = this.zza.zzb();
        try {
            zzatl zzatlVarZze = this.zzd.zze(this.zzb, this.zzc.zzh(zzats.zza, Long.valueOf(System.nanoTime() - this.zze)));
            this.zza.zzc(zzaugVarZzb);
            Runnable runnableZzf = zzf(zzatlVarZze);
            if (runnableZzf != null) {
                zzbfm zzbfmVar = this.zzd;
                zzbfmVar.zza.zzp(this.zzc).execute(new zzbfj(this, runnableZzf));
            } else {
                zzbfm zzbfmVar2 = this.zzd;
                zzbfk zzbfkVar = new zzbfk(this);
                zzaya zzayaVar = zzbfmVar2.zza.zze;
                zzayaVar.zzb(zzbfkVar);
                zzayaVar.zza();
            }
        } catch (Throwable th4) {
            this.zza.zzc(zzaugVarZzb);
            throw th4;
        }
    }
}
