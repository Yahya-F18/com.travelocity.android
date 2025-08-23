package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbai implements Runnable {
    final /* synthetic */ StringBuilder zza;
    final /* synthetic */ zzbaw zzb;

    public zzbai(zzbaw zzbawVar, StringBuilder sb4) {
        this.zza = sb4;
        this.zzb = zzbawVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzh(zzaxs.zzd.zze(this.zza.toString()), true);
    }
}
