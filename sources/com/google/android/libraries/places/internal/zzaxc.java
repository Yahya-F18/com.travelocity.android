package com.google.android.libraries.places.internal;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaxc {
    private final zzaxu zza;
    private final zzatc zzb;
    private final zzawy zzc;

    public zzaxc(zzaxu zzaxuVar, zzatc zzatcVar, zzawy zzawyVar) {
        this.zza = zzaxuVar;
        this.zzb = (zzatc) C52609q.m165297r(zzatcVar, C20314k.a.f69536h);
        this.zzc = zzawyVar;
    }

    public static zzaxb zza() {
        return new zzaxb();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaxc)) {
            return false;
        }
        zzaxc zzaxcVar = (zzaxc) obj;
        return C52605m.m165271a(this.zza, zzaxcVar.zza) && C52605m.m165271a(this.zzb, zzaxcVar.zzb) && C52605m.m165271a(this.zzc, zzaxcVar.zzc);
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, this.zzc);
    }

    public final String toString() {
        C52603k.b bVarM165256c = C52603k.m165256c(this);
        bVarM165256c.m165261d("addressesOrError", this.zza.toString());
        bVarM165256c.m165261d(C20314k.a.f69536h, this.zzb);
        bVarM165256c.m165261d("serviceConfigOrError", this.zzc);
        return bVarM165256c.toString();
    }

    public final zzaxu zzb() {
        return this.zza;
    }

    public final zzatc zzc() {
        return this.zzb;
    }

    public final zzawy zzd() {
        return this.zzc;
    }
}
