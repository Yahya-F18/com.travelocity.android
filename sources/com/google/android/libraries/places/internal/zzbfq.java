package com.google.android.libraries.places.internal;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfq extends zzayo {
    final zzavp zza;
    final zzavg zzb;
    final zzazf zzc;
    final zzazg zzd;
    List zze;
    zzbea zzf;
    boolean zzg;
    boolean zzh;
    zzaxz zzi;
    final /* synthetic */ zzbfs zzj;

    public zzbfq(zzbfs zzbfsVar, zzavp zzavpVar) {
        this.zzj = zzbfsVar;
        C52609q.m165297r(zzavpVar, "args");
        this.zze = zzavpVar.zza();
        this.zza = zzavpVar;
        zzavg zzavgVarZzb = zzavg.zzb("Subchannel", zzbfsVar.zzb());
        this.zzb = zzavgVarZzb;
        zzazg zzazgVar = new zzazg(zzavgVarZzb, 0, zzbfsVar.zzx().zza(), "Subchannel for ".concat(String.valueOf(zzavpVar.zza())));
        this.zzd = zzazgVar;
        this.zzc = new zzazf(zzazgVar, zzbfsVar.zzx());
    }

    public final String toString() {
        return this.zzb.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzavy
    public final void zza(zzawa zzawaVar) {
        this.zzj.zze.zzc();
        C52609q.m165303x(!this.zzg, "already started");
        C52609q.m165303x(!this.zzh, "already shutdown");
        C52609q.m165303x(!this.zzj.zzP(), "Channel is being terminated");
        this.zzg = true;
        zzbfs zzbfsVar = this.zzj;
        zzazt zzaztVarZzu = zzbfsVar.zzu();
        String strZzb = zzbfsVar.zzb();
        ScheduledExecutorService scheduledExecutorServiceZzb = zzaztVarZzu.zzb();
        zzbfo zzbfoVar = new zzbfo(this, zzawaVar);
        zzbfs zzbfsVar2 = this.zzj;
        zzazd zzazdVarZzS = zzbfsVar2.zzS();
        zzauz zzauzVarZzW = zzbfsVar2.zzW();
        zzaze zzazeVarZza = zzazdVarZzS.zza();
        zzazg zzazgVar = this.zzd;
        zzavg zzavgVar = this.zzb;
        zzazf zzazfVar = this.zzc;
        List listZzB = zzbfsVar2.zzB();
        zzbea zzbeaVar = new zzbea(this.zza, strZzb, zzbfsVar2.zzC(), zzbfsVar2.zzal(), zzbfsVar2.zzu(), scheduledExecutorServiceZzb, zzbfsVar2.zzz(), zzbfsVar2.zze, zzbfoVar, zzauzVarZzW, zzazeVarZza, zzazgVar, zzavgVar, zzazfVar, listZzB);
        zzauv zzauvVar = new zzauv();
        zzauvVar.zza("Child Subchannel started");
        zzauvVar.zzc(zzauw.CT_INFO);
        zzauvVar.zzb(this.zzj.zzx().zza());
        zzauvVar.zzd(zzbeaVar);
        this.zzj.zzU().zza(zzauvVar.zze());
        this.zzf = zzbeaVar;
        this.zzj.zzW().zzb(zzbeaVar);
        this.zzj.zzG().add(zzbeaVar);
    }

    @Override // com.google.android.libraries.places.internal.zzavy
    public final void zzb() {
        zzaxz zzaxzVar;
        this.zzj.zze.zzc();
        if (this.zzf == null) {
            this.zzh = true;
            return;
        }
        if (!this.zzh) {
            this.zzh = true;
        } else {
            if (!this.zzj.zzP() || (zzaxzVar = this.zzi) == null) {
                return;
            }
            zzaxzVar.zza();
            this.zzi = null;
        }
        zzbfs zzbfsVar = this.zzj;
        if (zzbfsVar.zzP()) {
            this.zzf.zzd(zzbfs.zzc);
            return;
        }
        this.zzi = zzbfsVar.zze.zzd(new zzbef(new zzbfp(this)), 5L, TimeUnit.SECONDS, this.zzj.zzu().zzb());
    }

    @Override // com.google.android.libraries.places.internal.zzavy
    public final void zzc() {
        this.zzj.zze.zzc();
        C52609q.m165303x(this.zzg, "not started");
        this.zzf.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzavy
    public final void zzd(List list) {
        this.zzj.zze.zzc();
        this.zze = list;
        this.zzf.zzb(list);
    }

    @Override // com.google.android.libraries.places.internal.zzavy
    public final Object zze() {
        C52609q.m165303x(this.zzg, "Subchannel is not started");
        return this.zzf;
    }
}
