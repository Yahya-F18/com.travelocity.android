package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaip extends zzapo implements zzaqv {
    private static final zzaip zzf;
    private static volatile zzarb zzg;
    private zzapx zzb = zzapo.zzbq();
    private zzapx zze = zzapo.zzbq();

    static {
        zzaip zzaipVar = new zzaip();
        zzf = zzaipVar;
        zzapo.zzbk(zzaip.class, zzaipVar);
    }

    private zzaip() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzb", zzaio.class, "zze", zzail.class});
        }
        if (i15 == 3) {
            return new zzaip();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaim(bArr);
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
        synchronized (zzaip.class) {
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
