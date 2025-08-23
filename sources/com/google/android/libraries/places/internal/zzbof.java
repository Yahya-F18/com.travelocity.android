package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbof extends zzbob {
    final /* synthetic */ zzbog zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbof(zzbog zzbogVar) {
        super(zzbogVar);
        this.zzb = zzbogVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbob, com.google.android.libraries.places.internal.zzboa, com.google.android.libraries.places.internal.zzavs
    public final void zzb(zzaub zzaubVar, zzavz zzavzVar) {
        super.zzb(zzaubVar, zzavzVar);
        zzbog zzbogVar = this.zzb;
        if (((zzboe) zzbogVar.zzb).zzf || zzaubVar != zzaub.IDLE) {
            return;
        }
        zzbogVar.zzd().zze();
    }
}
