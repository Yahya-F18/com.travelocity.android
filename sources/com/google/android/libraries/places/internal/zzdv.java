package com.google.android.libraries.places.internal;

import android.os.SystemClock;
import java.time.Duration;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzdv {
    static {
        new zzdv();
    }

    private zzdv() {
        SystemClock.elapsedRealtime();
        Duration.ofMillis(SystemClock.uptimeMillis()).toMillis();
    }

    public static zzdv zza() {
        return new zzdv();
    }
}
