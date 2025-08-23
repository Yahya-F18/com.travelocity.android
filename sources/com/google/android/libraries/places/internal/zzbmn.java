package com.google.android.libraries.places.internal;

import com.google.android.gms.security.ProviderInstaller;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public class zzbmn {
    public static final Logger zza = Logger.getLogger(zzbmn.class.getName());
    private static final String[] zzb = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    private static final zzbmn zzc = zzh();
    private final Provider zzd;

    public zzbmn(Provider provider) {
        this.zzd = provider;
    }

    public static zzbmn zze() {
        return zzc;
    }

    public static byte[] zzg(List list) {
        zzbov zzbovVar = new zzbov();
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            zzbmo zzbmoVar = (zzbmo) list.get(i14);
            if (zzbmoVar != zzbmo.HTTP_1_0) {
                zzbovVar.zzA(zzbmoVar.toString().length());
                zzbovVar.zzv(zzbmoVar.toString());
            }
        }
        return zzbovVar.zzr(zzbovVar.getZzb());
    }

    private static zzbmn zzh() throws IllegalAccessException, NoSuchMethodException, NoSuchAlgorithmException, ClassNotFoundException, SecurityException, KeyManagementException, IllegalArgumentException, InvocationTargetException {
        Provider provider;
        Provider provider2;
        Method method;
        Method method2;
        Method method3;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i14 = 0;
        loop0: while (true) {
            if (i14 >= length) {
                provider = null;
                break;
            }
            Provider provider3 = providers[i14];
            String[] strArr = zzb;
            int length2 = strArr.length;
            for (int i15 = 0; i15 < 5; i15++) {
                String str = strArr[i15];
                if (str.equals(provider3.getClass().getName())) {
                    zza.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "getAndroidSecurityProvider", "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i14++;
        }
        if (provider == null) {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                        return new zzbmk(provider4, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null), null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        provider2 = provider4;
                        return new zzbmn(provider2);
                    }
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused2) {
                    Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    StringBuilder sb4 = new StringBuilder(36);
                    sb4.append("org.eclipse.jetty.alpn.ALPN");
                    sb4.append("$Provider");
                    Class<?> cls2 = Class.forName(sb4.toString());
                    StringBuilder sb5 = new StringBuilder(42);
                    sb5.append("org.eclipse.jetty.alpn.ALPN");
                    sb5.append("$ClientProvider");
                    Class<?> cls3 = Class.forName(sb5.toString());
                    StringBuilder sb6 = new StringBuilder(42);
                    sb6.append("org.eclipse.jetty.alpn.ALPN");
                    sb6.append("$ServerProvider");
                    try {
                        return new zzbml(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), cls3, Class.forName(sb6.toString()), provider4);
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                        provider2 = provider4;
                        return new zzbmn(provider2);
                    }
                }
            } catch (NoSuchAlgorithmException e14) {
                throw new RuntimeException(e14);
            }
        }
        zzbmi zzbmiVar = new zzbmi(null, "setUseSessionTickets", Boolean.TYPE);
        zzbmi zzbmiVar2 = new zzbmi(null, "setHostname", String.class);
        zzbmi zzbmiVar3 = new zzbmi(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
        zzbmi zzbmiVar4 = new zzbmi(null, "setAlpnProtocols", byte[].class);
        try {
            Class<?> cls4 = Class.forName("android.net.TrafficStats");
            method = cls4.getMethod("tagSocket", Socket.class);
            try {
                method2 = method;
                method3 = cls4.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                method2 = method;
                method3 = null;
                int i16 = 1;
                if (!provider.getName().equals(ProviderInstaller.PROVIDER_NAME)) {
                    try {
                        zzbmn.class.getClassLoader().loadClass("android.net.Network");
                    } catch (ClassNotFoundException e15) {
                        zza.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid5", "Can't find class", (Throwable) e15);
                        try {
                            zzbmn.class.getClassLoader().loadClass("android.app.ActivityOptions");
                            i16 = 2;
                        } catch (ClassNotFoundException e16) {
                            zza.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid41", "Can't find class", (Throwable) e16);
                            i16 = 3;
                        }
                    }
                }
                return new zzbmj(zzbmiVar, zzbmiVar2, method2, method3, zzbmiVar3, zzbmiVar4, provider, i16);
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            method = null;
        }
        int i162 = 1;
        if (!provider.getName().equals(ProviderInstaller.PROVIDER_NAME) && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
            zzbmn.class.getClassLoader().loadClass("android.net.Network");
        }
        return new zzbmj(zzbmiVar, zzbmiVar2, method2, method3, zzbmiVar3, zzbmiVar4, provider, i162);
    }

    public String zzb(SSLSocket sSLSocket) {
        return null;
    }

    public int zzc() {
        return 3;
    }

    public final Provider zzf() {
        return this.zzd;
    }

    public void zzd(SSLSocket sSLSocket) {
    }

    public void zza(SSLSocket sSLSocket, String str, List list) {
    }
}
