package com.google.android.libraries.places.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import mm3.C52614v;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbcg extends zzaxe {
    static final boolean zza;
    static final boolean zzb;
    protected static final boolean zzc;
    private static final Logger zzg;
    private static final Set zzh;
    private static final String zzi;
    private static final String zzj;
    private static final String zzk;
    private static final zzbcf zzl;
    private static String zzm;
    private boolean zzA;
    private zzaxa zzB;
    final zzaxk zzd;
    protected boolean zzf;
    private final String zzp;
    private final String zzq;
    private final int zzr;
    private final zzbjv zzs;
    private final long zzt;
    private final zzaya zzu;
    private final C52614v zzv;
    private boolean zzw;
    private Executor zzx;
    private final boolean zzy;
    private final zzaxd zzz;
    private final Random zzn = new Random();
    protected volatile zzbbw zze = zzbby.INSTANCE;
    private final AtomicReference zzo = new AtomicReference();

    static {
        Logger logger = Logger.getLogger(zzbcg.class.getName());
        zzg = logger;
        zzh = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", InterfaceC20301b.a.f69438p);
        zzi = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        zzj = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        zzk = property3;
        zza = Boolean.parseBoolean(property);
        zzb = Boolean.parseBoolean(property2);
        zzc = Boolean.parseBoolean(property3);
        zzbcf zzbcfVar = null;
        try {
            try {
                try {
                    zzbcf zzbcfVar2 = (zzbcf) Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, zzbcg.class.getClassLoader()).asSubclass(zzbcf.class).getConstructor(null).newInstance(null);
                    if (zzbcfVar2.zzb() != null) {
                        logger.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "JndiResourceResolverFactory not available, skipping.", zzbcfVar2.zzb());
                    } else {
                        zzbcfVar = zzbcfVar2;
                    }
                } catch (Exception e14) {
                    zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e14);
                }
            } catch (Exception e15) {
                zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e15);
            }
        } catch (ClassCastException e16) {
            zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e16);
        } catch (ClassNotFoundException e17) {
            zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e17);
        }
        zzl = zzbcfVar;
    }

    public zzbcg(String str, String str2, zzawx zzawxVar, zzbjv zzbjvVar, C52614v c52614v, boolean z14) throws NumberFormatException {
        C52609q.m165297r(zzawxVar, "args");
        this.zzs = zzbjvVar;
        URI uriCreate = URI.create("//".concat(String.valueOf((String) C52609q.m165297r(str2, "name"))));
        C52609q.m165291l(uriCreate.getHost() != null, "Invalid DNS name: %s", str2);
        this.zzp = (String) C52609q.m165298s(uriCreate.getAuthority(), "nameUri (%s) doesn't have an authority", uriCreate);
        this.zzq = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.zzr = zzawxVar.zza();
        } else {
            this.zzr = uriCreate.getPort();
        }
        this.zzd = (zzaxk) C52609q.m165297r(zzawxVar.zzb(), "proxyDetector");
        long nanos = 0;
        if (!z14) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j14 = 30;
            if (property != null) {
                try {
                    j14 = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    zzg.logp(Level.WARNING, "io.grpc.internal.DnsNameResolver", "getNetworkAddressCacheTtlNanos", "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            nanos = j14 > 0 ? TimeUnit.SECONDS.toNanos(j14) : j14;
        }
        this.zzt = nanos;
        this.zzv = (C52614v) C52609q.m165297r(c52614v, "stopwatch");
        this.zzu = (zzaya) C52609q.m165297r(zzawxVar.zzc(), "syncContext");
        Executor executorZzf = zzawxVar.zzf();
        this.zzx = executorZzf;
        this.zzy = executorZzf == null;
        this.zzz = (zzaxd) C52609q.m165297r(zzawxVar.zze(), "serviceConfigParser");
    }

    private final void zzm() {
        if (this.zzA || this.zzw) {
            return;
        }
        if (this.zzf) {
            long j14 = this.zzt;
            if (j14 != 0 && (j14 <= 0 || this.zzv.m165329d(TimeUnit.NANOSECONDS) <= this.zzt)) {
                return;
            }
        }
        this.zzA = true;
        this.zzx.execute(new zzbca(this, this.zzB));
    }

    private static String zzn() {
        if (zzm == null) {
            try {
                zzm = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e14) {
                throw new RuntimeException(e14);
            }
        }
        return zzm;
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public final String zza() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public final void zzb(zzaxa zzaxaVar) {
        C52609q.m165303x(this.zzB == null, "already started");
        if (this.zzy) {
            this.zzx = (Executor) zzbjw.zza(this.zzs);
        }
        this.zzB = (zzaxa) C52609q.m165297r(zzaxaVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        zzm();
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public final void zzc() {
        if (this.zzw) {
            return;
        }
        this.zzw = true;
        Executor executor = this.zzx;
        if (executor == null || !this.zzy) {
            return;
        }
        zzbjw.zzb(this.zzs, executor);
        this.zzx = null;
    }

    @Override // com.google.android.libraries.places.internal.zzaxe
    public final void zzd() {
        C52609q.m165303x(this.zzB != null, "not started");
        zzm();
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[LOOP:2: B:65:0x012b->B:158:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018f A[Catch: RuntimeException -> 0x015b, TryCatch #5 {RuntimeException -> 0x015b, blocks: (B:68:0x0137, B:69:0x013f, B:71:0x0145, B:74:0x015e, B:76:0x0166, B:78:0x016c, B:79:0x0170, B:81:0x0176, B:85:0x0187, B:87:0x018f, B:92:0x019c, B:95:0x01a8, B:97:0x01b0, B:99:0x01b6, B:100:0x01ba, B:102:0x01c0, B:104:0x01cc, B:109:0x01d6, B:110:0x01e5), top: B:143:0x0137 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a8 A[Catch: RuntimeException -> 0x015b, TryCatch #5 {RuntimeException -> 0x015b, blocks: (B:68:0x0137, B:69:0x013f, B:71:0x0145, B:74:0x015e, B:76:0x0166, B:78:0x016c, B:79:0x0170, B:81:0x0176, B:85:0x0187, B:87:0x018f, B:92:0x019c, B:95:0x01a8, B:97:0x01b0, B:99:0x01b6, B:100:0x01ba, B:102:0x01c0, B:104:0x01cc, B:109:0x01d6, B:110:0x01e5), top: B:143:0x0137 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.libraries.places.internal.zzbbx zze(boolean r20) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbcg.zze(boolean):com.google.android.libraries.places.internal.zzbbx");
    }

    public final /* synthetic */ zzauo zzf() throws IOException {
        zzaxj zzaxjVarZza = this.zzd.zza(InetSocketAddress.createUnresolved(this.zzq, this.zzr));
        if (zzaxjVarZza == null) {
            return null;
        }
        return new zzauo(Collections.singletonList(zzaxjVarZza), zzatc.zza);
    }

    public final /* synthetic */ String zzh() {
        return this.zzq;
    }

    public final /* synthetic */ long zzi() {
        return this.zzt;
    }

    public final /* synthetic */ zzaya zzj() {
        return this.zzu;
    }

    public final /* synthetic */ C52614v zzk() {
        return this.zzv;
    }

    public final /* synthetic */ void zzl(boolean z14) {
        this.zzA = false;
    }
}
