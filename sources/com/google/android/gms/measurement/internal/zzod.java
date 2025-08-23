package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzod {
    protected long zza;
    final /* synthetic */ zznx zzb;
    private long zzc;
    private final zzbb zzd;

    public zzod(zznx zznxVar) {
        this.zzb = zznxVar;
        this.zzd = new zzoc(this, zznxVar.zzu);
        long jElapsedRealtime = zznxVar.zzb().elapsedRealtime();
        this.zzc = jElapsedRealtime;
        this.zza = jElapsedRealtime;
    }

    public final long zza(long j14) {
        long j15 = j14 - this.zza;
        this.zza = j14;
        return j15;
    }

    public final void zzb(long j14) {
        this.zzd.zza();
    }

    public final void zzc(long j14) {
        this.zzb.zzv();
        this.zzd.zza();
        this.zzc = j14;
        this.zza = j14;
    }

    public static /* synthetic */ void zza(zzod zzodVar) throws IllegalStateException {
        zzodVar.zzb.zzv();
        zzodVar.zza(false, false, zzodVar.zzb.zzb().elapsedRealtime());
        zzodVar.zzb.zzc().zza(zzodVar.zzb.zzb().elapsedRealtime());
    }

    public final void zza() {
        this.zzd.zza();
        if (this.zzb.zze().zza(zzbn.zzcw)) {
            this.zzc = this.zzb.zzb().elapsedRealtime();
        } else {
            this.zzc = 0L;
        }
        this.zza = this.zzc;
    }

    public final boolean zza(boolean z14, boolean z15, long j14) throws IllegalStateException {
        this.zzb.zzv();
        this.zzb.zzw();
        if (this.zzb.zzu.zzae()) {
            this.zzb.zzk().zzk.zza(this.zzb.zzb().currentTimeMillis());
        }
        long jZza = j14 - this.zzc;
        if (!z14 && jZza < 1000) {
            this.zzb.zzj().zzq().zza("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(jZza));
            return false;
        }
        if (!z15) {
            jZza = zza(j14);
        }
        this.zzb.zzj().zzq().zza("Recording user engagement, ms", Long.valueOf(jZza));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", jZza);
        zzpn.zza(this.zzb.zzp().zza(!this.zzb.zze().zzx()), bundle, true);
        if (!z15) {
            this.zzb.zzm().zzc("auto", "_e", bundle);
        }
        this.zzc = j14;
        this.zzd.zza();
        this.zzd.zza(zzbn.zzbk.zza(null).longValue());
        return true;
    }
}
