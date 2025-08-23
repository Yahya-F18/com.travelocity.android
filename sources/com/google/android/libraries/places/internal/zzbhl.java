package com.google.android.libraries.places.internal;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbhl implements zzaxk {
    public static final /* synthetic */ int zza = 0;
    private final InterfaceC52616x zzd;
    private final InetSocketAddress zze;
    private static final Logger zzb = Logger.getLogger(zzbhl.class.getName());
    private static final zzbhj zzf = new zzbhj();
    private static final InterfaceC52616x zzc = new zzbhk();

    public zzbhl() {
        InterfaceC52616x interfaceC52616x = zzc;
        zzbhj zzbhjVar = zzf;
        String str = System.getenv("GRPC_PROXY_EXP");
        this.zzd = (InterfaceC52616x) C52609q.m165296q(interfaceC52616x);
        if (str == null) {
            this.zze = null;
            return;
        }
        String[] strArrSplit = str.split(":", 2);
        int i14 = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
        zzb.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "overrideProxy", "Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        this.zze = new InetSocketAddress(strArrSplit[0], i14);
    }

    private final zzaxj zzc(InetSocketAddress inetSocketAddress) throws IOException {
        try {
            URI uri = new URI(CarSearchUrlQueryParams.SCHEME_HTTPS, null, inetSocketAddress.getHostString(), inetSocketAddress.getPort(), null, null, null);
            ProxySelector proxySelector = (ProxySelector) this.zzd.get();
            if (proxySelector == null) {
                zzb.logp(Level.FINE, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "proxy selector is null, so continuing without proxy lookup");
                return null;
            }
            List<Proxy> listSelect = proxySelector.select(uri);
            if (listSelect.size() > 1) {
                zzb.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "More than 1 proxy detected, gRPC will select the first one");
            }
            Proxy proxy = listSelect.get(0);
            if (proxy.type() == Proxy.Type.DIRECT) {
                return null;
            }
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
            PasswordAuthentication passwordAuthenticationZza = zzbhj.zza(inetSocketAddress2.getHostString(), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort(), CarSearchUrlQueryParams.SCHEME_HTTPS, "", null);
            if (inetSocketAddress2.isUnresolved()) {
                inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
            }
            zzaut zzautVarZze = zzauu.zze();
            zzautVarZze.zzb(inetSocketAddress);
            zzautVarZze.zza(inetSocketAddress2);
            if (passwordAuthenticationZza == null) {
                return zzautVarZze.zze();
            }
            zzautVarZze.zzc(passwordAuthenticationZza.getUserName());
            zzautVarZze.zzd(passwordAuthenticationZza.getPassword() != null ? new String(passwordAuthenticationZza.getPassword()) : null);
            return zzautVarZze.zze();
        } catch (URISyntaxException e14) {
            zzb.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e14);
            return null;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzaxk
    public final zzaxj zza(SocketAddress socketAddress) throws IOException {
        if (!(socketAddress instanceof InetSocketAddress)) {
            return null;
        }
        InetSocketAddress inetSocketAddress = this.zze;
        if (inetSocketAddress == null) {
            return zzc((InetSocketAddress) socketAddress);
        }
        zzaut zzautVarZze = zzauu.zze();
        zzautVarZze.zza(inetSocketAddress);
        zzautVarZze.zzb((InetSocketAddress) socketAddress);
        return zzautVarZze.zze();
    }
}
