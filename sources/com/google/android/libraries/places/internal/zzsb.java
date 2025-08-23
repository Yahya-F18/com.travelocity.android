package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzsb extends zzapo implements zzaqv {
    private static final zzsb zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzapx zze = zzapo.zzbq();
    private zzcd zzf;

    static {
        zzsb zzsbVar = new zzsb();
        zzg = zzsbVar;
        zzapo.zzbk(zzsb.class, zzsbVar);
    }

    private zzsb() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zze", zzrz.class, "zzf"});
        }
        if (i15 == 3) {
            return new zzsb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzsa(bArr);
        }
        if (i15 == 5) {
            return zzg;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzh;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzsb.class) {
            try {
                zzapkVar = zzh;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzg);
                    zzh = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
