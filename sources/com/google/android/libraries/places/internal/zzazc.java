package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzazc implements zzazt {
    private final zzazt zza;

    public zzazc(zzazt zzaztVar, zzatd zzatdVar, Executor executor) {
        this.zza = (zzazt) C52609q.m165297r(zzaztVar, "delegate");
    }

    @Override // com.google.android.libraries.places.internal.zzazt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzazt
    public final zzbac zza(SocketAddress socketAddress, zzazs zzazsVar, zzatj zzatjVar) {
        return new zzazb(this, this.zza.zza(socketAddress, zzazsVar, zzatjVar), zzazsVar.zza());
    }

    @Override // com.google.android.libraries.places.internal.zzazt
    public final ScheduledExecutorService zzb() {
        return this.zza.zzb();
    }
}
