package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdx implements Runnable {
    final /* synthetic */ zzbdy zza;

    public zzbdx(zzbdy zzbdyVar) {
        this.zza = zzbdyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbdy zzbdyVar = this.zza;
        zzbdyVar.zzc.zzy().remove(zzbdyVar.zza);
        if (this.zza.zzc.zzE().zzc() == zzaub.SHUTDOWN && this.zza.zzc.zzy().isEmpty()) {
            this.zza.zzc.zzi();
        }
    }
}
