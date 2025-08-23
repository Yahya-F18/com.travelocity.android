package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhf extends zzavz {
    final /* synthetic */ zzbhg zza;
    private final zzavy zzb;
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    public zzbhf(zzbhg zzbhgVar, zzavy zzavyVar) {
        this.zza = zzbhgVar;
        this.zzb = (zzavy) C52609q.m165297r(zzavyVar, "subchannel");
    }

    @Override // com.google.android.libraries.places.internal.zzavz
    public final zzavu zza(zzavv zzavvVar) {
        if (this.zzc.compareAndSet(false, true)) {
            zzaya zzayaVarZzd = this.zza.zzg().zzd();
            zzayaVarZzd.zzb(new zzbhe(this));
            zzayaVarZzd.zza();
        }
        return zzavu.zzd();
    }

    public final /* synthetic */ zzavy zzb() {
        return this.zzb;
    }
}
