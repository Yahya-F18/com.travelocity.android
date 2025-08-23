package com.google.android.libraries.places.internal;

import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbjq {
    final zzawd zza;
    final Object zzb;

    public zzbjq(zzawd zzawdVar, Object obj) {
        this.zza = (zzawd) C52609q.m165297r(zzawdVar, "provider");
        this.zzb = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbjq.class == obj.getClass()) {
            zzbjq zzbjqVar = (zzbjq) obj;
            if (C52605m.m165271a(this.zza, zzbjqVar.zza) && C52605m.m165271a(this.zzb, zzbjqVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("provider", this.zza).m165261d("config", this.zzb).toString();
    }
}
