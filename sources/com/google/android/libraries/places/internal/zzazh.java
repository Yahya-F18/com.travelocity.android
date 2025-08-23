package com.google.android.libraries.places.internal;

import com.expedia.p125lx.common.MapConstants;
import com.google.common.util.concurrent.C19208p;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazh implements Runnable, zzaud {
    final /* synthetic */ zzazn zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private volatile ScheduledFuture zze;
    private volatile boolean zzf;

    public zzazh(zzazn zzaznVar, zzauj zzaujVar, boolean z14) {
        long jZzc;
        this.zza = zzaznVar;
        this.zzb = z14;
        if (zzaujVar == null) {
            this.zzc = false;
            jZzc = 0;
        } else {
            this.zzc = true;
            jZzc = zzaujVar.zzc(TimeUnit.NANOSECONDS);
        }
        this.zzd = jZzc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzo().zzl(zzc());
    }

    public final void zza() {
        if (this.zzf) {
            return;
        }
        if (this.zzc && !this.zzb) {
            zzazn zzaznVar = this.zza;
            if (zzaznVar.zzp() != null) {
                this.zze = zzaznVar.zzp().schedule(new zzbef(this), this.zzd, TimeUnit.NANOSECONDS);
            }
        }
        zzazn zzaznVar2 = this.zza;
        zzaznVar2.zzl().zzd(this, C19208p.m52277a());
        if (this.zzf) {
            zzb();
        }
    }

    public final void zzb() {
        this.zzf = true;
        ScheduledFuture scheduledFuture = this.zze;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final zzaxs zzc() {
        long jAbs = Math.abs(this.zzd);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(this.zzd) % timeUnit.toNanos(1L);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(true != this.zzb ? "CallOptions" : "Context");
        sb4.append(" deadline exceeded after ");
        if (this.zzd < 0) {
            sb4.append('-');
        }
        sb4.append(nanos);
        Locale locale = Locale.US;
        sb4.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb4.append("s. ");
        sb4.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(((Long) this.zza.zzn().zzi(zzats.zza)) == null ? MapConstants.DEFAULT_COORDINATE : r1.longValue() / zzazn.zzb)));
        if (this.zza.zzo() != null) {
            zzbdg zzbdgVar = new zzbdg();
            this.zza.zzo().zzn(zzbdgVar);
            sb4.append(" ");
            sb4.append(zzbdgVar);
        }
        return zzaxs.zzd.zze(sb4.toString());
    }

    public final /* synthetic */ long zzd() {
        return this.zzd;
    }
}
