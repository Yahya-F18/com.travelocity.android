package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzajs extends zzapo implements zzaqv {
    private static final zzajs zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzast zze;
    private zzapx zzf = zzapo.zzbq();

    static {
        zzajs zzajsVar = new zzajs();
        zzg = zzajsVar;
        zzapo.zzbk(zzajs.class, zzajsVar);
    }

    private zzajs() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzb", "zze", "zzf", zzamt.class});
        }
        if (i15 == 3) {
            return new zzajs();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzajr(bArr);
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
        synchronized (zzajs.class) {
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
