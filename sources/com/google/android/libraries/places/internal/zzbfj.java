package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfj implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzbfl zzb;

    public zzbfj(zzbfl zzbflVar, Runnable runnable) {
        this.zza = runnable;
        this.zzb = zzbflVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.run();
        zzbfl zzbflVar = this.zzb;
        zzbfk zzbfkVar = new zzbfk(zzbflVar);
        zzaya zzayaVar = zzbflVar.zzd.zza.zze;
        zzayaVar.zzb(zzbfkVar);
        zzayaVar.zza();
    }
}
