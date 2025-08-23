package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbq extends zzapo implements zzaqv {
    private static final zzbq zzm;
    private static volatile zzarb zzn;
    private int zzb;
    private zzbu zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;

    static {
        zzbq zzbqVar = new zzbq();
        zzm = zzbqVar;
        zzapo.zzbk(zzbq.class, zzbqVar);
    }

    private zzbq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006ဇ\u0005\u0007င\u0007\bင\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzl", "zzk"});
        }
        if (i15 == 3) {
            return new zzbq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzbp(bArr);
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
        synchronized (zzbq.class) {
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
