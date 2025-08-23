package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzqj extends zzapo implements zzaqv {
    private static final zzqj zzh;
    private static volatile zzarb zzi;
    private int zzb;
    private zzpy zze;
    private int zzf;
    private int zzg;

    static {
        zzqj zzqjVar = new zzqj();
        zzh = zzqjVar;
        zzapo.zzbk(zzqj.class, zzqjVar);
    }

    private zzqj() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzb", "zze", "zzf", zzqi.zza, "zzg"});
        }
        if (i15 == 3) {
            return new zzqj();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzqh(bArr);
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
        synchronized (zzqj.class) {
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
