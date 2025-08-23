package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzxb extends zzapo implements zzaqv {
    private static final zzxb zzs;
    private static volatile zzarb zzt;
    private int zzb;
    private long zze;
    private zzwq zzf;
    private zzwq zzg;
    private zzxk zzh;
    private zzww zzi;
    private zzwg zzj;
    private zzxn zzk;
    private zzxp zzl;
    private zzxd zzm;
    private zzwc zzn;
    private zzwi zzo;
    private zzwz zzp;
    private zzxf zzq;
    private zzxh zzr;

    static {
        zzxb zzxbVar = new zzxb();
        zzs = zzxbVar;
        zzapo.zzbk(zzxb.class, zzxbVar);
    }

    private zzxb() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i15 == 3) {
            return new zzxb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzxa(bArr);
        }
        if (i15 == 5) {
            return zzs;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzt;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzxb.class) {
            try {
                zzapkVar = zzt;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzs);
                    zzt = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
