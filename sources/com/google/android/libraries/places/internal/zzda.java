package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzda extends zzapo implements zzaqv {
    private static final zzda zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzda zzdaVar = new zzda();
        zzi = zzdaVar;
        zzapo.zzbk(zzda.class, zzdaVar);
    }

    private zzda() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"zzb", "zze", zzdd.zza, "zzf", zzdc.zza, "zzg", zzdb.zza, "zzh"});
        }
        if (i15 == 3) {
            return new zzda();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzcz(bArr);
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
        synchronized (zzda.class) {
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
