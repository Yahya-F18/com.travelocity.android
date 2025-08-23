package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzayr {
    private static final Logger zza = Logger.getLogger(zzayr.class.getName());
    private final String zzb;
    private final AtomicLong zzc;

    public zzayr(String str, long j14) {
        AtomicLong atomicLong = new AtomicLong();
        this.zzc = atomicLong;
        C52609q.m165284e(true, "value must be positive");
        this.zzb = "keepalive time nanos";
        atomicLong.set(Long.MAX_VALUE);
    }

    public final zzayq zza() {
        return new zzayq(this, this.zzc.get(), null);
    }

    public final /* synthetic */ String zzc() {
        return this.zzb;
    }

    public final /* synthetic */ AtomicLong zzd() {
        return this.zzc;
    }
}
