package com.google.android.libraries.places.internal;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakp extends zzapo implements zzaqv {
    private static final zzakp zze;
    private static volatile zzarb zzf;
    private zzapx zzb = zzapo.zzbq();

    static {
        zzakp zzakpVar = new zzakp();
        zze = zzakpVar;
        zzapo.zzbk(zzakp.class, zzakpVar);
    }

    private zzakp() {
    }

    public static zzakp zzc() {
        return zze;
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
            return zzapo.zzbl(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzako.class});
        }
        if (i15 == 3) {
            return new zzakp();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzakl(bArr);
        }
        if (i15 == 5) {
            return zze;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzf;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzakp.class) {
            try {
                zzapkVar = zzf;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zze);
                    zzf = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
