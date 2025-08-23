package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaxx implements Runnable {
    final /* synthetic */ zzaxy zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzaya zzc;

    public zzaxx(zzaya zzayaVar, zzaxy zzaxyVar, Runnable runnable) {
        this.zza = zzaxyVar;
        this.zzb = runnable;
        this.zzc = zzayaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaya zzayaVar = this.zzc;
        zzayaVar.zzb(this.zza);
        zzayaVar.zza();
    }

    public final String toString() {
        return String.valueOf(this.zzb.toString()).concat("(scheduled in SynchronizationContext)");
    }
}
