package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbca implements Runnable {
    final /* synthetic */ zzbcg zza;
    private final zzaxa zzb;

    public zzbca(zzbcg zzbcgVar, zzaxa zzaxaVar) {
        this.zza = zzbcgVar;
        this.zzb = (zzaxa) C52609q.m165297r(zzaxaVar, "savedListener");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z14;
        zzaya zzayaVarZzj;
        zzbbz zzbbzVar;
        zzauo zzauoVarZzf;
        final zzaxb zzaxbVarZza;
        Logger logger = zzbcg.zzg;
        Level level = Level.FINER;
        if (logger.isLoggable(level)) {
            zzbcg.zzg.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Attempting DNS resolution of ".concat(String.valueOf(this.zza.zzh())));
        }
        final zzbbx zzbbxVarZze = null;
        try {
            try {
                zzauoVarZzf = this.zza.zzf();
                zzaxbVarZza = zzaxc.zza();
            } catch (IOException e14) {
                zzaya zzayaVarZzj2 = this.zza.zzj();
                zzayaVarZzj2.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbcd
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zza(e14);
                    }
                });
                zzayaVarZzj2.zza();
            }
            if (zzauoVarZzf != null) {
                if (zzbcg.zzg.isLoggable(level)) {
                    Logger logger2 = zzbcg.zzg;
                    String string = zzauoVarZzf.toString();
                    StringBuilder sb4 = new StringBuilder(string.length() + 20);
                    sb4.append("Using proxy address ");
                    sb4.append(string);
                    logger2.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", sb4.toString());
                }
                zzaxbVarZza.zza(zzaxu.zza(Collections.singletonList(zzauoVarZzf)));
            } else {
                zzbbxVarZze = this.zza.zze(false);
                if (zzbbxVarZze.zza() != null) {
                    zzaya zzayaVarZzj3 = this.zza.zzj();
                    zzayaVarZzj3.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbcc
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzc(zzbbxVarZze);
                        }
                    });
                    zzayaVarZzj3.zza();
                    z14 = zzbbxVarZze.zza() == null;
                    zzbcg zzbcgVar = this.zza;
                    zzbbzVar = new zzbbz(this, z14);
                    zzayaVarZzj = zzbcgVar.zzj();
                    zzayaVarZzj.zzb(zzbbzVar);
                    zzayaVarZzj.zza();
                }
                if (zzbbxVarZze.zzc() != null) {
                    zzaxbVarZza.zza(zzaxu.zza(zzbbxVarZze.zzc()));
                }
                if (zzbbxVarZze.zze() != null) {
                    zzaxbVarZza.zzb(zzbbxVarZze.zze());
                }
            }
            zzaya zzayaVarZzj4 = this.zza.zzj();
            zzayaVarZzj4.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbcb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzb(zzaxbVarZza);
                }
            });
            zzayaVarZzj4.zza();
            z14 = zzbbxVarZze != null && zzbbxVarZze.zza() == null;
            zzbcg zzbcgVar2 = this.zza;
            zzbbzVar = new zzbbz(this, z14);
            zzayaVarZzj = zzbcgVar2.zzj();
            zzayaVarZzj.zzb(zzbbzVar);
            zzayaVarZzj.zza();
        } catch (Throwable th4) {
            z14 = 0 != 0 && zzbbxVarZze.zza() == null;
            zzbcg zzbcgVar3 = this.zza;
            zzbbz zzbbzVar2 = new zzbbz(this, z14);
            zzaya zzayaVarZzj5 = zzbcgVar3.zzj();
            zzayaVarZzj5.zzb(zzbbzVar2);
            zzayaVarZzj5.zza();
            throw th4;
        }
    }

    public final /* synthetic */ void zza(IOException iOException) {
        String strZzh = this.zza.zzh();
        zzaxb zzaxbVarZza = zzaxc.zza();
        zzaxbVarZza.zza(zzaxu.zzb(zzaxs.zzi.zze("Unable to resolve host ".concat(String.valueOf(strZzh))).zzd(iOException)));
        this.zzb.zza(zzaxbVarZza.zzc());
    }

    public final /* synthetic */ void zzb(zzaxb zzaxbVar) {
        this.zzb.zza(zzaxbVar.zzc());
    }

    public final /* synthetic */ void zzc(zzbbx zzbbxVar) {
        zzaxs zzaxsVarZza = zzbbxVar.zza();
        zzaxb zzaxbVarZza = zzaxc.zza();
        zzaxbVarZza.zza(zzaxu.zzb(zzaxsVarZza));
        this.zzb.zza(zzaxbVarZza.zzc());
    }
}
