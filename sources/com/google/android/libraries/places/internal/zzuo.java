package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzuo extends zzapo implements zzaqv {
    private static final zzuo zzu;
    private static volatile zzarb zzv;
    private int zzb;
    private long zze;
    private zzou zzf;
    private boolean zzg;
    private boolean zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private int zzo;
    private long zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;

    static {
        zzuo zzuoVar = new zzuo();
        zzu = zzuoVar;
        zzapo.zzbk(zzuo.class, zzuoVar);
    }

    private zzuo() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzu, "\u0001\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001စ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဇ\t\u000bင\n\fဂ\u000b\rင\f\u000eင\r\u000fင\u000e\u0010င\u000f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i15 == 3) {
            return new zzuo();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzun(bArr);
        }
        if (i15 == 5) {
            return zzu;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzv;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzuo.class) {
            try {
                zzapkVar = zzv;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzu);
                    zzv = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
