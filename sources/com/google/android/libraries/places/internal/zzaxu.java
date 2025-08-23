package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaxu {
    private final zzaxs zza;
    private final Object zzb;

    private zzaxu(zzaxs zzaxsVar, Object obj) {
        this.zza = zzaxsVar;
        this.zzb = obj;
    }

    public static zzaxu zza(Object obj) {
        return new zzaxu(null, obj);
    }

    public static zzaxu zzb(zzaxs zzaxsVar) {
        zzaxu zzaxuVar = new zzaxu((zzaxs) C52609q.m165297r(zzaxsVar, "status"), null);
        C52609q.m165291l(!zzaxsVar.zzj(), "cannot use OK status: %s", zzaxsVar);
        return zzaxuVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaxu)) {
            return false;
        }
        zzaxu zzaxuVar = (zzaxu) obj;
        if (zzc() == zzaxuVar.zzc()) {
            return zzc() ? C52605m.m165271a(this.zzb, zzaxuVar.zzb) : C52605m.m165271a(this.zza, zzaxuVar.zza);
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb);
    }

    public final String toString() {
        zzaxs zzaxsVar = this.zza;
        C52603k.b bVarM165256c = C52603k.m165256c(this);
        if (zzaxsVar == null) {
            bVarM165256c.m165261d("value", this.zzb);
        } else {
            bVarM165256c.m165261d("error", zzaxsVar);
        }
        return bVarM165256c.toString();
    }

    public final boolean zzc() {
        return this.zza == null;
    }

    public final Object zzd() {
        if (this.zza == null) {
            return this.zzb;
        }
        throw new IllegalStateException("No value present.");
    }

    public final zzaxs zze() {
        zzaxs zzaxsVar = this.zza;
        return zzaxsVar == null ? zzaxs.zza : zzaxsVar;
    }
}
