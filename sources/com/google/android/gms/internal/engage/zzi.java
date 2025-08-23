package com.google.android.gms.internal.engage;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* loaded from: classes10.dex */
final class zzi extends zze {
    final /* synthetic */ zzo zza;

    public zzi(zzo zzoVar) {
        this.zza = zzoVar;
    }

    @Override // com.google.android.gms.internal.engage.zze
    public final void zza() {
        synchronized (this.zza.zzg) {
            try {
                if (this.zza.zzl.get() > 0 && this.zza.zzl.decrementAndGet() > 0) {
                    this.zza.zzc.zzc("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                zzo zzoVar = this.zza;
                if (zzoVar.zzn != null) {
                    zzoVar.zzc.zzc("Unbind from service.", new Object[0]);
                    zzo zzoVar2 = this.zza;
                    zzoVar2.zzb.unbindService(zzoVar2.zzm);
                    this.zza.zzh = false;
                    this.zza.zzn = null;
                    this.zza.zzm = null;
                }
                this.zza.zzw();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
