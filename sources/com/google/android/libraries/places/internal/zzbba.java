package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbba implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbbd zzb;

    public zzbba(zzbbd zzbbdVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzm().zzd(this.zza);
    }
}
