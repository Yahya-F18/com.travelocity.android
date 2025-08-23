package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzagy extends zzapo implements zzaqv {
    private static final zzagy zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze = 0;
    private Object zzf;
    private zzcd zzg;

    static {
        zzagy zzagyVar = new zzagy();
        zzh = zzagyVar;
        zzapo.zzbk(zzagy.class, zzagyVar);
    }

    private zzagy() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0004\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zzf", "zze", "zzb", "zzg", zzahc.class, zzaha.class});
        }
        if (i15 == 3) {
            return new zzagy();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzagx(bArr);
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
        synchronized (zzagy.class) {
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
