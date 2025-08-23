package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzalu extends zzapo implements zzaqv {
    private static final zzalu zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private zzalt zze;
    private zzalt zzf;

    static {
        zzalu zzaluVar = new zzalu();
        zzg = zzaluVar;
        zzapo.zzbk(zzalu.class, zzaluVar);
    }

    private zzalu() {
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i15 == 3) {
            return new zzalu();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzalr(bArr);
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
        synchronized (zzalu.class) {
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

    public final zzalt zzc() {
        zzalt zzaltVar = this.zze;
        return zzaltVar == null ? zzalt.zzh() : zzaltVar;
    }

    public final boolean zzd() {
        return (this.zzb & 2) != 0;
    }

    public final zzalt zze() {
        zzalt zzaltVar = this.zzf;
        return zzaltVar == null ? zzalt.zzh() : zzaltVar;
    }
}
