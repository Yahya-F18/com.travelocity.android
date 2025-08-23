package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbo implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbbv zzb;

    public zzbbo(zzbbv zzbbvVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbbvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzp().zzl(this.zza);
    }
}
