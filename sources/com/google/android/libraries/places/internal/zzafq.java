package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafq extends zzapo implements zzaqv {
    private static final zzafq zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze;
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzg = zzapo.zzbq();

    static {
        zzafq zzafqVar = new zzafq();
        zzh = zzafqVar;
        zzapo.zzbk(zzafq.class, zzafqVar);
    }

    private zzafq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", zzafs.class});
        }
        if (i15 == 3) {
            return new zzafq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzafp(bArr);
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
        synchronized (zzafq.class) {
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
}
