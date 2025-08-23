package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbiw implements Runnable {
    final /* synthetic */ zzbja zza;

    public zzbiw(zzbja zzbjaVar) {
        this.zza = zzbjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb.zzad(true);
        zzbjd zzbjdVar = this.zza.zzb;
        zzbiq zzbiqVarZzU = zzbjdVar.zzU();
        zzbiq zzbiqVarZzU2 = zzbjdVar.zzU();
        zzbjdVar.zzX().zzc(zzbjdVar.zzU().zza(), zzbiqVarZzU2.zzb(), zzbiqVarZzU.zzc());
    }
}
