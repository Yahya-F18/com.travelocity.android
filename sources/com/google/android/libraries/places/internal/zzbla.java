package com.google.android.libraries.places.internal;

import io.ably.lib.transport.Defaults;
import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import mm3.C52609q;
import okhttp3.internal.http2.Settings;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbla extends zzaup {
    static final zzbmd zza;
    static final zzbjx zzb;
    private static final zzbjv zze;
    private final zzbfx zzc;
    private SSLSocketFactory zzf;
    private final zzbkg zzd = zzbki.zze();
    private final zzbjx zzj = zzb;
    private final zzbjx zzk = zzbjx.zza(zzbda.zzn);
    private final zzbmd zzg = zza;
    private int zzi = 1;
    private final long zzh = zzbda.zzj;

    static {
        Logger.getLogger(zzbla.class.getName());
        zzbmc zzbmcVar = new zzbmc(zzbmd.zza);
        zzbmcVar.zza(zzbmb.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, zzbmb.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, zzbmb.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, zzbmb.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, zzbmb.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, zzbmb.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        zzbmcVar.zzc(zzbmp.TLS_1_2);
        zzbmcVar.zze(true);
        zza = zzbmcVar.zzf();
        TimeUnit.DAYS.toNanos(1000L);
        zzbkv zzbkvVar = new zzbkv();
        zze = zzbkvVar;
        zzb = zzbjx.zza(zzbkvVar);
        EnumSet.of(zzayc.MTLS, zzayc.CUSTOM_MANAGERS);
    }

    private zzbla(String str) {
        this.zzc = new zzbfx(str, null, null, new zzbkx(this, null), new zzbkw(this, null));
    }

    public static zzbla zzd(String str, int i14) {
        return new zzbla(zzbda.zzc("places.googleapis.com", Defaults.TLS_PORT));
    }

    @Override // com.google.android.libraries.places.internal.zzaup
    public final zzawi zza() {
        return this.zzc;
    }

    public final zzbla zze() {
        C52609q.m165303x(true, "Cannot change security when using ChannelCredentials");
        this.zzi = 1;
        return this;
    }

    public final zzbkz zzf() {
        long j14 = this.zzh;
        zzbmd zzbmdVar = this.zzg;
        zzbkg zzbkgVar = this.zzd;
        return new zzbkz(this.zzj, this.zzk, null, zzh(), null, zzbmdVar, 4194304, false, Long.MAX_VALUE, j14, Settings.DEFAULT_INITIAL_WINDOW_SIZE, false, Integer.MAX_VALUE, zzbkgVar, false, null);
    }

    public final int zzg() {
        int i14 = this.zzi;
        int i15 = i14 - 1;
        if (i14 == 0) {
            throw null;
        }
        if (i15 == 0) {
            return Defaults.TLS_PORT;
        }
        throw new AssertionError("TLS not handled");
    }

    public final SSLSocketFactory zzh() {
        int i14 = this.zzi;
        int i15 = i14 - 1;
        if (i14 == 0) {
            throw null;
        }
        if (i15 != 0) {
            throw new RuntimeException("Unknown negotiation type: TLS");
        }
        try {
            if (this.zzf == null) {
                this.zzf = SSLContext.getInstance("Default", zzbmn.zze().zzf()).getSocketFactory();
            }
            return this.zzf;
        } catch (GeneralSecurityException e14) {
            throw new RuntimeException("TLS Provider failure", e14);
        }
    }
}
