package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblk implements Runnable, zzbms {
    final zzbmt zza;
    final /* synthetic */ zzbll zzc;
    private final zzblo zzd = new zzblo(Level.FINE, zzbll.class);
    boolean zzb = true;

    public zzblk(zzbll zzbllVar, zzbmt zzbmtVar) {
        this.zzc = zzbllVar;
        this.zza = zzbmtVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        zzaxs zzaxsVarZzL;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.zza.zza(this)) {
            try {
                zzbll zzbllVar = this.zzc;
                if (zzbllVar.zzS() != null) {
                    zzbllVar.zzS().zza();
                }
            } catch (Throwable th4) {
                try {
                    this.zzc.zzu(0, zzbmr.PROTOCOL_ERROR, zzaxs.zzh.zze("error in frame handler").zzd(th4));
                } catch (Throwable th5) {
                    try {
                        this.zza.close();
                    } catch (IOException e14) {
                        zzbll.zze.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e14);
                    } catch (RuntimeException e15) {
                        if (!"bio == null".equals(e15.getMessage())) {
                            throw e15;
                        }
                    }
                    this.zzc.zzz().zze();
                    Thread.currentThread().setName(name);
                    throw th5;
                }
            }
        }
        synchronized (this.zzc.zzC()) {
            zzaxsVarZzL = this.zzc.zzL();
        }
        if (zzaxsVarZzL == null) {
            zzaxsVarZzL = zzaxs.zzi.zze("End of stream or IOException");
        }
        this.zzc.zzu(0, zzbmr.INTERNAL_ERROR, zzaxsVarZzL);
        try {
            this.zza.close();
        } catch (IOException e16) {
            zzbll.zze.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e16);
        } catch (RuntimeException e17) {
            if (!"bio == null".equals(e17.getMessage())) {
                throw e17;
            }
        }
        this.zzc.zzz().zze();
        Thread.currentThread().setName(name);
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zza(boolean z14, int i14, zzbox zzboxVar, int i15, int i16) throws IOException {
        this.zzd.zza(1, i14, zzboxVar.getZzb(), i15, z14);
        zzbld zzbldVarZzp = this.zzc.zzp(i14);
        if (zzbldVarZzp != null) {
            long j14 = i15;
            zzboxVar.zzg(j14);
            zzbov zzbovVar = new zzbov();
            zzbovVar.zzc(zzboxVar.getZzb(), j14);
            zzbldVarZzp.zzx().zzI();
            int i17 = zzbom.zza;
            synchronized (this.zzc.zzC()) {
                zzbldVarZzp.zzx().zzH(zzbovVar, z14, i16 - i15);
            }
        } else {
            if (!this.zzc.zzo(i14)) {
                zzbll zzbllVar = this.zzc;
                zzbmr zzbmrVar = zzbmr.PROTOCOL_ERROR;
                StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 34);
                sb4.append("Received data for unknown stream: ");
                sb4.append(i14);
                zzbllVar.zzt(zzbmrVar, sb4.toString());
                return;
            }
            synchronized (this.zzc.zzC()) {
                this.zzc.zzA().zzb(i14, zzbmr.STREAM_CLOSED);
            }
            zzboxVar.zzt(i15);
        }
        zzbll zzbllVar2 = this.zzc;
        zzbllVar2.zzG(zzbllVar2.zzF() + i16);
        zzbll zzbllVar3 = this.zzc;
        if (zzbllVar3.zzF() >= zzbllVar3.zzx() * 0.5f) {
            synchronized (zzbllVar3.zzC()) {
                this.zzc.zzA().zzk(0, r8.zzF());
            }
            this.zzc.zzG(0);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zzb(int i14, zzbmr zzbmrVar) {
        boolean z14 = true;
        this.zzd.zzc(1, i14, zzbmrVar);
        zzaxs zzaxsVarZzf = zzbll.zzq(zzbmrVar).zzf("Rst Stream");
        if (zzaxsVarZzf.zzg() != zzaxp.CANCELLED && zzaxsVarZzf.zzg() != zzaxp.DEADLINE_EXCEEDED) {
            z14 = false;
        }
        boolean z15 = z14;
        synchronized (this.zzc.zzC()) {
            try {
                zzbld zzbldVar = (zzbld) this.zzc.zzD().get(Integer.valueOf(i14));
                if (zzbldVar != null) {
                    zzbldVar.zzx().zzI();
                    int i15 = zzbom.zza;
                    this.zzc.zzn(i14, zzaxsVarZzf, zzbmrVar == zzbmr.REFUSED_STREAM ? zzazp.REFUSED : zzazp.PROCESSED, z15, null, null);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zzc(boolean z14, zzbng zzbngVar) {
        boolean zZza;
        this.zzd.zze(1, zzbngVar);
        synchronized (this.zzc.zzC()) {
            try {
                if (zzbngVar.zzb(4)) {
                    this.zzc.zzQ(zzbngVar.zzc(4));
                }
                if (zzbngVar.zzb(7)) {
                    zZza = this.zzc.zzB().zza(zzbngVar.zzc(7));
                } else {
                    zZza = false;
                }
                if (this.zzb) {
                    zzbll zzbllVar = this.zzc;
                    zzbgd zzbgdVarZzz = zzbllVar.zzz();
                    zzatc zzatcVarZzJ = zzbllVar.zzJ();
                    zzbgdVarZzz.zza(zzatcVarZzJ);
                    zzbllVar.zzK(zzatcVarZzJ);
                    this.zzc.zzz().zzb();
                    this.zzb = false;
                }
                this.zzc.zzA().zza(zzbngVar);
                if (zZza) {
                    this.zzc.zzB().zzf();
                }
                this.zzc.zzr();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zzd(boolean z14, int i14, int i15) {
        zzbde zzbdeVar;
        long j14 = (i14 << 32) | (i15 & 4294967295L);
        this.zzd.zzf(1, j14);
        if (!z14) {
            synchronized (this.zzc.zzC()) {
                this.zzc.zzA().zzc(true, i14, i15);
            }
            return;
        }
        synchronized (this.zzc.zzC()) {
            try {
                zzbll zzbllVar = this.zzc;
                zzbdeVar = null;
                if (zzbllVar.zzM() == null) {
                    zzbll.zze.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", "Received unexpected ping ack. No ping outstanding");
                } else if (zzbllVar.zzM().zza() == j14) {
                    zzbll zzbllVar2 = this.zzc;
                    zzbde zzbdeVarZzM = zzbllVar2.zzM();
                    zzbllVar2.zzN(null);
                    zzbdeVar = zzbdeVarZzM;
                } else {
                    zzbll.zze.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "ping", String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(this.zzc.zzM().zza()), Long.valueOf(j14)));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (zzbdeVar != null) {
            zzbdeVar.zzb();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zze(int i14, zzbmr zzbmrVar, zzboz zzbozVar) {
        this.zzd.zzi(1, i14, zzbmrVar, zzbozVar);
        if (zzbmrVar == zzbmr.ENHANCE_YOUR_CALM) {
            String strZze = zzbozVar.zze();
            int i15 = zzbll.zzc;
            zzbll.zze.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "goAway", String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strZze));
            if ("too_many_pings".equals(strZze)) {
                this.zzc.zzT().run();
            }
        }
        zzaxs zzaxsVarZzf = zzbcy.zza(zzbmrVar.zzs).zzf("Received Goaway");
        if (zzbozVar.zzj() > 0) {
            zzaxsVarZzf = zzaxsVarZzf.zzf(zzbozVar.zze());
        }
        this.zzc.zzu(i14, null, zzaxsVarZzf);
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zzf(int i14, int i15, List list) throws IOException {
        this.zzd.zzh(1, i14, i15, list);
        synchronized (this.zzc.zzC()) {
            this.zzc.zzA().zzb(i14, zzbmr.PROTOCOL_ERROR);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.places.internal.zzbms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzg(int r5, long r6) {
        /*
            r4 = this;
            com.google.android.libraries.places.internal.zzblo r0 = r4.zzd
            r1 = 1
            r0.zzj(r1, r5, r6)
            com.google.android.libraries.places.internal.zzbll r0 = r4.zzc
            java.lang.Object r0 = r0.zzC()
            monitor-enter(r0)
            if (r5 != 0) goto L1e
            com.google.android.libraries.places.internal.zzbll r4 = r4.zzc     // Catch: java.lang.Throwable -> L1c
            com.google.android.libraries.places.internal.zzblz r4 = r4.zzB()     // Catch: java.lang.Throwable -> L1c
            r5 = 0
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L1c
            r4.zzb(r5, r6)     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            return
        L1c:
            r4 = move-exception
            goto L73
        L1e:
            com.google.android.libraries.places.internal.zzbll r2 = r4.zzc     // Catch: java.lang.Throwable -> L1c
            java.util.Map r2 = r2.zzD()     // Catch: java.lang.Throwable -> L1c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L1c
            com.google.android.libraries.places.internal.zzbld r2 = (com.google.android.libraries.places.internal.zzbld) r2     // Catch: java.lang.Throwable -> L1c
            r3 = 0
            if (r2 == 0) goto L45
            com.google.android.libraries.places.internal.zzbll r1 = r4.zzc     // Catch: java.lang.Throwable -> L1c
            com.google.android.libraries.places.internal.zzblz r1 = r1.zzB()     // Catch: java.lang.Throwable -> L1c
            com.google.android.libraries.places.internal.zzblc r2 = r2.zzx()     // Catch: java.lang.Throwable -> L1c
            com.google.android.libraries.places.internal.zzblw r2 = r2.zzK()     // Catch: java.lang.Throwable -> L1c
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L1c
            r1.zzb(r2, r6)     // Catch: java.lang.Throwable -> L1c
        L43:
            r1 = r3
            goto L4d
        L45:
            com.google.android.libraries.places.internal.zzbll r6 = r4.zzc     // Catch: java.lang.Throwable -> L1c
            boolean r6 = r6.zzo(r5)     // Catch: java.lang.Throwable -> L1c
            if (r6 != 0) goto L43
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L72
            com.google.android.libraries.places.internal.zzbll r4 = r4.zzc
            com.google.android.libraries.places.internal.zzbmr r6 = com.google.android.libraries.places.internal.zzbmr.PROTOCOL_ERROR
            java.lang.String r7 = java.lang.String.valueOf(r5)
            int r7 = r7.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r7 = r7 + 43
            r0.<init>(r7)
            java.lang.String r7 = "Received window_update for unknown stream: "
            r0.append(r7)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.zzt(r6, r5)
        L72:
            return
        L73:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzblk.zzg(int, long):void");
    }

    @Override // com.google.android.libraries.places.internal.zzbms
    public final void zzh(boolean z14, boolean z15, int i14, int i15, List list, int i16) {
        boolean z16 = true;
        this.zzd.zzb(1, i14, list, z15);
        zzaxs zzaxsVarZze = null;
        if (this.zzc.zzU() != Integer.MAX_VALUE) {
            long jZzj = 0;
            for (int i17 = 0; i17 < list.size(); i17++) {
                zzbmv zzbmvVar = (zzbmv) list.get(i17);
                jZzj += zzbmvVar.zzf.zzj() + 32 + zzbmvVar.zzg.zzj();
            }
            int iMin = (int) Math.min(jZzj, 2147483647L);
            if (iMin > this.zzc.zzU()) {
                zzaxsVarZze = zzaxs.zzf.zze(String.format(Locale.US, "Response %s metadata larger than %d: %d", true != z15 ? "header" : "trailer", Integer.valueOf(this.zzc.zzU()), Integer.valueOf(iMin)));
            }
        }
        synchronized (this.zzc.zzC()) {
            try {
                zzbld zzbldVar = (zzbld) this.zzc.zzD().get(Integer.valueOf(i14));
                if (zzbldVar == null) {
                    if (this.zzc.zzo(i14)) {
                        this.zzc.zzA().zzb(i14, zzbmr.STREAM_CLOSED);
                    }
                } else if (zzaxsVarZze == null) {
                    zzbldVar.zzx().zzI();
                    int i18 = zzbom.zza;
                    zzbldVar.zzx().zzG(list, z15);
                } else {
                    if (!z15) {
                        this.zzc.zzA().zzb(i14, zzbmr.CANCEL);
                    }
                    zzbldVar.zzx().zzg(zzaxsVarZze, zzazp.PROCESSED, false, new zzawq());
                }
                z16 = false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z16) {
            zzbll zzbllVar = this.zzc;
            zzbmr zzbmrVar = zzbmr.PROTOCOL_ERROR;
            StringBuilder sb4 = new StringBuilder(String.valueOf(i14).length() + 36);
            sb4.append("Received header for unknown stream: ");
            sb4.append(i14);
            zzbllVar.zzt(zzbmrVar, sb4.toString());
        }
    }
}
