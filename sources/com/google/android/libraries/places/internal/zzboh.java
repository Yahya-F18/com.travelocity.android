package com.google.android.libraries.places.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import mm3.C52603k;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzboh extends zzavz {
    private final List zza;
    private final AtomicInteger zzb;
    private final int zzc;

    public zzboh(List list, AtomicInteger atomicInteger) {
        C52609q.m165284e(!list.isEmpty(), "empty list");
        this.zza = list;
        this.zzb = (AtomicInteger) C52609q.m165297r(atomicInteger, LocalStatePropertyMutation.JSON_PROPERTY_INDEX);
        Iterator it = list.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((zzavz) it.next()).hashCode();
        }
        this.zzc = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzboh)) {
            return false;
        }
        zzboh zzbohVar = (zzboh) obj;
        if (zzbohVar == this) {
            return true;
        }
        return this.zzc == zzbohVar.zzc && this.zzb == zzbohVar.zzb && this.zza.size() == zzbohVar.zza.size() && new HashSet(this.zza).containsAll(zzbohVar.zza);
    }

    public final int hashCode() {
        return this.zzc;
    }

    public final String toString() {
        return C52603k.m165255b(zzboh.class).m165261d("subchannelPickers", this.zza).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzavz
    public final zzavu zza(zzavv zzavvVar) {
        return ((zzavz) this.zza.get((this.zzb.getAndIncrement() & Integer.MAX_VALUE) % this.zza.size())).zza(zzavvVar);
    }
}
