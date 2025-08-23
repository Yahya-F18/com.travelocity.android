package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzsm extends zzapo implements zzaqv {
    private static final zzsm zzm;
    private static volatile zzarb zzn;
    private int zzb;
    private int zzg;
    private int zzh;
    private long zzi;
    private int zzj;
    private double zzl;
    private zzapv zze = zzapo.zzbn();
    private zzapv zzf = zzapo.zzbn();
    private zzapx zzk = zzapo.zzbq();

    static {
        zzsm zzsmVar = new zzsm();
        zzm = zzsmVar;
        zzapo.zzbk(zzsm.class, zzsmVar);
    }

    private zzsm() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001\u0016\u0002\u0016\u0003င\u0000\u0004င\u0001\u0005ဂ\u0002\u0006င\u0003\u0007\u001b\bက\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzsl.class, "zzl"});
        }
        if (i15 == 3) {
            return new zzsm();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzse(bArr);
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
        synchronized (zzsm.class) {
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
