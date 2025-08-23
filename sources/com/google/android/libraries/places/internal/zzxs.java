package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzxs extends zzapo implements zzaqv {
    private static final zzxs zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        zzxs zzxsVar = new zzxs();
        zzh = zzxsVar;
        zzapo.zzbk(zzxs.class, zzxsVar);
    }

    private zzxs() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", zzxr.zza});
        }
        if (i15 == 3) {
            return new zzxs();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzxq(bArr);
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
        synchronized (zzxs.class) {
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
