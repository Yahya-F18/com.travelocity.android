package com.google.android.libraries.places.internal;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbjo implements Executor, Runnable {
    private static final Logger zza = Logger.getLogger(zzbjo.class.getName());
    private static final zzbjl zzb;
    private final Executor zzc;
    private final Queue zzd = new ConcurrentLinkedQueue();
    private volatile int zze = 0;

    static {
        zzbjl zzbjnVar;
        byte[] bArr = null;
        try {
            zzbjnVar = new zzbjm(AtomicIntegerFieldUpdater.newUpdater(zzbjo.class, "zze"), bArr);
        } catch (Throwable th4) {
            zza.logp(Level.SEVERE, "io.grpc.internal.SerializingExecutor", "getAtomicHelper", "FieldUpdaterAtomicHelper failed", th4);
            zzbjnVar = new zzbjn(bArr);
        }
        zzb = zzbjnVar;
    }

    public zzbjo(Executor executor) {
        C52609q.m165297r(executor, "'executor' must not be null.");
        this.zzc = executor;
    }

    private final void zzc(Runnable runnable) {
        if (zzb.zza(this, 0, -1)) {
            try {
                this.zzc.execute(this);
            } catch (Throwable th4) {
                if (runnable != null) {
                    this.zzd.remove(runnable);
                }
                zzb.zzb(this, 0);
                throw th4;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zzd.add((Runnable) C52609q.m165297r(runnable, "'r' must not be null."));
        zzc(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        try {
            Executor executor = this.zzc;
            while (executor == this.zzc && (runnable = (Runnable) this.zzd.poll()) != null) {
                try {
                    runnable.run();
                } catch (RuntimeException e14) {
                    Logger logger = zza;
                    Level level = Level.SEVERE;
                    String string = runnable.toString();
                    StringBuilder sb4 = new StringBuilder(string.length() + 35);
                    sb4.append("Exception while executing runnable ");
                    sb4.append(string);
                    logger.logp(level, "io.grpc.internal.SerializingExecutor", "run", sb4.toString(), (Throwable) e14);
                }
            }
            zzb.zzb(this, 0);
            if (this.zzd.isEmpty()) {
                return;
            }
            zzc(null);
        } catch (Throwable th4) {
            zzb.zzb(this, 0);
            throw th4;
        }
    }

    public final /* synthetic */ int zza() {
        return this.zze;
    }

    public final /* synthetic */ void zzb(int i14) {
        this.zze = i14;
    }
}
