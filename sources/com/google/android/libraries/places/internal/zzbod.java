package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbod {
    final Collection zza;
    final int zzb;

    public zzbod(zzauo zzauoVar) {
        C52609q.m165297r(zzauoVar, "eag");
        if (zzauoVar.zza().size() < 10) {
            this.zza = zzauoVar.zza();
        } else {
            this.zza = new HashSet(zzauoVar.zza());
        }
        Iterator it = zzauoVar.zza().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((SocketAddress) it.next()).hashCode();
        }
        this.zzb = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbod)) {
            return false;
        }
        zzbod zzbodVar = (zzbod) obj;
        if (zzbodVar.zzb == this.zzb && zzbodVar.zza.size() == this.zza.size()) {
            return zzbodVar.zza.containsAll(this.zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb;
    }

    public final String toString() {
        return this.zza.toString();
    }
}
