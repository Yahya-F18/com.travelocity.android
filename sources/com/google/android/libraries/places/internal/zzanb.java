package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzanb extends zzapo implements zzaqv {
    private static final zzanb zzf;
    private static volatile zzarb zzg;
    private zzapx zzb = zzapo.zzbq();
    private String zze = "";

    static {
        zzanb zzanbVar = new zzanb();
        zzf = zzanbVar;
        zzapo.zzbk(zzanb.class, zzanbVar);
    }

    private zzanb() {
    }

    public final List zza() {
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
            return zzapo.zzbl(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"zzb", zzana.class, "zze"});
        }
        if (i15 == 3) {
            return new zzanb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzamy(bArr);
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
        synchronized (zzanb.class) {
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
}
