package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaw extends zzapo implements zzaqv {
    private static final zzaw zzl;
    private static volatile zzarb zzm;
    private int zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private zzapv zzj = zzapo.zzbn();
    private int zzk;

    static {
        zzaw zzawVar = new zzaw();
        zzl = zzawVar;
        zzapo.zzbk(zzaw.class, zzawVar);
    }

    private zzaw() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            zzapt zzaptVar = zzap.zza;
            zzapt zzaptVar2 = zzav.zza;
            return zzapo.zzbl(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005င\u0004\u0006ࠞ\u0007᠌\u0005", new Object[]{"zzb", "zze", zzaptVar, "zzf", "zzg", "zzh", "zzi", "zzj", zzaptVar2, "zzk", zzaptVar2});
        }
        if (i15 == 3) {
            return new zzaw();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzau(bArr);
        }
        if (i15 == 5) {
            return zzl;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzm;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaw.class) {
            try {
                zzapkVar = zzm;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzl);
                    zzm = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
