package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaaj extends zzapo implements zzaqv {
    private static final zzaaj zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private int zze;
    private zzaag zzf;
    private zzaag zzg;
    private int zzh;
    private zzaal zzi;
    private zzzd zzj;

    static {
        zzaaj zzaajVar = new zzaaj();
        zzk = zzaajVar;
        zzapo.zzbk(zzaaj.class, zzaajVar);
    }

    private zzaaj() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zzb", "zze", zzaah.zza, "zzf", "zzg", "zzh", zzaai.zza, "zzi", "zzj"});
        }
        if (i15 == 3) {
            return new zzaaj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaad(bArr);
        }
        if (i15 == 5) {
            return zzk;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzl;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaaj.class) {
            try {
                zzapkVar = zzl;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzk);
                    zzl = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
