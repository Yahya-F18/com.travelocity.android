package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzuq extends zzapo implements zzaqv {
    private static final zzuq zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private long zze;
    private zzty zzf;
    private long zzg;
    private int zzh;
    private boolean zzi;

    static {
        zzuq zzuqVar = new zzuq();
        zzj = zzuqVar;
        zzapo.zzbk(zzuq.class, zzuqVar);
    }

    private zzuq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001စ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i15 == 3) {
            return new zzuq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzup(bArr);
        }
        if (i15 == 5) {
            return zzj;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzk;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzuq.class) {
            try {
                zzapkVar = zzk;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzj);
                    zzk = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
