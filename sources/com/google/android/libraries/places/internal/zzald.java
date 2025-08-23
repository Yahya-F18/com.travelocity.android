package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzald extends zzapo implements zzaqv {
    private static final zzald zzh;
    private static volatile zzarb zzi;
    private String zzb = "";
    private String zze = "";
    private zzapx zzf = zzapo.zzbq();
    private String zzg = "";

    static {
        zzald zzaldVar = new zzald();
        zzh = zzaldVar;
        zzapo.zzbk(zzald.class, zzaldVar);
    }

    private zzald() {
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
            return zzapo.zzbl(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzald();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzalc(bArr);
        }
        if (i15 == 5) {
            return zzh;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzi;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzald.class) {
            try {
                zzapkVar = zzi;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzh);
                    zzi = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final String zzc() {
        return this.zze;
    }

    public final List zzd() {
        return this.zzf;
    }
}
