package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfk implements Runnable {
    final /* synthetic */ zzbfl zza;

    public zzbfk(zzbfl zzbflVar) {
        this.zza = zzbflVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbfl zzbflVar = this.zza;
        zzbfs zzbfsVar = zzbflVar.zzd.zza;
        if (zzbfsVar.zzH() != null) {
            zzbfsVar.zzH().remove(zzbflVar);
            if (this.zza.zzd.zza.zzH().isEmpty()) {
                zzbfs zzbfsVar2 = this.zza.zzd.zza;
                zzbfsVar2.zzf.zza(zzbfsVar2.zzJ(), false);
                this.zza.zzd.zza.zzI(null);
                if (this.zza.zzd.zza.zzM().get()) {
                    this.zza.zzd.zza.zzL().zza(zzbfs.zzc);
                }
            }
        }
    }
}
