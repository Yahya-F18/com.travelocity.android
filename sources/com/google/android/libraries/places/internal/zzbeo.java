package com.google.android.libraries.places.internal;

import java.lang.Thread;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbeo implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzbfs zza;

    public zzbeo(zzbfs zzbfsVar) {
        this.zza = zzbfsVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th4) {
        zzbfs zzbfsVar = this.zza;
        Logger logger = zzbfs.zza;
        Level level = Level.SEVERE;
        String strValueOf = String.valueOf(zzbfsVar.zzc());
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 59);
        sb4.append("[");
        sb4.append(strValueOf);
        sb4.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", sb4.toString(), th4);
        this.zza.zzh(th4);
    }
}
