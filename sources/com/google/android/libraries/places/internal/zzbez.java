package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbez implements Runnable {
    final /* synthetic */ zzavz zza;
    final /* synthetic */ zzaub zzb;
    final /* synthetic */ zzbfa zzc;

    public zzbez(zzbfa zzbfaVar, zzavz zzavzVar, zzaub zzaubVar) {
        this.zza = zzavzVar;
        this.zzb = zzaubVar;
        this.zzc = zzbfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbfa zzbfaVar = this.zzc;
        zzbfs zzbfsVar = zzbfaVar.zzb;
        if (zzbfaVar != zzbfsVar.zzE() || zzbfsVar.zzF()) {
            return;
        }
        zzbfsVar.zzo(this.zza);
        zzaub zzaubVar = this.zzb;
        if (zzaubVar != zzaub.SHUTDOWN) {
            zzbfa zzbfaVar2 = this.zzc;
            zzbfaVar2.zzb.zzV().zzb(2, "Entering {0} state with picker: {1}", zzaubVar, this.zza);
            zzbfa zzbfaVar3 = this.zzc;
            zzbfaVar3.zzb.zzA().zza(this.zzb);
        }
    }
}
