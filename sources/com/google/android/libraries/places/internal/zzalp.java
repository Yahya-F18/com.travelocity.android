package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzalp extends zzapo implements zzaqv {
    private static final zzalp zzi;
    private static volatile zzarb zzj;
    private String zzb = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        zzalp zzalpVar = new zzalp();
        zzi = zzalpVar;
        zzapo.zzbk(zzalp.class, zzalpVar);
    }

    private zzalp() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i15 == 3) {
            return new zzalp();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzalo(bArr);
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
        synchronized (zzalp.class) {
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
