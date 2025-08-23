package com.google.android.libraries.places.internal;

import io.ably.lib.transport.Defaults;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaww {
    private Integer zza;
    private zzaxk zzb;
    private zzaya zzc;
    private zzaxd zzd;
    private ScheduledExecutorService zze;
    private zzatj zzf;
    private Executor zzg;

    public final zzaww zza(int i14) {
        this.zza = Integer.valueOf(Defaults.TLS_PORT);
        return this;
    }

    public final zzaww zzb(zzaxk zzaxkVar) {
        this.zzb = (zzaxk) C52609q.m165296q(zzaxkVar);
        return this;
    }

    public final zzaww zzc(zzaya zzayaVar) {
        this.zzc = (zzaya) C52609q.m165296q(zzayaVar);
        return this;
    }

    public final zzaww zzd(ScheduledExecutorService scheduledExecutorService) {
        this.zze = (ScheduledExecutorService) C52609q.m165296q(scheduledExecutorService);
        return this;
    }

    public final zzaww zze(zzaxd zzaxdVar) {
        this.zzd = (zzaxd) C52609q.m165296q(zzaxdVar);
        return this;
    }

    public final zzaww zzf(zzatj zzatjVar) {
        this.zzf = (zzatj) C52609q.m165296q(zzatjVar);
        return this;
    }

    public final zzaww zzg(Executor executor) {
        this.zzg = executor;
        return this;
    }

    public final zzawx zzh() {
        return new zzawx(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, null, null);
    }
}
