package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbil extends zzats {
    long zzb;
    final /* synthetic */ zzbjd zzc;
    private final zzbjb zzd;

    public zzbil(zzbjd zzbjdVar, zzbjb zzbjbVar) {
        this.zzc = zzbjdVar;
        this.zzd = zzbjbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzaxw
    public final void zza(long j14) {
        if (this.zzc.zzP().zzf != null) {
            return;
        }
        synchronized (this.zzc.zzJ()) {
            try {
                if (this.zzc.zzP().zzf == null) {
                    zzbjb zzbjbVar = this.zzd;
                    if (!zzbjbVar.zzb) {
                        long j15 = this.zzb + j14;
                        this.zzb = j15;
                        zzbjd zzbjdVar = this.zzc;
                        if (j15 <= zzbjdVar.zzV()) {
                            return;
                        }
                        if (j15 > zzbjdVar.zzL()) {
                            zzbjbVar.zzc = true;
                        } else {
                            long jZza = zzbjdVar.zzK().zza(j15 - zzbjdVar.zzV());
                            this.zzc.zzW(this.zzb);
                            if (jZza > this.zzc.zzM()) {
                                this.zzd.zzc = true;
                            }
                        }
                        zzbjb zzbjbVar2 = this.zzd;
                        Runnable runnableZzj = zzbjbVar2.zzc ? this.zzc.zzj(zzbjbVar2) : null;
                        if (runnableZzj != null) {
                            runnableZzj.run();
                        }
                    }
                }
            } finally {
            }
        }
    }
}
