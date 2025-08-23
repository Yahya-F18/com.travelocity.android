package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzrz extends zzapo implements zzaqv {
    private static final zzrz zzl;
    private static volatile zzarb zzm;
    private int zzb;
    private int zzf;
    private long zzg;
    private float zzh;
    private int zzi;
    private String zze = "";
    private String zzj = "";
    private zzaok zzk = zzaok.zzb;

    static {
        zzrz zzrzVar = new zzrz();
        zzl = zzrzVar;
        zzapo.zzbk(zzrz.class, zzrzVar);
    }

    private zzrz() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005င\u0004\u0006ဈ\u0005\u0007ည\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i15 == 3) {
            return new zzrz();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzry(bArr);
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
        synchronized (zzrz.class) {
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
