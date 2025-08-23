package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadx extends zzapo implements zzaqv {
    private static final zzadx zzm;
    private static volatile zzarb zzn;
    private int zzb;
    private zzabl zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    static {
        zzadx zzadxVar = new zzadx();
        zzm = zzadxVar;
        zzapo.zzbk(zzadx.class, zzadxVar);
    }

    private zzadx() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0005ဂ\u0004\u0006᠌\u0005\u0007င\u0006\b᠌\u0007", new Object[]{"zzb", "zze", "zzf", zzabm.zza, "zzg", zzadw.zza, "zzh", "zzi", "zzj", zzadv.zza, "zzk", "zzl", zzaam.zza});
        }
        if (i15 == 3) {
            return new zzadx();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzadu(bArr);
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
        synchronized (zzadx.class) {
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
