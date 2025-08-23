package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaux {
    public final String zza;
    public final zzauw zzb;
    public final long zzc;
    public final zzavl zzd = null;
    public final zzavl zze;

    public /* synthetic */ zzaux(String str, zzauw zzauwVar, long j14, zzavl zzavlVar, zzavl zzavlVar2, byte[] bArr) {
        this.zza = str;
        this.zzb = (zzauw) C52609q.m165297r(zzauwVar, "severity");
        this.zzc = j14;
        this.zze = zzavlVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzaux) {
            zzaux zzauxVar = (zzaux) obj;
            if (C52605m.m165271a(this.zza, zzauxVar.zza) && C52605m.m165271a(this.zzb, zzauxVar.zzb) && this.zzc == zzauxVar.zzc && C52605m.m165271a(null, null) && C52605m.m165271a(this.zze, zzauxVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, Long.valueOf(this.zzc), null, this.zze);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("description", this.zza).m165261d("severity", this.zzb).m165260c("timestampNanos", this.zzc).m165261d("channelRef", null).m165261d("subchannelRef", this.zze).toString();
    }
}
