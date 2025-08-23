package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzwg extends zzapo implements zzaqv {
    private static final zzwg zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zzf;
    private String zze = "";
    private zzapx zzg = zzapo.zzbq();

    static {
        zzwg zzwgVar = new zzwg();
        zzh = zzwgVar;
        zzapo.zzbk(zzwg.class, zzwgVar);
    }

    private zzwg() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", zzwf.class});
        }
        if (i15 == 3) {
            return new zzwg();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzwd(bArr);
        }
        if (i15 == 5) {
            return zzh;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzi;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzwg.class) {
            try {
                zzapkVar = zzi;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzh);
                    zzi = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
