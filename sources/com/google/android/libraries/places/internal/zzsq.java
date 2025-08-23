package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzsq extends zzapo implements zzaqv {
    private static final zzsq zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private zzcd zze;
    private zzsm zzf;
    private zzapx zzg = zzapo.zzbq();
    private int zzh;
    private int zzi;

    static {
        zzsq zzsqVar = new zzsq();
        zzj = zzsqVar;
        zzapo.zzbk(zzsq.class, zzsqVar);
    }

    private zzsq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0001\u0002\u001b\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0000", new Object[]{"zzb", "zzf", "zzg", zzsd.class, "zzh", zzsp.zza, "zzi", zzso.zza, "zze"});
        }
        if (i15 == 3) {
            return new zzsq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzsn(bArr);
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
        synchronized (zzsq.class) {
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
