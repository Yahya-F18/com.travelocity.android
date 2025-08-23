package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mm3.C52614v;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbht {
    private final ScheduledExecutorService zza;
    private final Executor zzb;
    private final Runnable zzc;
    private final C52614v zzd;
    private long zze;
    private boolean zzf;
    private ScheduledFuture zzg;

    public zzbht(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, C52614v c52614v) {
        this.zzc = runnable;
        this.zzb = executor;
        this.zza = scheduledExecutorService;
        this.zzd = c52614v;
        c52614v.m165332g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final long zzc() {
        return this.zzd.m165329d(TimeUnit.NANOSECONDS);
    }

    public final void zza(long j14, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j14);
        long jZzc = zzc() + nanos;
        this.zzf = true;
        if (jZzc - this.zze < 0 || this.zzg == null) {
            ScheduledFuture scheduledFuture = this.zzg;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.zzg = this.zza.schedule(new zzbhs(this, null), nanos, TimeUnit.NANOSECONDS);
        }
        this.zze = jZzc;
    }

    public final void zzb(boolean z14) {
        ScheduledFuture scheduledFuture;
        this.zzf = false;
        if (!z14 || (scheduledFuture = this.zzg) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.zzg = null;
    }

    public final /* synthetic */ ScheduledExecutorService zzd() {
        return this.zza;
    }

    public final /* synthetic */ Executor zze() {
        return this.zzb;
    }

    public final /* synthetic */ Runnable zzf() {
        return this.zzc;
    }

    public final /* synthetic */ long zzg() {
        return this.zze;
    }

    public final /* synthetic */ boolean zzh() {
        return this.zzf;
    }

    public final /* synthetic */ void zzi(boolean z14) {
        this.zzf = false;
    }

    public final /* synthetic */ void zzj(ScheduledFuture scheduledFuture) {
        this.zzg = scheduledFuture;
    }
}
