package com.google.android.libraries.places.internal;

import java.util.Map;
import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbjp {
    private final String zza;
    private final Map zzb;

    public zzbjp(String str, Map map) {
        this.zza = (String) C52609q.m165297r(str, "policyName");
        this.zzb = (Map) C52609q.m165297r(map, "rawConfigValue");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbjp) {
            zzbjp zzbjpVar = (zzbjp) obj;
            if (this.zza.equals(zzbjpVar.zza) && this.zzb.equals(zzbjpVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("policyName", this.zza).m165261d("rawConfigValue", this.zzb).toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final Map zzb() {
        return this.zzb;
    }
}
