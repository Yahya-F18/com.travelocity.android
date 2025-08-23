package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfb implements Runnable {
    final /* synthetic */ zzaxs zza;
    final /* synthetic */ zzbfc zzb;

    public zzbfb(zzbfc zzbfcVar, zzaxs zzaxsVar) {
        this.zza = zzaxsVar;
        this.zzb = zzbfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzb(this.zza);
    }
}
