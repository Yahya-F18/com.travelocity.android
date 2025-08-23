package com.google.android.libraries.places.internal;

import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgs implements zzawa {
    final /* synthetic */ zzbgz zza;
    private zzbgy zzb;

    public /* synthetic */ zzbgs(zzbgz zzbgzVar, byte[] bArr) {
        this.zza = zzbgzVar;
    }

    @Override // com.google.android.libraries.places.internal.zzawa
    public final void zza(zzauc zzaucVar) {
        if (this.zza.zzn()) {
            zzbgz.zzf.logp(Level.WARNING, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{zzaucVar, this.zzb.zzf()});
            return;
        }
        zzbgz.zzf.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Received health status {0} for subchannel {1}", new Object[]{zzaucVar, this.zzb.zzf()});
        this.zzb.zzi(zzaucVar);
        if (this.zza.zzl().zza()) {
            zzbgy zzbgyVar = this.zzb;
            zzbgz zzbgzVar = this.zza;
            if (zzbgyVar == zzbgzVar.zzk().get(zzbgzVar.zzl().zzd())) {
                this.zza.zzh(this.zzb);
            }
        }
    }

    public final /* synthetic */ void zzb(zzbgy zzbgyVar) {
        this.zzb = zzbgyVar;
    }
}
