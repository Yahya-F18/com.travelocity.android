package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdi implements Runnable {
    final /* synthetic */ zzbea zza;

    public zzbdi(zzbea zzbeaVar) {
        this.zza = zzbeaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzt(null);
        this.zza.zzo().zza(2, "CONNECTING after backoff");
        this.zza.zzh(zzaub.CONNECTING);
        this.zza.zzf();
    }
}
