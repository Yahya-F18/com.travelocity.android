package com.google.android.libraries.places.internal;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
class zzblq {
    private static final Logger zzb = Logger.getLogger(zzblq.class.getName());
    private static final zzbmn zzc = zzbmn.zze();
    private static final zzblq zzd;
    protected final zzbmn zza;

    static {
        zzblq zzblqVar;
        ClassLoader classLoader = zzblq.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e14) {
            zzb.logp(Level.FINE, "io.grpc.okhttp.OkHttpProtocolNegotiator", "createNegotiator", "Unable to find Conscrypt. Skipping", (Throwable) e14);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e15) {
                zzb.logp(Level.FINE, "io.grpc.okhttp.OkHttpProtocolNegotiator", "createNegotiator", "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e15);
                zzblqVar = new zzblq(zzc);
            }
        }
        zzblqVar = new zzblp(zzc);
        zzd = zzblqVar;
    }

    public zzblq(zzbmn zzbmnVar) {
        this.zza = (zzbmn) C52609q.m165297r(zzbmnVar, C20314k.a.f69530b);
    }

    public static zzblq zzd() {
        return zzd;
    }

    public String zza(SSLSocket sSLSocket, String str, List list) throws IOException {
        if (list != null) {
            zzb(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strZzc = zzc(sSLSocket);
            if (strZzc != null) {
                return strZzc;
            }
            String strValueOf = String.valueOf(list);
            StringBuilder sb4 = new StringBuilder(strValueOf.length() + 44);
            sb4.append("TLS ALPN negotiation failed with protocols: ");
            sb4.append(strValueOf);
            throw new RuntimeException(sb4.toString());
        } finally {
            this.zza.zzd(sSLSocket);
        }
    }

    public void zzb(SSLSocket sSLSocket, String str, List list) {
        this.zza.zza(sSLSocket, str, list);
    }

    public String zzc(SSLSocket sSLSocket) {
        return this.zza.zzb(sSLSocket);
    }
}
