package com.google.android.libraries.places.internal;

import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaya implements Executor {
    private final Thread.UncaughtExceptionHandler zza;
    private final Queue zzb = new ConcurrentLinkedQueue();
    private final AtomicReference zzc = new AtomicReference();

    public zzaya(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.zza = (Thread.UncaughtExceptionHandler) C52609q.m165297r(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zzb(runnable);
        zza();
    }

    public final void zza() {
        while (C76896e1.m240924a(this.zzc, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnable = (Runnable) this.zzb.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th4) {
                        this.zza.uncaughtException(Thread.currentThread(), th4);
                    }
                } catch (Throwable th5) {
                    this.zzc.set(null);
                    throw th5;
                }
            }
            this.zzc.set(null);
            if (this.zzb.isEmpty()) {
                return;
            }
        }
    }

    public final void zzb(Runnable runnable) {
        this.zzb.add((Runnable) C52609q.m165297r(runnable, "runnable is null"));
    }

    public final void zzc() {
        C52609q.m165303x(Thread.currentThread() == this.zzc.get(), "Not called from the SynchronizationContext");
    }

    public final zzaxz zzd(Runnable runnable, long j14, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzaxy zzaxyVar = new zzaxy(runnable);
        return new zzaxz(zzaxyVar, scheduledExecutorService.schedule(new zzaxx(this, zzaxyVar, runnable), j14, timeUnit), null);
    }
}
