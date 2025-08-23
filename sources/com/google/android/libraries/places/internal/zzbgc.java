package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mm3.C52603k;
import mm3.C52605m;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbgc {
    private final zzbga zza;
    private final Map zzb;
    private final Map zzc;
    private final zzbjc zzd;
    private final Object zze;
    private final Map zzf;

    public zzbgc(zzbga zzbgaVar, Map map, Map map2, zzbjc zzbjcVar, Object obj, Map map3) {
        this.zza = zzbgaVar;
        this.zzb = Collections.unmodifiableMap(new HashMap(map));
        this.zzc = Collections.unmodifiableMap(new HashMap(map2));
        this.zzd = zzbjcVar;
        this.zze = obj;
        this.zzf = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbgc.class == obj.getClass()) {
            zzbgc zzbgcVar = (zzbgc) obj;
            if (C52605m.m165271a(this.zza, zzbgcVar.zza) && C52605m.m165271a(this.zzb, zzbgcVar.zzb) && C52605m.m165271a(this.zzc, zzbgcVar.zzc) && C52605m.m165271a(this.zzd, zzbgcVar.zzd) && C52605m.m165271a(this.zze, zzbgcVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("defaultMethodConfig", this.zza).m165261d("serviceMethodMap", this.zzb).m165261d("serviceMap", this.zzc).m165261d("retryThrottling", this.zzd).m165261d("loadBalancingConfig", this.zze).toString();
    }

    public final Map zza() {
        return this.zzf;
    }

    public final zzavc zzb() {
        if (this.zzc.isEmpty() && this.zzb.isEmpty() && this.zza == null) {
            return null;
        }
        return new zzbgb(this, null);
    }

    public final Object zzc() {
        return this.zze;
    }

    public final zzbjc zzd() {
        return this.zzd;
    }

    public final zzbga zze(zzawu zzawuVar) {
        zzbga zzbgaVar = (zzbga) this.zzb.get(zzawuVar.zzb());
        if (zzbgaVar == null) {
            zzbgaVar = (zzbga) this.zzc.get(zzawuVar.zzc());
        }
        return zzbgaVar == null ? this.zza : zzbgaVar;
    }
}
