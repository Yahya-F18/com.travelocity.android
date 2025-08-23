package com.google.android.libraries.places.internal;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import mm3.C52603k;
import mm3.C52605m;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzauu extends zzaxj {
    private final SocketAddress zza;
    private final InetSocketAddress zzb;
    private final String zzc;
    private final String zzd;

    public /* synthetic */ zzauu(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2, byte[] bArr) {
        C52609q.m165297r(socketAddress, "proxyAddress");
        C52609q.m165297r(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            C52609q.m165305z(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.zza = socketAddress;
        this.zzb = inetSocketAddress;
        this.zzc = str;
        this.zzd = str2;
    }

    public static zzaut zze() {
        return new zzaut(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzauu)) {
            return false;
        }
        zzauu zzauuVar = (zzauu) obj;
        return C52605m.m165271a(this.zza, zzauuVar.zza) && C52605m.m165271a(this.zzb, zzauuVar.zzb) && C52605m.m165271a(this.zzc, zzauuVar.zzc) && C52605m.m165271a(this.zzd, zzauuVar.zzd);
    }

    public final int hashCode() {
        return C52605m.m165272b(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        return C52603k.m165256c(this).m165261d("proxyAddr", this.zza).m165261d("targetAddr", this.zzb).m165261d("username", this.zzc).m165262e("hasPassword", this.zzd != null).toString();
    }

    public final String zza() {
        return this.zzd;
    }

    public final String zzb() {
        return this.zzc;
    }

    public final SocketAddress zzc() {
        return this.zza;
    }

    public final InetSocketAddress zzd() {
        return this.zzb;
    }
}
