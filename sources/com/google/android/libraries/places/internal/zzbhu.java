package com.google.android.libraries.places.internal;

import java.lang.Thread;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhu implements Thread.UncaughtExceptionHandler {
    public zzbhu(zzbjd zzbjdVar) {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th4) {
        throw new zzaxv(zzaxs.zzb(th4).zze("Uncaught exception in the SynchronizationContext. Re-thrown."), null);
    }
}
