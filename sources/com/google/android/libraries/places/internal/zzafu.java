package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafu extends zzapo implements zzaqv {
    private static final zzafu zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private int zze;
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzh = zzapo.zzbq();

    static {
        zzafu zzafuVar = new zzafu();
        zzi = zzafuVar;
        zzapo.zzbk(zzafu.class, zzafuVar);
    }

    private zzafu() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001င\u0000\u0002\u001a\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", zzafw.class, "zzh", zzaas.class});
        }
        if (i15 == 3) {
            return new zzafu();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaft(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzafu.class) {
            try {
                zzapkVar = zzj;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzi);
                    zzj = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
