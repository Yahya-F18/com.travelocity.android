package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzvr extends zzapo implements zzaqv {
    private static final zzvr zzo;
    private static volatile zzarb zzp;
    private int zzb;
    private long zze;
    private long zzf;
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzh = zzapo.zzbq();
    private zzapx zzi = zzapo.zzbq();
    private zzapx zzj = zzapo.zzbq();
    private zzwa zzk;
    private zzwa zzl;
    private zzwa zzm;
    private zzwa zzn;

    static {
        zzvr zzvrVar = new zzvr();
        zzo = zzvrVar;
        zzapo.zzbk(zzvr.class, zzvrVar);
    }

    private zzvr() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဉ\u0002\bဉ\u0003\tဉ\u0004\nဉ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", zzvt.class, "zzh", zzvt.class, "zzi", zzvt.class, "zzj", zzvt.class, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i15 == 3) {
            return new zzvr();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzvq(bArr);
        }
        if (i15 == 5) {
            return zzo;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzp;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzvr.class) {
            try {
                zzapkVar = zzp;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzo);
                    zzp = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
