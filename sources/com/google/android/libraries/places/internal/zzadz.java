package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadz extends zzapo implements zzaqv {
    private static final zzadz zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private int zzf;
    private boolean zzh;
    private zzapx zze = zzapo.zzbq();
    private String zzg = "";

    static {
        zzadz zzadzVar = new zzadz();
        zzi = zzadzVar;
        zzapo.zzbk(zzadz.class, zzadzVar);
    }

    private zzadz() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002᠌\u0000\u0003ဈ\u0001\u0004ဇ\u0002", new Object[]{"zzb", "zze", "zzf", zzadw.zza, "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzadz();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzady(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadz.class) {
            try {
                zzapkVar = zzj;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzi);
                    zzj = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
