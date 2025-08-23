package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbas implements Runnable {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbav zzb;

    public zzbas(zzbav zzbavVar, Object obj) {
        this.zza = obj;
        this.zzb = zzbavVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zzb(this.zza);
    }
}
