package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzalt extends zzapo implements zzaqv {
    private static final zzalt zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private zzasp zzh;
    private boolean zzi;

    static {
        zzalt zzaltVar = new zzalt();
        zzj = zzaltVar;
        zzapo.zzbk(zzalt.class, zzaltVar);
    }

    private zzalt() {
    }

    public static zzalt zzh() {
        return zzj;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0005\u0007\u0006ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzi", "zzh"});
        }
        if (i15 == 3) {
            return new zzalt();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzals(bArr);
        }
        if (i15 == 5) {
            return zzj;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzk;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzalt.class) {
            try {
                zzapkVar = zzk;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzj);
                    zzk = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final int zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return (this.zzb & 8) != 0;
    }

    public final zzasp zzf() {
        zzasp zzaspVar = this.zzh;
        return zzaspVar == null ? zzasp.zzf() : zzaspVar;
    }

    public final boolean zzg() {
        return this.zzi;
    }
}
