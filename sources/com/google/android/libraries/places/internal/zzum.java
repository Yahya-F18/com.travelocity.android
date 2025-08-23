package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzum extends zzapo implements zzaqv {
    private static final zzum zzm;
    private static volatile zzarb zzn;
    private int zzb;
    private int zze;
    private long zzf;
    private zzty zzg;
    private long zzh;
    private int zzi;
    private zzapv zzj = zzapo.zzbn();
    private zzapv zzk = zzapo.zzbn();
    private int zzl;

    static {
        zzum zzumVar = new zzum();
        zzm = zzumVar;
        zzapo.zzbk(zzum.class, zzumVar);
    }

    private zzum() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001᠌\u0000\u0002စ\u0001\u0003ဉ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006\u0016\u0007\u0016\bင\u0005", new Object[]{"zzb", "zze", zzul.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i15 == 3) {
            return new zzum();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzuk(bArr);
        }
        if (i15 == 5) {
            return zzm;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzn;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzum.class) {
            try {
                zzapkVar = zzn;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzm);
                    zzn = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
