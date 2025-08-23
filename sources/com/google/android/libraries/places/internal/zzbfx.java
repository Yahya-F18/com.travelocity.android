package com.google.android.libraries.places.internal;

import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import mm3.C52609q;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbfx extends zzawi {
    private static final Method zzr;
    final zzaxh zzd;
    final List zze;
    final String zzf;
    String zzg;
    final String zzh;
    final zzaum zzi;
    final zzaty zzj;
    final long zzk;
    final zzauz zzl;
    final zzbjx zzm;
    final zzbjx zzn;
    private final List zzs;
    private final zzbfu zzt;
    private final zzbft zzu;
    private static final Logger zzo = Logger.getLogger(zzbfx.class.getName());
    static final long zza = TimeUnit.MINUTES.toMillis(30);
    static final long zzb = TimeUnit.SECONDS.toMillis(1);
    private static final zzbjx zzv = zzbjx.zza(zzbda.zzm);
    private static final zzaum zzp = zzaum.zza();
    private static final zzaty zzq = zzaty.zza();
    static final Pattern zzc = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    static {
        Method declaredMethod = null;
        try {
            int i14 = zzaye.f61273a;
            Class cls = Boolean.TYPE;
            declaredMethod = zzaye.class.getDeclaredMethod("getClientInterceptor", cls, cls, cls, cls);
        } catch (ClassNotFoundException e14) {
            zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e14);
        } catch (NoSuchMethodException e15) {
            zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e15);
        }
        zzr = declaredMethod;
    }

    public zzbfx(String str, zzati zzatiVar, zzatd zzatdVar, zzbfu zzbfuVar, zzbft zzbftVar) {
        zzbjx zzbjxVar = zzv;
        this.zzm = zzbjxVar;
        this.zzn = zzbjxVar;
        this.zzs = new ArrayList();
        this.zzd = zzaxh.zzc();
        this.zze = new ArrayList();
        this.zzh = "pick_first";
        this.zzi = zzp;
        this.zzj = zzq;
        this.zzk = zza;
        this.zzl = zzauz.zza();
        new ArrayList();
        this.zzf = (String) C52609q.m165297r(str, "target");
        this.zzt = (zzbfu) C52609q.m165297r(zzbfuVar, "clientTransportFactoryBuilder");
        this.zzu = zzbftVar;
        zzavd.zza(this);
    }

    public static zzbfw zzd(String str, zzaxh zzaxhVar, Collection collection) {
        URI uri;
        StringBuilder sb4 = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e14) {
            sb4.append(e14.getMessage());
            uri = null;
        }
        zzaxf zzaxfVarZzb = uri != null ? zzaxhVar.zzb(uri.getScheme()) : null;
        String string = "";
        if (zzaxfVarZzb == null && !zzc.matcher(str).matches()) {
            try {
                String strZza = zzaxhVar.zza();
                StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 1);
                sb5.append(AgentHeaderCreator.AGENT_DIVIDER);
                sb5.append(str);
                uri = new URI(strZza, "", sb5.toString(), null);
                zzaxfVarZzb = zzaxhVar.zzb(uri.getScheme());
            } catch (URISyntaxException e15) {
                throw new IllegalArgumentException(e15);
            }
        }
        if (zzaxfVarZzb != null) {
            if (collection == null || collection.containsAll(zzaxfVarZzb.zze())) {
                return new zzbfw(uri, zzaxfVarZzb);
            }
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
        }
        if (sb4.length() > 0) {
            String string2 = sb4.toString();
            StringBuilder sb6 = new StringBuilder(string2.length() + 3);
            sb6.append(" (");
            sb6.append(string2);
            sb6.append(")");
            string = sb6.toString();
        }
        throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, string));
    }

    public final zzbfx zza(String str) {
        this.zzg = str;
        return this;
    }

    public final int zzb() {
        this.zzu.zza();
        return Defaults.TLS_PORT;
    }

    @Override // com.google.android.libraries.places.internal.zzawi
    public final zzawg zzc() {
        zzatm zzatmVar;
        zzazt zzaztVarZza = this.zzt.zza();
        zzbfw zzbfwVarZzd = zzd(this.zzf, this.zzd, Collections.singleton(InetSocketAddress.class));
        URI uri = zzbfwVarZzd.zza;
        zzaxf zzaxfVar = zzbfwVarZzd.zzb;
        zzbci zzbciVar = new zzbci();
        zzbjx zzbjxVarZza = zzbjx.zza(zzbda.zzm);
        URI uri2 = zzbfwVarZzd.zza;
        InterfaceC52616x interfaceC52616x = zzbda.zzo;
        uri2.toString();
        ArrayList arrayList = new ArrayList(this.zzs);
        int i14 = 0;
        while (true) {
            zzatm zzatmVar2 = null;
            if (i14 >= arrayList.size()) {
                zzavd.zzb();
                Method method = zzr;
                if (method != null) {
                    try {
                        Boolean bool = Boolean.TRUE;
                        zzatmVar = (zzatm) method.invoke(null, bool, bool, Boolean.FALSE, bool);
                    } catch (IllegalAccessException e14) {
                        zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e14);
                    } catch (InvocationTargetException e15) {
                        zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e15);
                    }
                } else {
                    zzatmVar = null;
                }
                if (zzatmVar != null) {
                    arrayList.add(0, zzatmVar);
                }
                try {
                    zzatmVar2 = (zzatm) zzayf.class.getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                } catch (ClassNotFoundException e16) {
                    zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e16);
                } catch (IllegalAccessException e17) {
                    zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e17);
                } catch (NoSuchMethodException e18) {
                    zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e18);
                } catch (InvocationTargetException e19) {
                    zzo.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e19);
                }
                if (zzatmVar2 != null) {
                    arrayList.add(0, zzatmVar2);
                }
                return new zzbfz(new zzbfs(this, zzaztVarZza, uri, zzaxfVar, zzbciVar, zzbjxVarZza, interfaceC52616x, arrayList, zzbkd.zza));
            }
            if (arrayList.get(i14) instanceof zzbfv) {
                zzawh zzawhVar = ((zzbfv) arrayList.get(i14)).zza;
                throw null;
            }
            i14++;
        }
    }
}
