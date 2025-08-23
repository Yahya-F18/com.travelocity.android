package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgr implements Runnable {
    final /* synthetic */ zzbgz zza;

    public zzbgr(zzbgz zzbgzVar) {
        this.zza = zzbgzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzm(null);
        if (this.zza.zzl().zzb()) {
            this.zza.zze();
        }
    }
}
