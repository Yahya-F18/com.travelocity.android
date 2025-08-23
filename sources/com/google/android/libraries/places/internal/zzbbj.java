package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbj implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzbbv zzb;

    public zzbbj(zzbbv zzbbvVar, int i14) {
        this.zza = i14;
        this.zzb = zzbbvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzp().zzb(this.zza);
    }
}
