package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzags extends zzapo implements zzaqv {
    private static final zzags zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze = 0;
    private Object zzf;
    private zzcd zzg;

    static {
        zzags zzagsVar = new zzags();
        zzh = zzagsVar;
        zzapo.zzbk(zzags.class, zzagsVar);
    }

    private zzags() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzf", "zze", "zzb", "zzg", zzagq.class, zzagw.class, zzagu.class});
        }
        if (i15 == 3) {
            return new zzags();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzagr(bArr);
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
        synchronized (zzags.class) {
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
