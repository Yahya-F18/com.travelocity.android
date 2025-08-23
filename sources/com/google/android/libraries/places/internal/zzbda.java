package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.C19213u;
import com.qualtrics.digital.RequestInterceptor;
import io.ably.lib.transport.Defaults;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import mm3.C52609q;
import mm3.C52613u;
import mm3.C52615w;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbda {
    public static final zzawm zza;
    public static final zzawm zzb;
    public static final zzawm zzc;
    public static final zzawm zzd;
    public static final zzawm zze;
    static final zzawm zzf;
    public static final zzawm zzg;
    public static final zzawm zzh;
    public static final zzawm zzi;
    public static final long zzj;
    public static final zzaxk zzk;
    public static final zzatf zzl;
    public static final zzbjv zzm;
    public static final zzbjv zzn;
    public static final InterfaceC52616x zzo;
    private static final Logger zzp = Logger.getLogger(zzbda.class.getName());
    private static final Set zzq = Collections.unmodifiableSet(EnumSet.of(zzaxp.OK, zzaxp.INVALID_ARGUMENT, zzaxp.NOT_FOUND, zzaxp.ALREADY_EXISTS, zzaxp.FAILED_PRECONDITION, zzaxp.ABORTED, zzaxp.OUT_OF_RANGE, zzaxp.DATA_LOSS));
    private static final zzats zzr;

    static {
        Charset.forName("US-ASCII");
        zza = zzawm.zzc("grpc-timeout", new zzbcz());
        zzawl zzawlVar = zzawq.zza;
        zzb = zzawm.zzc("grpc-encoding", zzawlVar);
        zzc = zzavi.zza("grpc-accept-encoding", new zzbcx(null));
        zzd = zzawm.zzc("content-encoding", zzawlVar);
        zze = zzavi.zza("accept-encoding", new zzbcx(null));
        zzf = zzawm.zzc(RequestInterceptor.CONTENT_LENGTH, zzawlVar);
        zzg = zzawm.zzc(RequestInterceptor.CONTENT_TYPE, zzawlVar);
        zzh = zzawm.zzc("te", zzawlVar);
        zzi = zzawm.zzc("user-agent", zzawlVar);
        C52613u.m165314e(',').m165319j();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zzj = timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        zzk = new zzbhl();
        zzl = zzatf.zza("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        zzr = new zzbct();
        zzm = new zzbcu();
        zzn = new zzbcv();
        zzo = new zzbcw();
    }

    private zzbda() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.libraries.places.internal.zzaxs zza(int r3) {
        /*
            r0 = 100
            if (r3 < r0) goto Lb
            r0 = 200(0xc8, float:2.8E-43)
            if (r3 >= r0) goto Lb
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.INTERNAL
            goto L37
        Lb:
            r0 = 400(0x190, float:5.6E-43)
            if (r3 == r0) goto L35
            r0 = 401(0x191, float:5.62E-43)
            if (r3 == r0) goto L32
            r0 = 403(0x193, float:5.65E-43)
            if (r3 == r0) goto L2f
            r0 = 404(0x194, float:5.66E-43)
            if (r3 == r0) goto L2c
            r0 = 429(0x1ad, float:6.01E-43)
            if (r3 == r0) goto L29
            r0 = 431(0x1af, float:6.04E-43)
            if (r3 == r0) goto L35
            switch(r3) {
                case 502: goto L29;
                case 503: goto L29;
                case 504: goto L29;
                default: goto L26;
            }
        L26:
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.UNKNOWN
            goto L37
        L29:
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.UNAVAILABLE
            goto L37
        L2c:
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.UNIMPLEMENTED
            goto L37
        L2f:
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.PERMISSION_DENIED
            goto L37
        L32:
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.UNAUTHENTICATED
            goto L37
        L35:
            com.google.android.libraries.places.internal.zzaxp r0 = com.google.android.libraries.places.internal.zzaxp.INTERNAL
        L37:
            com.google.android.libraries.places.internal.zzaxs r0 = r0.zzb()
            java.lang.String r1 = java.lang.String.valueOf(r3)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 17
            r2.<init>(r1)
            java.lang.String r1 = "HTTP status code "
            r2.append(r1)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            com.google.android.libraries.places.internal.zzaxs r3 = r0.zze(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzbda.zza(int):com.google.android.libraries.places.internal.zzaxs");
    }

    public static URI zzb(String str) {
        String str2;
        C52609q.m165297r(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e14) {
                e = e14;
                throw new IllegalArgumentException("Invalid authority: ".concat(String.valueOf(str2)), e);
            }
        } catch (URISyntaxException e15) {
            e = e15;
            str2 = str;
        }
    }

    public static String zzc(String str, int i14) {
        try {
            return new URI(null, null, "places.googleapis.com", Defaults.TLS_PORT, null, null, null).getAuthority();
        } catch (URISyntaxException e14) {
            throw new IllegalArgumentException("Invalid host or port: places.googleapis.com 443", e14);
        }
    }

    public static ThreadFactory zzd(String str, boolean z14) {
        return new C19213u().m52289e(true).m52290f(str).m52288b();
    }

    public static zzazr zze(zzavu zzavuVar, boolean z14) {
        zzavy zzavyVarZze = zzavuVar.zze();
        zzazr zzazrVarZza = zzavyVarZze != null ? ((zzbkf) zzavyVarZze.zze()).zza() : null;
        if (zzazrVarZza != null) {
            return zzazrVarZza;
        }
        if (!zzavuVar.zzf().zzj()) {
            if (zzavuVar.zzg()) {
                return new zzbcl(zzi(zzavuVar.zzf()), zzazp.DROPPED);
            }
            if (!z14) {
                return new zzbcl(zzi(zzavuVar.zzf()), zzazp.PROCESSED);
            }
        }
        return null;
    }

    public static zzats[] zzf(zzatg zzatgVar, zzawq zzawqVar, int i14, boolean z14) {
        List listZzg = zzatgVar.zzg();
        int size = listZzg.size();
        zzats[] zzatsVarArr = new zzats[size + 1];
        zzatq zzatqVarZza = zzatr.zza();
        zzatqVarZza.zza(zzatgVar);
        zzatqVarZza.zzb(i14);
        zzatqVarZza.zzc(z14);
        zzatr zzatrVarZzd = zzatqVarZza.zzd();
        for (int i15 = 0; i15 < listZzg.size(); i15++) {
            zzatsVarArr[i15] = ((zzatp) listZzg.get(i15)).zza(zzatrVarZzd, zzawqVar);
        }
        zzatsVarArr[size] = zzr;
        return zzatsVarArr;
    }

    public static void zzg(zzbka zzbkaVar) throws IOException {
        while (true) {
            InputStream inputStreamZza = zzbkaVar.zza();
            if (inputStreamZza == null) {
                return;
            } else {
                zzh(inputStreamZza);
            }
        }
    }

    public static void zzh(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (IOException e14) {
            zzp.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e14);
        }
    }

    public static zzaxs zzi(zzaxs zzaxsVar) {
        C52609q.m165283d(zzaxsVar != null);
        if (!zzq.contains(zzaxsVar.zzg())) {
            return zzaxsVar;
        }
        zzaxs zzaxsVar2 = zzaxs.zzh;
        String strValueOf = String.valueOf(zzaxsVar.zzg());
        String strZzh = zzaxsVar.zzh();
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + 47 + String.valueOf(strZzh).length());
        sb4.append("Inappropriate status code from control plane: ");
        sb4.append(strValueOf);
        sb4.append(" ");
        sb4.append(strZzh);
        return zzaxsVar2.zze(sb4.toString()).zzd(zzaxsVar.zzi());
    }

    public static boolean zzj(String str, boolean z14) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        return !C52615w.m165334b(strTrim) && Boolean.parseBoolean(strTrim);
    }
}
