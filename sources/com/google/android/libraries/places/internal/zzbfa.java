package com.google.android.libraries.places.internal;

import java.util.concurrent.ScheduledExecutorService;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfa extends zzavs {
    zzayt zza;
    final /* synthetic */ zzbfs zzb;

    @Override // com.google.android.libraries.places.internal.zzavs
    public final /* bridge */ /* synthetic */ zzavy zza(zzavp zzavpVar) {
        this.zzb.zze.zzc();
        C52609q.m165303x(!this.zzb.zzP(), "Channel is being terminated");
        return new zzbfq(this.zzb, zzavpVar);
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final void zzb(zzaub zzaubVar, zzavz zzavzVar) {
        this.zzb.zze.zzc();
        C52609q.m165297r(zzaubVar, "newState");
        C52609q.m165297r(zzavzVar, "newPicker");
        zzbez zzbezVar = new zzbez(this, zzavzVar, zzaubVar);
        zzaya zzayaVar = this.zzb.zze;
        zzayaVar.zzb(zzbezVar);
        zzayaVar.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final void zzc() {
        this.zzb.zze.zzc();
        zzbey zzbeyVar = new zzbey(this);
        zzaya zzayaVar = this.zzb.zze;
        zzayaVar.zzb(zzbeyVar);
        zzayaVar.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final zzaya zzd() {
        return this.zzb.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzavs
    public final ScheduledExecutorService zze() {
        return this.zzb.zzv();
    }
}
