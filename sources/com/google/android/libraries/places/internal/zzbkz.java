package com.google.android.libraries.places.internal;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbkz implements zzazt {
    final Executor zza;
    final ScheduledExecutorService zzb;
    final zzbkg zzc;
    final SSLSocketFactory zzd;
    final zzbmd zze;
    private final zzayr zzf = new zzayr("keepalive time nanos", Long.MAX_VALUE);
    private boolean zzg;
    private final zzbjx zzh;
    private final zzbjx zzi;

    public /* synthetic */ zzbkz(zzbjx zzbjxVar, zzbjx zzbjxVar2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, zzbmd zzbmdVar, int i14, boolean z14, long j14, long j15, int i15, boolean z15, int i16, zzbkg zzbkgVar, boolean z16, byte[] bArr) {
        this.zzh = zzbjxVar;
        this.zza = (Executor) zzbjxVar.zzb();
        this.zzi = zzbjxVar2;
        this.zzb = (ScheduledExecutorService) zzbjxVar2.zzb();
        this.zzd = sSLSocketFactory;
        this.zze = zzbmdVar;
        this.zzc = (zzbkg) C52609q.m165297r(zzbkgVar, "transportTracerFactory");
    }

    @Override // com.google.android.libraries.places.internal.zzazt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.zzg) {
            return;
        }
        this.zzg = true;
        this.zzh.zzc(this.zza);
        this.zzi.zzc(this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzazt
    public final zzbac zza(SocketAddress socketAddress, zzazs zzazsVar, zzatj zzatjVar) {
        if (this.zzg) {
            throw new IllegalStateException("The transport factory is closed.");
        }
        return new zzbll(this, (InetSocketAddress) socketAddress, zzazsVar.zza(), zzazsVar.zze(), zzazsVar.zzc(), zzazsVar.zzg(), new zzbky(this, this.zzf.zza()));
    }

    @Override // com.google.android.libraries.places.internal.zzazt
    public final ScheduledExecutorService zzb() {
        return this.zzb;
    }
}
