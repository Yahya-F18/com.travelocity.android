package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbip implements Runnable {
    final zzbin zza;
    final /* synthetic */ zzbjd zzb;

    public zzbip(zzbjd zzbjdVar, zzbin zzbinVar) {
        this.zzb = zzbjdVar;
        this.zza = zzbinVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbjb zzbjbVarZzp = this.zzb.zzp(this.zzb.zzP().zze, false);
        if (zzbjbVarZzp == null) {
            return;
        }
        zzbjd zzbjdVar = this.zzb;
        zzbjdVar.zzD().execute(new zzbio(this, zzbjbVarZzp));
    }
}
