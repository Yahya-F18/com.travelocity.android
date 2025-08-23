package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbb extends zzapo implements zzaqv {
    private static final zzbb zzk;
    private static volatile zzarb zzl;
    private int zzb;
    private float zze;
    private float zzf;
    private float zzg;
    private int zzh;
    private long zzi;
    private float zzj;

    static {
        zzbb zzbbVar = new zzbb();
        zzk = zzbbVar;
        zzapo.zzbk(zzbb.class, zzbbVar);
    }

    private zzbb() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004င\u0003\u0005ဂ\u0004\u0006ခ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i15 == 3) {
            return new zzbb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzba(bArr);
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
        synchronized (zzbb.class) {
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
