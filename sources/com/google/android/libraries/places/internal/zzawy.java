package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzawy {
    private final zzaxs zza;
    private final Object zzb;

    private zzawy(zzaxs zzaxsVar) {
        this.zzb = null;
        this.zza = (zzaxs) C52609q.m165297r(zzaxsVar, "status");
        C52609q.m165291l(!zzaxsVar.zzj(), "cannot use OK status: %s", zzaxsVar);
    }

    public static zzawy zza(Object obj) {
        return new zzawy(obj);
    }

    public static zzawy zzb(zzaxs zzaxsVar) {
        return new zzawy(zzaxsVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzawy.class == obj.getClass()) {
            zzawy zzawyVar = (zzawy) obj;
            if (C52605m.m165271a(this.zza, zzawyVar.zza) && C52605m.m165271a(this.zzb, zzawyVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb);
    }

    public final String toString() {
        return this.zzb != null ? C52603k.m165256c(this).m165261d("config", this.zzb).toString() : C52603k.m165256c(this).m165261d("error", this.zza).toString();
    }

    public final Object zzc() {
        return this.zzb;
    }

    public final zzaxs zzd() {
        return this.zza;
    }

    private zzawy(Object obj) {
        this.zzb = C52609q.m165297r(obj, "config");
        this.zza = null;
    }
}
