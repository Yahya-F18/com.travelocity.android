package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdw implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbdy zzb;

    public zzbdw(zzbdy zzbdyVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbdyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb.zzc.zzE().zzc() == zzaub.SHUTDOWN) {
            return;
        }
        zzbdy zzbdyVar = this.zzb;
        if (zzbdyVar.zzc.zzC() == zzbdyVar.zza) {
            this.zzb.zzc.zzD(null);
            this.zzb.zzc.zzr().zzd();
            this.zzb.zzc.zzh(zzaub.IDLE);
            return;
        }
        zzbdy zzbdyVar2 = this.zzb;
        zzbea zzbeaVar = zzbdyVar2.zzc;
        if (zzbeaVar.zzA() == zzbdyVar2.zza) {
            C52609q.m165305z(zzbeaVar.zzE().zzc() == zzaub.CONNECTING, "Expected state is CONNECTING, actual state is %s", this.zzb.zzc.zzE().zzc());
            this.zzb.zzc.zzr().zzc();
            if (this.zzb.zzc.zzr().zza()) {
                this.zzb.zzc.zzf();
                return;
            }
            this.zzb.zzc.zzB(null);
            this.zzb.zzc.zzr().zzd();
            this.zzb.zzc.zzg(this.zza);
        }
    }
}
