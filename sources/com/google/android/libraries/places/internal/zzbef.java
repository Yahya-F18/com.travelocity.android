package com.google.android.libraries.places.internal;

import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52591a0;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbef implements Runnable {
    private static final Logger zza = Logger.getLogger(zzbef.class.getName());
    private final Runnable zzb;

    public zzbef(Runnable runnable) {
        this.zzb = (Runnable) C52609q.m165297r(runnable, "task");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.run();
        } catch (Throwable th4) {
            zza.logp(Level.SEVERE, "io.grpc.internal.LogExceptionRunnable", "run", "Exception while executing runnable ".concat(String.valueOf(this.zzb)), th4);
            C52591a0.m165210f(th4);
            throw new AssertionError(th4);
        }
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 22);
        sb4.append("LogExceptionRunnable(");
        sb4.append(strValueOf);
        sb4.append(")");
        return sb4.toString();
    }
}
