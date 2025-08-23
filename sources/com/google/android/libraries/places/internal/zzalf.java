package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzalf extends zzapo implements zzaqv {
    private static final zzalf zzj;
    private static volatile zzarb zzk;
    private int zzb;
    private zzast zze;
    private zzast zzf;
    private zzamr zzg;
    private zzapx zzh = zzapo.zzbq();
    private String zzi = "";

    static {
        zzalf zzalfVar = new zzalf();
        zzj = zzalfVar;
        zzapo.zzbk(zzalf.class, zzalfVar);
    }

    private zzalf() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0002\u0003ဉ\u0001\u0004\u001b\u0005Ȉ", new Object[]{"zzb", "zze", "zzg", "zzf", "zzh", zzajp.class, "zzi"});
        }
        if (i15 == 3) {
            return new zzalf();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzale(bArr);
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
        synchronized (zzalf.class) {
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
}
