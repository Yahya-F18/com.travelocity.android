package com.google.android.libraries.places.internal;

import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfc extends zzaxa {
    final zzbfa zza;
    final zzaxe zzb;
    final /* synthetic */ zzbfs zzc;

    public zzbfc(zzbfs zzbfsVar, zzbfa zzbfaVar, zzaxe zzaxeVar) {
        this.zzc = zzbfsVar;
        this.zza = (zzbfa) C52609q.m165297r(zzbfaVar, "helperImpl");
        this.zzb = (zzaxe) C52609q.m165297r(zzaxeVar, "resolver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzaxs zzaxsVar) {
        zzbfs.zza.logp(Level.WARNING, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{this.zzc.zzc(), zzaxsVar});
        this.zzc.zzX().zzd();
        zzbfs zzbfsVar = this.zzc;
        if (zzbfsVar.zzaj() != 3) {
            zzbfsVar.zzV().zzb(3, "Failed to resolve name: {0}", zzaxsVar);
            this.zzc.zzak(3);
        }
        zzbfa zzbfaVar = this.zza;
        if (zzbfaVar != this.zzc.zzE()) {
            return;
        }
        zzbfaVar.zza.zzc().zzc(zzaxsVar);
    }

    @Override // com.google.android.libraries.places.internal.zzaxa
    public final zzaxs zza(zzaxc zzaxcVar) {
        zzbgc zzbgcVar;
        this.zzc.zze.zzc();
        if (this.zzc.zzD() != this.zzb) {
            return zzaxs.zza;
        }
        zzaxu zzaxuVarZzb = zzaxcVar.zzb();
        if (!zzaxuVarZzb.zzc()) {
            zzb(zzaxuVarZzb.zze());
            return zzaxuVarZzb.zze();
        }
        List list = (List) zzaxuVarZzb.zzd();
        this.zzc.zzV().zzb(1, "Resolved address: {0}, config={1}", list, zzaxcVar.zzc());
        zzbfs zzbfsVar = this.zzc;
        if (zzbfsVar.zzaj() != 2) {
            zzbfsVar.zzV().zzb(2, "Address resolved: {0}", list);
            this.zzc.zzak(2);
        }
        zzawy zzawyVarZzd = zzaxcVar.zzd();
        zzavc zzavcVar = (zzavc) zzaxcVar.zzc().zza(zzavc.zza);
        zzbgc zzbgcVarZzY = (zzawyVarZzd == null || zzawyVarZzd.zzc() == null) ? null : (zzbgc) zzawyVarZzd.zzc();
        zzaxs zzaxsVarZzd = zzawyVarZzd != null ? zzawyVarZzd.zzd() : null;
        zzbfs zzbfsVar2 = this.zzc;
        if (zzbfsVar2.zzac()) {
            if (zzbgcVarZzY != null) {
                if (zzavcVar != null) {
                    zzbfsVar2.zzX().zzc(zzavcVar);
                    if (zzbgcVarZzY.zzb() != null) {
                        this.zzc.zzV().zza(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                    }
                } else {
                    zzbfsVar2.zzX().zzc(zzbgcVarZzY.zzb());
                }
            } else if (zzaxsVarZzd == null) {
                zzbfsVar2.zzX().zzc(null);
                zzbgcVarZzY = zzbfs.zzg;
            } else {
                if (!zzbfsVar2.zzaa()) {
                    zzbfsVar2.zzV().zza(2, "Fallback to error due to invalid first service config without default config");
                    zzaxs zzaxsVarZzd2 = zzawyVarZzd.zzd();
                    C52609q.m165284e(!zzaxsVarZzd2.zzj(), "the error status must not be OK");
                    zzbfs zzbfsVar3 = this.zzc;
                    zzbfb zzbfbVar = new zzbfb(this, zzaxsVarZzd2);
                    zzaya zzayaVar = zzbfsVar3.zze;
                    zzayaVar.zzb(zzbfbVar);
                    zzayaVar.zza();
                    return zzawyVarZzd.zzd();
                }
                zzbgcVarZzY = zzbfsVar2.zzY();
            }
            if (!zzbgcVarZzY.equals(this.zzc.zzY())) {
                this.zzc.zzV().zzb(2, "Service config changed{0}", zzbgcVarZzY == zzbfs.zzg ? " to empty" : "");
                this.zzc.zzZ(zzbgcVarZzY);
                this.zzc.zzah().zza = zzbgcVarZzY.zzd();
            }
            try {
                this.zzc.zzab(true);
            } catch (RuntimeException e14) {
                zzbfs zzbfsVar4 = this.zzc;
                Logger logger = zzbfs.zza;
                Level level = Level.WARNING;
                String strValueOf = String.valueOf(zzbfsVar4.zzc());
                StringBuilder sb4 = new StringBuilder(strValueOf.length() + 51);
                sb4.append("[");
                sb4.append(strValueOf);
                sb4.append("] Unexpected exception from parsing service config");
                logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "onResult2", sb4.toString(), (Throwable) e14);
            }
            zzbgcVar = zzbgcVarZzY;
        } else {
            if (zzbgcVarZzY != null) {
                zzbfsVar2.zzV().zza(2, "Service config from name resolver discarded by channel settings");
            }
            zzbfs zzbfsVar5 = this.zzc;
            if (zzavcVar != null) {
                zzbfsVar5.zzV().zza(2, "Config selector from name resolver discarded by channel settings");
            }
            zzbfs zzbfsVar6 = this.zzc;
            zzbgcVar = zzbfs.zzg;
            zzbfsVar6.zzX().zzc(zzbgcVar.zzb());
        }
        zzatc zzatcVarZzc = zzaxcVar.zzc();
        if (this.zza != this.zzc.zzE()) {
            return zzaxs.zza;
        }
        zzata zzataVarZzc = zzatcVarZzc.zzc();
        zzataVarZzc.zzb(zzavc.zza);
        Map mapZza = zzbgcVar.zza();
        if (mapZza != null) {
            zzataVarZzc.zza(zzawb.zza, mapZza);
            zzataVarZzc.zzc();
        }
        zzatc zzatcVarZzc2 = zzataVarZzc.zzc();
        zzavw zzavwVarZza = zzavx.zza();
        zzavwVarZza.zza((List) zzaxuVarZzb.zzd());
        zzavwVarZza.zzb(zzatcVarZzc2);
        zzavwVarZza.zzc(zzbgcVar.zzc());
        return this.zza.zza.zza(zzavwVarZza.zzd());
    }
}
