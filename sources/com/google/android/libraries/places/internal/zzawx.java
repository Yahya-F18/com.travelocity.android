package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzawx {
    private final int zza;
    private final zzaxk zzb;
    private final zzaya zzc;
    private final zzaxd zzd;
    private final ScheduledExecutorService zze;
    private final zzatj zzf;
    private final Executor zzg;

    public /* synthetic */ zzawx(Integer num, zzaxk zzaxkVar, zzaya zzayaVar, zzaxd zzaxdVar, ScheduledExecutorService scheduledExecutorService, zzatj zzatjVar, Executor executor, String str, byte[] bArr) {
        this.zza = ((Integer) C52609q.m165297r(num, "defaultPort not set")).intValue();
        this.zzb = (zzaxk) C52609q.m165297r(zzaxkVar, "proxyDetector not set");
        this.zzc = (zzaya) C52609q.m165297r(zzayaVar, "syncContext not set");
        this.zzd = (zzaxd) C52609q.m165297r(zzaxdVar, "serviceConfigParser not set");
        this.zze = scheduledExecutorService;
        this.zzf = zzatjVar;
        this.zzg = executor;
    }

    public static zzaww zzg() {
        return new zzaww();
    }

    public final String toString() {
        return C52603k.m165256c(this).m165259b("defaultPort", this.zza).m165261d("proxyDetector", this.zzb).m165261d("syncContext", this.zzc).m165261d("serviceConfigParser", this.zzd).m165261d("scheduledExecutorService", this.zze).m165261d("channelLogger", this.zzf).m165261d("executor", this.zzg).m165261d("overrideAuthority", null).toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final zzaxk zzb() {
        return this.zzb;
    }

    public final zzaya zzc() {
        return this.zzc;
    }

    public final ScheduledExecutorService zzd() {
        ScheduledExecutorService scheduledExecutorService = this.zze;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
    }

    public final zzaxd zze() {
        return this.zzd;
    }

    public final Executor zzf() {
        return this.zzg;
    }
}
