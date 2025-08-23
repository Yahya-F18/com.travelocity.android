package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbfe implements Runnable {
    final /* synthetic */ zzbfm zza;

    public zzbfe(zzbfm zzbfmVar) {
        this.zza = zzbfmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbfm zzbfmVar = this.zza;
        if (zzbfmVar.zza.zzH() == null) {
            if (zzbfmVar.zzf().get() == zzbfs.zzh) {
                this.zza.zzf().set(null);
            }
            this.zza.zza.zzL().zza(zzbfs.zzc);
        }
    }
}
