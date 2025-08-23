package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zznz implements Runnable {
    private final /* synthetic */ long zza;
    private final /* synthetic */ zznx zzb;

    public zznz(zznx zznxVar, long j14) {
        this.zza = j14;
        this.zzb = zznxVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        zznx.zza(this.zzb, this.zza);
    }
}
