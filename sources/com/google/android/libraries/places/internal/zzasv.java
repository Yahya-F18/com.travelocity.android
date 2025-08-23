package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasv extends zzapo implements zzaqv {
    private static final zzasv zzg;
    private static volatile zzarb zzh;
    private String zzb = "";
    private long zze;
    private int zzf;

    static {
        zzasv zzasvVar = new zzasv();
        zzg = zzasvVar;
        zzapo.zzbk(zzasv.class, zzasvVar);
    }

    private zzasv() {
    }

    public static zzasv zzf() {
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
            return zzapo.zzbl(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0004", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzasv();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzasu(bArr);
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
        synchronized (zzasv.class) {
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

    public final String zzc() {
        return this.zzb;
    }

    public final long zzd() {
        return this.zze;
    }

    public final int zze() {
        return this.zzf;
    }
}
