package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbjt implements Runnable {
    final /* synthetic */ zzbju zza;
    final /* synthetic */ zzbjv zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ zzbjw zzd;

    public zzbjt(zzbjw zzbjwVar, zzbju zzbjuVar, zzbjv zzbjvVar, Object obj) {
        this.zza = zzbjuVar;
        this.zzb = zzbjvVar;
        this.zzc = obj;
        this.zzd = zzbjwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzd) {
            try {
                if (this.zza.zzb == 0) {
                    try {
                        this.zzb.zza(this.zzc);
                        this.zzd.zze().remove(this.zzb);
                        if (this.zzd.zze().isEmpty()) {
                            this.zzd.zzf().shutdown();
                            this.zzd.zzg(null);
                        }
                    } catch (Throwable th4) {
                        this.zzd.zze().remove(this.zzb);
                        if (this.zzd.zze().isEmpty()) {
                            this.zzd.zzf().shutdown();
                            this.zzd.zzg(null);
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }
}
