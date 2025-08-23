package com.google.android.libraries.places.internal;

import java.util.Set;
import mm3.C52603k;
import mm3.C52605m;
import nm3.AbstractC55519p0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdb {
    final int zza;
    final long zzb;
    final Set zzc;

    public zzbdb(int i14, long j14, Set set) {
        this.zza = i14;
        this.zzb = j14;
        this.zzc = AbstractC55519p0.m172983w(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbdb.class == obj.getClass()) {
            zzbdb zzbdbVar = (zzbdb) obj;
            if (this.zza == zzbdbVar.zza && this.zzb == zzbdbVar.zzb && C52605m.m165271a(this.zzc, zzbdbVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165259b("maxAttempts", this.zza).m165260c("hedgingDelayNanos", this.zzb).m165261d("nonFatalStatusCodes", this.zzc).toString();
    }
}
