package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzauv {
    private String zza;
    private zzauw zzb;
    private Long zzc;
    private zzavl zzd;

    public final zzauv zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzauv zzb(long j14) {
        this.zzc = Long.valueOf(j14);
        return this;
    }

    public final zzauv zzc(zzauw zzauwVar) {
        this.zzb = zzauwVar;
        return this;
    }

    public final zzauv zzd(zzavl zzavlVar) {
        this.zzd = zzavlVar;
        return this;
    }

    public final zzaux zze() {
        C52609q.m165297r(this.zza, "description");
        C52609q.m165297r(this.zzb, "severity");
        C52609q.m165297r(this.zzc, "timestampNanos");
        C52609q.m165303x(true, "at least one of channelRef and subchannelRef must be null");
        return new zzaux(this.zza, this.zzb, this.zzc.longValue(), null, this.zzd, null);
    }
}
