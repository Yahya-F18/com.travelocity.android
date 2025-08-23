package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdl implements Runnable {
    final /* synthetic */ List zza;
    final /* synthetic */ zzbea zzb;

    public zzbdl(zzbea zzbeaVar, List list) {
        this.zza = list;
        this.zzb = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbge zzbgeVarZzC;
        zzbea zzbeaVar = this.zzb;
        zzbdu zzbduVarZzr = zzbeaVar.zzr();
        List list = this.zza;
        SocketAddress socketAddressZze = zzbeaVar.zzr().zze();
        zzbduVarZzr.zzg(list);
        this.zzb.zzs(this.zza);
        zzaub zzaubVarZzc = this.zzb.zzE().zzc();
        zzaub zzaubVar = zzaub.READY;
        if ((zzaubVarZzc != zzaubVar && this.zzb.zzE().zzc() != zzaub.CONNECTING) || this.zzb.zzr().zzh(socketAddressZze)) {
            zzbgeVarZzC = null;
        } else if (this.zzb.zzE().zzc() == zzaubVar) {
            zzbea zzbeaVar2 = this.zzb;
            zzbgeVarZzC = zzbeaVar2.zzC();
            zzbeaVar2.zzD(null);
            this.zzb.zzr().zzd();
            this.zzb.zzh(zzaub.IDLE);
        } else {
            this.zzb.zzA().zzd(zzaxs.zzi.zze("InternalSubchannel closed pending transport due to address change"));
            this.zzb.zzB(null);
            this.zzb.zzr().zzd();
            this.zzb.zzf();
            zzbgeVarZzC = null;
        }
        if (zzbgeVarZzC != null) {
            zzbea zzbeaVar3 = this.zzb;
            if (zzbeaVar3.zzu() != null) {
                zzbeaVar3.zzw().zzd(zzaxs.zzi.zze("InternalSubchannel closed transport early due to address change"));
                this.zzb.zzu().zza();
                this.zzb.zzv(null);
                this.zzb.zzx(null);
            }
            this.zzb.zzx(zzbgeVarZzC);
            zzbea zzbeaVar4 = this.zzb;
            zzbeaVar4.zzv(zzbeaVar4.zzq().zzd(new zzbdk(this), 5L, TimeUnit.SECONDS, zzbeaVar4.zzm()));
        }
    }
}
