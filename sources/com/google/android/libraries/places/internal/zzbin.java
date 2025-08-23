package com.google.android.libraries.places.internal;

import java.util.concurrent.Future;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbin {
    final Object zza;
    Future zzb;
    boolean zzc;

    public zzbin(Object obj) {
        this.zza = obj;
    }

    public final void zza(Future future) {
        boolean z14;
        synchronized (this.zza) {
            try {
                z14 = this.zzc;
                if (!z14) {
                    this.zzb = future;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z14) {
            future.cancel(false);
        }
    }

    public final Future zzb() {
        this.zzc = true;
        return this.zzb;
    }
}
