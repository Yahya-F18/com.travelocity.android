package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzayt {
    final /* synthetic */ zzayy zza;
    private final zzavs zzb;
    private zzawb zzc;
    private zzawd zzd;

    public zzayt(zzayy zzayyVar, zzavs zzavsVar) {
        this.zza = zzayyVar;
        this.zzb = zzavsVar;
        zzawd zzawdVarZzb = zzayyVar.zzc().zzb(zzayyVar.zzd());
        this.zzd = zzawdVarZzb;
        if (zzawdVarZzb != null) {
            this.zzc = zzawdVarZzb.zza(zzavsVar);
            return;
        }
        String strZzd = zzayyVar.zzd();
        StringBuilder sb4 = new StringBuilder(String.valueOf(strZzd).length() + 182);
        sb4.append("Could not find policy '");
        sb4.append(strZzd);
        sb4.append("'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
        throw new IllegalStateException(sb4.toString());
    }

    public final zzaxs zza(zzavx zzavxVar) {
        zzbjq zzbjqVar = (zzbjq) zzavxVar.zze();
        byte[] bArr = null;
        if (zzbjqVar == null) {
            try {
                zzayy zzayyVar = this.zza;
                zzbjqVar = new zzbjq(zzayyVar.zzb(zzayyVar.zzd(), "using default policy"), null);
            } catch (zzayx e14) {
                this.zzb.zzb(zzaub.TRANSIENT_FAILURE, new zzayv(zzaxs.zzh.zze(e14.getMessage())));
                this.zzc.zzd();
                this.zzd = null;
                this.zzc = new zzayw(bArr);
                return zzaxs.zza;
            }
        }
        if (this.zzd == null || !zzbjqVar.zza.zzd().equals(this.zzd.zzd())) {
            this.zzb.zzb(zzaub.CONNECTING, new zzayu(bArr));
            this.zzc.zzd();
            zzawd zzawdVar = zzbjqVar.zza;
            this.zzd = zzawdVar;
            zzawb zzawbVar = this.zzc;
            this.zzc = zzawdVar.zza(this.zzb);
            zzavs zzavsVar = this.zzb;
            ((zzbfa) zzavsVar).zzb.zzV().zzb(2, "Load balancer changed from {0} to {1}", zzawbVar.getClass().getSimpleName(), this.zzc.getClass().getSimpleName());
        }
        Object obj = zzbjqVar.zzb;
        if (obj != null) {
            ((zzbfa) this.zzb).zzb.zzV().zzb(1, "Load-balancing config: {0}", obj);
        }
        zzawb zzawbVar2 = this.zzc;
        zzavw zzavwVarZza = zzavx.zza();
        zzavwVarZza.zza(zzavxVar.zzc());
        zzavwVarZza.zzb(zzavxVar.zzd());
        zzavwVarZza.zzc(obj);
        return zzawbVar2.zzb(zzavwVarZza.zzd());
    }

    public final void zzb() {
        this.zzc.zzd();
        this.zzc = null;
    }

    public final zzawb zzc() {
        return this.zzc;
    }
}
