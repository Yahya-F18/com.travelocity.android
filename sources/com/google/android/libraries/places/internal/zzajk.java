package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzajk extends zzapo implements zzaqv {
    private static final zzajk zzf;
    private static volatile zzarb zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzajk zzajkVar = new zzajk();
        zzf = zzajkVar;
        zzapo.zzbk(zzajk.class, zzajkVar);
    }

    private zzajk() {
    }

    public final boolean zza() {
        return this.zzb == 1;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzf, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzb", zzajd.class, zzajf.class});
        }
        if (i15 == 3) {
            return new zzajk();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaiz(bArr);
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
        synchronized (zzajk.class) {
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

    public final zzajd zzc() {
        return this.zzb == 1 ? (zzajd) this.zze : zzajd.zzg();
    }
}
