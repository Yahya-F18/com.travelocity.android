package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasp extends zzapo implements zzaqv {
    private static final zzasp zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzasp zzaspVar = new zzasp();
        zzg = zzaspVar;
        zzapo.zzbk(zzasp.class, zzaspVar);
    }

    private zzasp() {
    }

    public static zzasp zzf() {
        return zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzasp();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaso(bArr);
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
        synchronized (zzasp.class) {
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

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zze;
    }

    public final int zze() {
        return this.zzf;
    }
}
