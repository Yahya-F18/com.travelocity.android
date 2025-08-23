package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzm extends zzapo implements zzaqv {
    private static final zzm zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private zzbu zze;
    private long zzf;
    private int zzg;
    private boolean zzh;
    private zzao zzi;

    static {
        zzm zzmVar = new zzm();
        zzj = zzmVar;
        zzapo.zzbk(zzm.class, zzmVar);
    }

    private zzm() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0005ဉ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", zzn.zza, "zzh", "zzi"});
        }
        if (i15 == 3) {
            return new zzm();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzl(bArr);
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
        synchronized (zzm.class) {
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
