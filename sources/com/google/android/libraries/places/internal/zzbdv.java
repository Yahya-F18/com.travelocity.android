package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdv implements Runnable {
    final /* synthetic */ zzbdy zza;

    public zzbdv(zzbdy zzbdyVar) {
        this.zza = zzbdyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzc.zzI(null);
        zzbdy zzbdyVar = this.zza;
        zzbea zzbeaVar = zzbdyVar.zzc;
        if (zzbeaVar.zzF() != null) {
            C52609q.m165303x(zzbeaVar.zzC() == null, "Unexpected non-null activeTransport");
            zzbdy zzbdyVar2 = this.zza;
            zzbdyVar2.zza.zzd(zzbdyVar2.zzc.zzF());
            return;
        }
        zzbac zzbacVar = zzbdyVar.zza;
        if (zzbeaVar.zzA() == zzbacVar) {
            zzbeaVar.zzD(zzbacVar);
            this.zza.zzc.zzB(null);
            zzbea zzbeaVar2 = this.zza.zzc;
            zzbeaVar2.zzH(zzbeaVar2.zzr().zzf());
            this.zza.zzc.zzh(zzaub.READY);
        }
    }
}
