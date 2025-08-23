package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdn implements Runnable {
    final /* synthetic */ zzbea zza;

    public zzbdn(zzbea zzbeaVar) {
        this.zza = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzo().zza(2, "Terminated");
        zzbea zzbeaVar = this.zza;
        zzbfo zzbfoVar = (zzbfo) zzbeaVar.zzl();
        zzbfoVar.zzb.zzj.zzG().remove(zzbeaVar);
        zzbfoVar.zzb.zzj.zzW().zze(zzbeaVar);
        zzbfoVar.zzb.zzj.zzq();
    }
}
