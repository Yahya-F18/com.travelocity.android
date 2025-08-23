package com.google.android.libraries.places.internal;

import java.util.Set;
import mm3.C52603k;
import mm3.C52605m;
import nm3.AbstractC55519p0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbje {
    final int zza;
    final long zzb;
    final long zzc;
    final double zzd;
    final Long zze;
    final Set zzf;

    public zzbje(int i14, long j14, long j15, double d14, Long l14, Set set) {
        this.zza = i14;
        this.zzb = j14;
        this.zzc = j15;
        this.zzd = d14;
        this.zze = l14;
        this.zzf = AbstractC55519p0.m172983w(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbje)) {
            return false;
        }
        zzbje zzbjeVar = (zzbje) obj;
        return this.zza == zzbjeVar.zza && this.zzb == zzbjeVar.zzb && this.zzc == zzbjeVar.zzc && Double.compare(this.zzd, zzbjeVar.zzd) == 0 && C52605m.m165271a(this.zze, zzbjeVar.zze) && C52605m.m165271a(this.zzf, zzbjeVar.zzf);
    }

    public final int hashCode() {
        return C52605m.m165272b(Integer.valueOf(this.zza), Long.valueOf(this.zzb), Long.valueOf(this.zzc), Double.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165259b("maxAttempts", this.zza).m165260c("initialBackoffNanos", this.zzb).m165260c("maxBackoffNanos", this.zzc).m165258a("backoffMultiplier", this.zzd).m165261d("perAttemptRecvTimeoutNanos", this.zze).m165261d("retryableStatusCodes", this.zzf).toString();
    }
}
