package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbj extends zzapo implements zzaqv {
    private static final zzbj zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private zzbu zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        zzbj zzbjVar = new zzbj();
        zzk = zzbjVar;
        zzapo.zzbk(zzbj.class, zzbjVar);
    }

    private zzbj() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i15 == 3) {
            return new zzbj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzbi(bArr);
        }
        if (i15 == 5) {
            return zzk;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzl;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzbj.class) {
            try {
                zzapkVar = zzl;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzk);
                    zzl = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
