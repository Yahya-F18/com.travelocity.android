package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzwu extends zzapo implements zzaqv {
    private static final zzwu zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private long zzf;
    private zzapx zze = zzapo.zzbq();
    private zzapv zzg = zzapo.zzbn();
    private zzapv zzh = zzapo.zzbn();

    static {
        zzwu zzwuVar = new zzwu();
        zzi = zzwuVar;
        zzapo.zzbk(zzwu.class, zzwuVar);
    }

    private zzwu() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            zzapt zzaptVar = zzqv.zza;
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u001b\u0002ဂ\u0000\u0003ࠬ\u0004ࠬ", new Object[]{"zzb", "zze", zzwt.class, "zzf", "zzg", zzaptVar, "zzh", zzaptVar});
        }
        if (i15 == 3) {
            return new zzwu();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzwr(bArr);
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
        synchronized (zzwu.class) {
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
