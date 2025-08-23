package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzqb extends zzapo implements zzaqv {
    private static final zzqb zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private int zze;
    private zzqd zzf;
    private zzql zzg;
    private zzqg zzh;
    private zzqj zzi;

    static {
        zzqb zzqbVar = new zzqb();
        zzj = zzqbVar;
        zzapo.zzbk(zzqb.class, zzqbVar);
    }

    private zzqb() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"zzb", "zze", zzqa.zza, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i15 == 3) {
            return new zzqb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzpz(bArr);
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
        synchronized (zzqb.class) {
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
