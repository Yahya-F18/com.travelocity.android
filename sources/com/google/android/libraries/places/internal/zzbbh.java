package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbh implements Runnable {
    final /* synthetic */ zzaum zza;
    final /* synthetic */ zzbbv zzb;

    public zzbbh(zzbbv zzbbvVar, zzaum zzaumVar) {
        this.zza = zzaumVar;
        this.zzb = zzbbvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzp().zzd(this.zza);
    }
}
