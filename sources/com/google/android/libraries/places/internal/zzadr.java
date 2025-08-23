package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadr extends zzapo implements zzaqv {
    private static final zzadr zze;
    private static volatile zzarb zzf;
    private zzapv zzb = zzapo.zzbn();

    static {
        zzadr zzadrVar = new zzadr();
        zze = zzadrVar;
        zzapo.zzbk(zzadr.class, zzadrVar);
    }

    private zzadr() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠞ", new Object[]{"zzb", zzagd.zza});
        }
        if (i15 == 3) {
            return new zzadr();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzadq(bArr);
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
        synchronized (zzadr.class) {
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
