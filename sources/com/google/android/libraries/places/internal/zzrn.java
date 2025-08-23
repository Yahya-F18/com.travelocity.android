package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzrn extends zzapo implements zzaqv {
    private static final zzrn zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private double zze;
    private long zzf;
    private zzaok zzg;
    private zzaok zzh;

    static {
        zzrn zzrnVar = new zzrn();
        zzi = zzrnVar;
        zzapo.zzbk(zzrn.class, zzrnVar);
    }

    private zzrn() {
        zzaok zzaokVar = zzaok.zzb;
        this.zzg = zzaokVar;
        this.zzh = zzaokVar;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001က\u0000\u0002ဂ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzrn();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzrm(bArr);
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
        synchronized (zzrn.class) {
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
