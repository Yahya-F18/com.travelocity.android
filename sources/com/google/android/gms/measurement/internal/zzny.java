package com.google.android.gms.measurement.internal;

import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzny {
    final /* synthetic */ zznx zza;
    private zzob zzb;

    public zzny(zznx zznxVar) {
        this.zza = zznxVar;
    }

    public final void zza(long j14) {
        this.zzb = new zzob(this, this.zza.zzb().currentTimeMillis(), j14);
        this.zza.zzc.postDelayed(this.zzb, DefaultTileServerConfiguration.timeout);
    }

    public final void zza() {
        this.zza.zzv();
        if (this.zzb != null) {
            this.zza.zzc.removeCallbacks(this.zzb);
        }
        this.zza.zzk().zzn.zza(false);
        this.zza.zza(false);
        if (this.zza.zze().zza(zzbn.zzct) && this.zza.zzm().zzax()) {
            this.zza.zzj().zzq().zza("Retrying trigger URI registration in foreground");
            this.zza.zzm().zzav();
        }
    }
}
