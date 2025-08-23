package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzalx extends zzapo implements zzaqv {
    private static final zzalx zzf;
    private static volatile zzarb zzg;
    private int zzb;
    private zzasp zze;

    static {
        zzalx zzalxVar = new zzalx();
        zzf = zzalxVar;
        zzapo.zzbk(zzalx.class, zzalxVar);
    }

    private zzalx() {
    }

    public final zzasp zza() {
        zzasp zzaspVar = this.zze;
        return zzaspVar == null ? zzasp.zzf() : zzaspVar;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i15 == 3) {
            return new zzalx();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzalw(bArr);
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
        synchronized (zzalx.class) {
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
