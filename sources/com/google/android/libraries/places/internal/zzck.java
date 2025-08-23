package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzck extends zzapo implements zzaqv {
    private static final zzck zzm;
    private static volatile zzarb zzn;
    private int zzb;
    private int zze;
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzh = zzapo.zzbq();
    private zzapx zzi = zzapo.zzbq();
    private zzapx zzj = zzapo.zzbq();
    private zzapx zzk = zzapo.zzbq();
    private zzapx zzl = zzapo.zzbq();

    static {
        zzck zzckVar = new zzck();
        zzm = zzckVar;
        zzapo.zzbk(zzck.class, zzckVar);
    }

    private zzck() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzm, "\u0001\b\u0000\u0001\u0001✐\b\u0000\u0007\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b✐᠌\u0000", new Object[]{"zzb", "zzf", zzco.class, "zzg", zzcq.class, "zzh", zzdg.class, "zzi", zzcy.class, "zzj", zzdi.class, "zzk", zzcw.class, "zzl", zzcu.class, "zze", zzcj.zza});
        }
        if (i15 == 3) {
            return new zzck();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzci(bArr);
        }
        if (i15 == 5) {
            return zzm;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzn;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzck.class) {
            try {
                zzapkVar = zzn;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzm);
                    zzn = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
