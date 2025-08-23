package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzajb extends zzapo implements zzaqv {
    private static final zzajb zzf;
    private static volatile zzarb zzg;
    private String zzb = "";
    private zzapx zze = zzapo.zzbq();

    static {
        zzajb zzajbVar = new zzajb();
        zzf = zzajbVar;
        zzapo.zzbk(zzajb.class, zzajbVar);
    }

    private zzajb() {
    }

    public static zzajb zzd() {
        return zzf;
    }

    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zze", zzajh.class});
        }
        if (i15 == 3) {
            return new zzajb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaja(bArr);
        }
        if (i15 == 5) {
            return zzf;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzg;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzajb.class) {
            try {
                zzapkVar = zzg;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzf);
                    zzg = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final List zzc() {
        return this.zze;
    }
}
