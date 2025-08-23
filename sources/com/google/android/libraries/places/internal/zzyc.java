package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzyc extends zzapo implements zzaqv {
    private static final zzyc zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private int zzj;

    static {
        zzyc zzycVar = new zzyc();
        zzk = zzycVar;
        zzapo.zzbk(zzyc.class, zzycVar);
    }

    private zzyc() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ဇ\u0004\u0006᠌\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzyb.zza});
        }
        if (i15 == 3) {
            return new zzyc();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzya(bArr);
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
        synchronized (zzyc.class) {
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
