package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaio extends zzapo implements zzaqv {
    private static final zzaio zzl;
    private static volatile zzarb zzm;
    private int zzb;
    private zzast zzg;
    private int zzi;
    private float zzj;
    private float zzk;
    private String zze = "";
    private String zzf = "";
    private zzapx zzh = zzapo.zzbq();

    static {
        zzaio zzaioVar = new zzaio();
        zzl = zzaioVar;
        zzapo.zzbk(zzaio.class, zzaioVar);
    }

    private zzaio() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzl, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004Ț\u0005\f\u0006\u0001\u0007ခ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i15 == 3) {
            return new zzaio();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzain(bArr);
        }
        if (i15 == 5) {
            return zzl;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzm;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaio.class) {
            try {
                zzapkVar = zzm;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzl);
                    zzm = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
