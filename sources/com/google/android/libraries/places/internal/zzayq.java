package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzayq {
    final /* synthetic */ zzayr zza;
    private final long zzb;

    public /* synthetic */ zzayq(zzayr zzayrVar, long j14, byte[] bArr) {
        this.zza = zzayrVar;
        this.zzb = j14;
    }

    public final void zza() {
        AtomicLong atomicLongZzd = this.zza.zzd();
        long j14 = this.zzb;
        long jMax = Math.max(j14 + j14, j14);
        if (atomicLongZzd.compareAndSet(j14, jMax)) {
            String strZzc = this.zza.zzc();
            zzayr.zza.logp(Level.WARNING, "io.grpc.internal.AtomicBackoff$State", "backoff", "Increased {0} to {1}", new Object[]{strZzc, Long.valueOf(jMax)});
        }
    }
}
