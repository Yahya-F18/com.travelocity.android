package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdj implements Runnable {
    final /* synthetic */ zzbea zza;

    public zzbdj(zzbea zzbeaVar) {
        this.zza = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzE().zzc() == zzaub.IDLE) {
            this.zza.zzo().zza(2, "CONNECTING as requested");
            this.zza.zzh(zzaub.CONNECTING);
            this.zza.zzf();
        }
    }
}
