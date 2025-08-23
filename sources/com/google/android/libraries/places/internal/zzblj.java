package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblj implements Runnable {
    final /* synthetic */ zzbll zza;

    public zzblj(zzbll zzbllVar) {
        this.zza = zzbllVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbll zzbllVar = this.zza;
        zzbllVar.zzE().execute(zzbllVar.zzH());
        synchronized (this.zza.zzC()) {
            this.zza.zzQ(Integer.MAX_VALUE);
            this.zza.zzr();
        }
    }
}
