package com.google.android.libraries.places.internal;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblh implements Runnable {
    final /* synthetic */ CountDownLatch zza;
    final /* synthetic */ CyclicBarrier zzb;
    final /* synthetic */ zzbkq zzc;
    final /* synthetic */ CountDownLatch zzd;
    final /* synthetic */ zzbll zze;

    public zzblh(zzbll zzbllVar, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, zzbkq zzbkqVar, CountDownLatch countDownLatch2) {
        this.zza = countDownLatch;
        this.zzb = cyclicBarrier;
        this.zzc = zzbkqVar;
        this.zzd = countDownLatch2;
        this.zze = zzbllVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Socket socketZzs;
        zzbox zzboxVarZzc = zzbpb.zzc(new zzblg(this));
        try {
        } catch (Exception e14) {
            this.zze.zzg(e14);
        }
        try {
            try {
                try {
                    this.zza.await();
                    this.zzb.await(1000L, TimeUnit.MILLISECONDS);
                } catch (zzaxt e15) {
                    this.zze.zzu(0, zzbmr.INTERNAL_ERROR, e15.zza());
                    zzbll zzbllVar = this.zze;
                    zzbllVar.zzI(new zzblk(zzbllVar, zzbllVar.zzy().zza(zzboxVarZzc, true)));
                    this.zzd.countDown();
                    return;
                }
            } catch (Throwable th4) {
                zzbll zzbllVar2 = this.zze;
                zzbllVar2.zzI(new zzblk(zzbllVar2, zzbllVar2.zzy().zza(zzboxVarZzc, true)));
                this.zzd.countDown();
                throw th4;
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (BrokenBarrierException | TimeoutException unused2) {
            this.zze.zzu(0, zzbmr.INTERNAL_ERROR, zzaxs.zzi.zze("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
            zzbll zzbllVar3 = this.zze;
            zzbllVar3.zzI(new zzblk(zzbllVar3, zzbllVar3.zzy().zza(zzboxVarZzc, true)));
            this.zzd.countDown();
            return;
        }
        zzbll zzbllVar4 = this.zze;
        zzauu zzauuVar = zzbllVar4.zza;
        SSLSession session = null;
        if (zzauuVar == null) {
            socketZzs = zzbllVar4.zzO().createSocket(zzbllVar4.zzw().getAddress(), this.zze.zzw().getPort());
        } else {
            if (!(zzauuVar.zzc() instanceof InetSocketAddress)) {
                zzaxs zzaxsVar = zzaxs.zzh;
                String strValueOf = String.valueOf(this.zze.zza.zzc().getClass());
                StringBuilder sb4 = new StringBuilder(strValueOf.length() + 41);
                sb4.append("Unsupported SocketAddress implementation ");
                sb4.append(strValueOf);
                throw new zzaxt(zzaxsVar.zze(sb4.toString()), null);
            }
            socketZzs = zzbllVar4.zzs(zzauuVar.zzd(), (InetSocketAddress) zzauuVar.zzc(), this.zze.zza.zzb(), this.zze.zza.zza());
        }
        zzbll zzbllVar5 = this.zze;
        Socket socket = socketZzs;
        if (zzbllVar5.zzP() != null) {
            SSLSocketFactory sSLSocketFactoryZzP = zzbllVar5.zzP();
            String strZzk = zzbllVar5.zzk();
            int iZzl = this.zze.zzl();
            zzbmd zzbmdVarZzR = this.zze.zzR();
            int i14 = zzbls.zzb;
            C52609q.m165297r(sSLSocketFactoryZzP, "sslSocketFactory");
            C52609q.m165297r(socketZzs, "socket");
            C52609q.m165297r(zzbmdVarZzR, "spec");
            SSLSocket sSLSocket = (SSLSocket) sSLSocketFactoryZzP.createSocket(socketZzs, strZzk, iZzl, true);
            zzbmdVarZzR.zzb(sSLSocket, false);
            String strZza = zzblq.zzd().zza(sSLSocket, strZzk, zzbmdVarZzR.zza() ? zzbls.zza : null);
            List list = zzbls.zza;
            boolean zContains = list.contains(zzbmo.zza(strZza));
            String strValueOf2 = String.valueOf(list);
            StringBuilder sb5 = new StringBuilder(strValueOf2.length() + 50);
            sb5.append("Only ");
            sb5.append(strValueOf2);
            sb5.append(" are supported, but negotiated protocol is %s");
            C52609q.m165305z(zContains, sb5.toString(), strZza);
            if (!zzbmh.zza.verify((strZzk.startsWith("[") && strZzk.endsWith("]")) ? strZzk.substring(1, strZzk.length() - 1) : strZzk, sSLSocket.getSession())) {
                throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(strZzk));
            }
            session = sSLSocket.getSession();
            socket = sSLSocket;
        }
        socket.setTcpNoDelay(true);
        zzbox zzboxVarZzc2 = zzbpb.zzc(zzbpb.zzb(socket));
        this.zzc.zzb(zzbpb.zza(socket), socket);
        zzbll zzbllVar6 = this.zze;
        zzata zzataVarZzc = zzbllVar6.zzJ().zzc();
        zzataVarZzc.zza(zzaus.zza, socket.getRemoteSocketAddress());
        zzataVarZzc.zza(zzaus.zzb, socket.getLocalSocketAddress());
        zzataVarZzc.zza(zzaus.zzc, session);
        zzataVarZzc.zza(zzbcs.zza, session == null ? zzaxl.NONE : zzaxl.PRIVACY_AND_INTEGRITY);
        zzbllVar6.zzK(zzataVarZzc.zzc());
        zzbll zzbllVar7 = this.zze;
        zzbllVar7.zzI(new zzblk(zzbllVar7, zzbllVar7.zzy().zza(zzboxVarZzc2, true)));
        this.zzd.countDown();
        synchronized (this.zze.zzC()) {
            try {
                if (session != null) {
                }
            } finally {
            }
        }
    }
}
