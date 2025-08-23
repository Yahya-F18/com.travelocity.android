package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzasl extends zzapo implements zzaqv {
    private static final zzasl zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private long zze;
    private zzaok zzf = zzaok.zzb;
    private String zzg = "";
    private zzaij zzh;

    static {
        zzasl zzaslVar = new zzasl();
        zzi = zzaslVar;
        zzapo.zzbk(zzasl.class, zzaslVar);
    }

    private zzasl() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဃ\u0000\u0002ለ\u0002\u0003ဉ\u0003\u0004ည\u0001", new Object[]{"zzb", "zze", "zzg", "zzh", "zzf"});
        }
        if (i15 == 3) {
            return new zzasl();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzask(bArr);
        }
        if (i15 == 5) {
            return zzi;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzj;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzasl.class) {
            try {
                zzapkVar = zzj;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzi);
                    zzj = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
