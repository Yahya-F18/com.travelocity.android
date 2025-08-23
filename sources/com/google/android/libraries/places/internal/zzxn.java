package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzxn extends zzapo implements zzaqv {
    private static final zzxn zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        zzxn zzxnVar = new zzxn();
        zzh = zzxnVar;
        zzapo.zzbk(zzxn.class, zzxnVar);
    }

    private zzxn() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", zzxm.zza, "zzf", "zzg"});
        }
        if (i15 == 3) {
            return new zzxn();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzxl(bArr);
        }
        if (i15 == 5) {
            return zzh;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzi;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzxn.class) {
            try {
                zzapkVar = zzi;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzh);
                    zzi = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
