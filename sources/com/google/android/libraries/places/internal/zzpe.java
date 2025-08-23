package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzpe extends zzapo implements zzaqv {
    private static final zzpe zzt;
    private static volatile zzarb zzu;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;

    static {
        zzpe zzpeVar = new zzpe();
        zzt = zzpeVar;
        zzapo.zzbk(zzpe.class, zzpeVar);
    }

    private zzpe() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဋ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rဋ\f\u000eဋ\r\u000fဋ\u000e", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i15 == 3) {
            return new zzpe();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzpd(bArr);
        }
        if (i15 == 5) {
            return zzt;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzu;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzpe.class) {
            try {
                zzapkVar = zzu;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzt);
                    zzu = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
