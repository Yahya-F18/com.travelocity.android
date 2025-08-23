package com.google.android.libraries.places.internal;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaut {
    private SocketAddress zza;
    private InetSocketAddress zzb;
    private String zzc;
    private String zzd;

    private zzaut() {
        throw null;
    }

    public final zzaut zza(SocketAddress socketAddress) {
        this.zza = (SocketAddress) C52609q.m165297r(socketAddress, "proxyAddress");
        return this;
    }

    public final zzaut zzb(InetSocketAddress inetSocketAddress) {
        this.zzb = (InetSocketAddress) C52609q.m165297r(inetSocketAddress, "targetAddress");
        return this;
    }

    public final zzaut zzc(String str) {
        this.zzc = str;
        return this;
    }

    public final zzaut zzd(String str) {
        this.zzd = str;
        return this;
    }

    public final zzauu zze() {
        return new zzauu(this.zza, this.zzb, this.zzc, this.zzd, null);
    }

    public /* synthetic */ zzaut(byte[] bArr) {
    }
}
