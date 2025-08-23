package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public class zzbob extends zzboa {
    final /* synthetic */ zzboc zza;

    public zzbob(zzboc zzbocVar) {
        this.zza = zzbocVar;
    }

    @Override // com.google.android.libraries.places.internal.zzboa, com.google.android.libraries.places.internal.zzavs
    public void zzb(zzaub zzaubVar, zzavz zzavzVar) {
        zzboc zzbocVar = this.zza;
        if (zzbocVar.zzh() == zzaub.SHUTDOWN) {
            return;
        }
        zzbocVar.zzi(zzaubVar);
        this.zza.zzj(zzavzVar);
        zzboe zzboeVar = this.zza.zza;
        if (zzboeVar.zzf) {
            return;
        }
        zzboeVar.zzf();
    }

    @Override // com.google.android.libraries.places.internal.zzboa
    public final zzavs zzf() {
        return this.zza.zza.zzl();
    }
}
