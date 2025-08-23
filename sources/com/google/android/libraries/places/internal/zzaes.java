package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaes extends zzapo implements zzaqv {
    private static final zzaes zzf;
    private static volatile zzarb zzg;
    private zzapx zzb = zzapo.zzbq();
    private zzapx zze = zzapo.zzbq();

    static {
        zzaes zzaesVar = new zzaes();
        zzf = zzaesVar;
        zzapo.zzbk(zzaes.class, zzaesVar);
    }

    private zzaes() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zzb", "zze", zzaas.class});
        }
        if (i15 == 3) {
            return new zzaes();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaer(bArr);
        }
        if (i15 == 5) {
            return zzf;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzg;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaes.class) {
            try {
                zzapkVar = zzg;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzf);
                    zzg = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
