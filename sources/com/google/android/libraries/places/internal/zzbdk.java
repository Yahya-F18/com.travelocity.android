package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdk implements Runnable {
    final /* synthetic */ zzbdl zza;

    public zzbdk(zzbdl zzbdlVar) {
        this.zza = zzbdlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb.zzv(null);
        this.zza.zzb.zzx(null);
        this.zza.zzb.zzw().zzd(zzaxs.zzi.zze("InternalSubchannel closed transport due to address change"));
    }
}
