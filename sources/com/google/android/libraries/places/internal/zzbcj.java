package com.google.android.libraries.places.internal;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbcj {
    private final Random zza = new Random();
    private final long zzb;
    private final long zzc;
    private long zzd;

    public zzbcj() {
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        this.zzb = nanos;
        this.zzc = TimeUnit.MINUTES.toNanos(2L);
        this.zzd = nanos;
    }

    public final long zza() {
        long j14 = this.zzd;
        double d14 = j14;
        this.zzd = Math.min((long) (1.6d * d14), this.zzc);
        double d15 = 0.2d * d14;
        double d16 = d14 * (-0.2d);
        C52609q.m165283d(d15 >= d16);
        return j14 + ((long) ((this.zza.nextDouble() * (d15 - d16)) + d16));
    }
}
