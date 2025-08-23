package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzqg extends zzapo implements zzaqv {
    private static final zzqg zzg;
    private static volatile zzarb zzh;
    private int zzb;
    private int zze;
    private String zzf = "";

    static {
        zzqg zzqgVar = new zzqg();
        zzg = zzqgVar;
        zzapo.zzbk(zzqg.class, zzqgVar);
    }

    private zzqg() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", zzqf.zza, "zzf"});
        }
        if (i15 == 3) {
            return new zzqg();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzqe(bArr);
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
        synchronized (zzqg.class) {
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
}
