package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbg implements Runnable {
    final /* synthetic */ zzatx zza;
    final /* synthetic */ zzbbv zzb;

    public zzbbg(zzbbv zzbbvVar, zzatx zzatxVar) {
        this.zza = zzatxVar;
        this.zzb = zzbbvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzp().zzv(this.zza);
    }
}
