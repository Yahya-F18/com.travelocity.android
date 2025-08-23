package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzayl implements Runnable {
    final /* synthetic */ zzaym zza;

    public zzayl(zzaym zzaymVar, zzbol zzbolVar, int i14) {
        this.zza = zzaymVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i14 = zzbom.zza;
            this.zza.zzx().zzc(2);
        } catch (Throwable th4) {
            this.zza.zzE(th4);
        }
    }
}
