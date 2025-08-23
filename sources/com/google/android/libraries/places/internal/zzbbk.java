package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbk implements Runnable {
    final /* synthetic */ zzauj zza;
    final /* synthetic */ zzbbv zzb;

    public zzbbk(zzbbv zzbbvVar, zzauj zzaujVar) {
        this.zza = zzaujVar;
        this.zzb = zzbbvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzp().zza(this.zza);
    }
}
