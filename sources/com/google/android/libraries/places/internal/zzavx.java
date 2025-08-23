package com.google.android.libraries.places.internal;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavx {
    private final List zza;
    private final zzatc zzb;
    private final Object zzc;

    public /* synthetic */ zzavx(List list, zzatc zzatcVar, Object obj, byte[] bArr) {
        this.zza = Collections.unmodifiableList(new ArrayList((Collection) C52609q.m165297r(list, "addresses")));
        this.zzb = (zzatc) C52609q.m165297r(zzatcVar, C20314k.a.f69536h);
        this.zzc = obj;
    }

    public static zzavw zza() {
        return new zzavw();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzavx)) {
            return false;
        }
        zzavx zzavxVar = (zzavx) obj;
        return C52605m.m165271a(this.zza, zzavxVar.zza) && C52605m.m165271a(this.zzb, zzavxVar.zzb) && C52605m.m165271a(this.zzc, zzavxVar.zzc);
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, this.zzc);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("addresses", this.zza).m165261d(C20314k.a.f69536h, this.zzb).m165261d("loadBalancingPolicyConfig", this.zzc).toString();
    }

    public final zzavw zzb() {
        zzavw zzavwVar = new zzavw();
        zzavwVar.zza(this.zza);
        zzavwVar.zzb(this.zzb);
        zzavwVar.zzc(this.zzc);
        return zzavwVar;
    }

    public final List zzc() {
        return this.zza;
    }

    public final zzatc zzd() {
        return this.zzb;
    }

    public final Object zze() {
        return this.zzc;
    }
}
