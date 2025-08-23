package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
abstract class zzhi {
    final Unsafe zza;

    public zzhi(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract double zza(Object obj, long j14);

    public abstract float zzb(Object obj, long j14);

    public abstract void zzc(Object obj, long j14, boolean z14);

    public abstract void zzd(Object obj, long j14, double d14);

    public abstract void zze(Object obj, long j14, float f14);

    public abstract boolean zzf(Object obj, long j14);
}
