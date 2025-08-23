package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbw extends zzapo implements zzaqv {
    private static final zzbw zze;
    private static volatile zzarb zzf;
    private zzapx zzb = zzapo.zzbq();

    static {
        zzbw zzbwVar = new zzbw();
        zze = zzbwVar;
        zzapo.zzbk(zzbw.class, zzbwVar);
    }

    private zzbw() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzcb.class});
        }
        if (i15 == 3) {
            return new zzbw();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzbv(bArr);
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
        synchronized (zzbw.class) {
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
