package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzagq extends zzapo implements zzaqv {
    private static final zzagq zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private zzbu zze;
    private zzapx zzf = zzapo.zzbq();
    private int zzg;

    static {
        zzagq zzagqVar = new zzagq();
        zzh = zzagqVar;
        zzapo.zzbk(zzagq.class, zzagqVar);
    }

    private zzagq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003င\u0001", new Object[]{"zzb", "zze", "zzf", zzbs.class, "zzg"});
        }
        if (i15 == 3) {
            return new zzagq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzagp(bArr);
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
        synchronized (zzagq.class) {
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
