package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgw extends zzavz {
    final /* synthetic */ zzbgz zza;
    private final zzbgz zzb;
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    public zzbgw(zzbgz zzbgzVar, zzbgz zzbgzVar2) {
        this.zza = zzbgzVar;
        this.zzb = (zzbgz) C52609q.m165297r(zzbgzVar2, "pickFirstLeafLoadBalancer");
    }

    @Override // com.google.android.libraries.places.internal.zzavz
    public final zzavu zza(zzavv zzavvVar) {
        if (this.zzc.compareAndSet(false, true)) {
            zzbgz zzbgzVar = this.zza;
            final zzbgz zzbgzVar2 = this.zzb;
            zzaya zzayaVarZzd = zzbgzVar.zzj().zzd();
            Objects.requireNonNull(zzbgzVar2);
            zzayaVarZzd.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbgx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzbgzVar2.zze();
                }
            });
            zzayaVarZzd.zza();
        }
        return zzavu.zzd();
    }
}
