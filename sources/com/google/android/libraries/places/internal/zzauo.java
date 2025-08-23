package com.google.android.libraries.places.internal;

import io.ably.lib.util.AgentHeaderCreator;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzauo {
    public static final zzatb zza = zzatb.zza("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    private final List zzb;
    private final zzatc zzc;
    private final int zzd;

    public zzauo(List list, zzatc zzatcVar) {
        C52609q.m165284e(!list.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.zzb = listUnmodifiableList;
        this.zzc = (zzatc) C52609q.m165297r(zzatcVar, "attrs");
        this.zzd = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzauo)) {
            return false;
        }
        zzauo zzauoVar = (zzauo) obj;
        if (this.zzb.size() != zzauoVar.zzb.size()) {
            return false;
        }
        for (int i14 = 0; i14 < this.zzb.size(); i14++) {
            if (!((SocketAddress) this.zzb.get(i14)).equals(zzauoVar.zzb.get(i14))) {
                return false;
            }
        }
        return this.zzc.equals(zzauoVar.zzc);
    }

    public final int hashCode() {
        return this.zzd;
    }

    public final String toString() {
        zzatc zzatcVar = this.zzc;
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(zzatcVar);
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length() + 1);
        sb4.append("[");
        sb4.append(strValueOf);
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(strValueOf2);
        sb4.append("]");
        return sb4.toString();
    }

    public final List zza() {
        return this.zzb;
    }

    public final zzatc zzb() {
        return this.zzc;
    }
}
