package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzakd extends zzapo implements zzaqv {
    private static final zzakd zzi;
    private static volatile zzarb zzj;
    private int zzb;
    private zzapx zze = zzapo.zzbq();
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzg = zzapo.zzbq();
    private zzajs zzh;

    static {
        zzakd zzakdVar = new zzakd();
        zzi = zzakdVar;
        zzapo.zzbk(zzakd.class, zzakdVar);
    }

    private zzakd() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဉ\u0000", new Object[]{"zzb", "zze", zzamt.class, "zzf", zzakx.class, "zzg", zzakc.class, "zzh"});
        }
        if (i15 == 3) {
            return new zzakd();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzajq(bArr);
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
        synchronized (zzakd.class) {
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
