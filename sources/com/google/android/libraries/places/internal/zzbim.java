package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbim {
    private final AtomicLong zza = new AtomicLong();

    public final long zza(long j14) {
        return this.zza.addAndGet(j14);
    }
}
