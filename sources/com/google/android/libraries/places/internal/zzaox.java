package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaox extends zzapo implements zzaqv {
    private static final zzaox zzf;
    private static volatile zzarb zzg;
    private long zzb;
    private int zze;

    static {
        zzaox zzaoxVar = new zzaox();
        zzf = zzaoxVar;
        zzapo.zzbk(zzaox.class, zzaoxVar);
    }

    private zzaox() {
    }

    public static zzaox zze() {
        return zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return new zzarf(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzb", "zze"});
        }
        if (i15 == 3) {
            return new zzaox();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaow(bArr);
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
        synchronized (zzaox.class) {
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

    public final long zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zze;
    }
}
