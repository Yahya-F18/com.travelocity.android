package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhv implements Runnable {
    final /* synthetic */ zzbhw zza;

    public zzbhv(zzbhw zzbhwVar) {
        this.zza = zzbhwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf.zzad(true);
        zzbjd zzbjdVar = this.zza.zzf;
        zzbiq zzbiqVarZzU = zzbjdVar.zzU();
        zzbiq zzbiqVarZzU2 = zzbjdVar.zzU();
        zzbjdVar.zzX().zzc(zzbjdVar.zzU().zza(), zzbiqVarZzU2.zzb(), zzbiqVarZzU.zzc());
    }
}
