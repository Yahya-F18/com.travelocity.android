package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzabw extends zzapo implements zzaqv {
    private static final zzabw zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        zzabw zzabwVar = new zzabw();
        zzh = zzabwVar;
        zzapo.zzbk(zzabw.class, zzabwVar);
    }

    private zzabw() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", zzabv.zza});
        }
        if (i15 == 3) {
            return new zzabw();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzabu(bArr);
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
        synchronized (zzabw.class) {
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
