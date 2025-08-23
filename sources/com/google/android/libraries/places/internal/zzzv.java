package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzzv extends zzapo implements zzaqv {
    private static final zzzv zzx;
    private static volatile zzarb zzy;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private zzapv zzj = zzapo.zzbn();
    private int zzk;
    private zzzb zzl;
    private zzzr zzm;
    private zzyc zzn;
    private zzzl zzo;
    private zzzh zzp;
    private zzzn zzq;
    private zzyf zzr;
    private zzyk zzs;
    private zzaac zzt;
    private zzaaj zzu;
    private zzyt zzv;
    private zzyp zzw;

    static {
        zzzv zzzvVar = new zzzv();
        zzx = zzzvVar;
        zzapo.zzbk(zzzv.class, zzzvVar);
    }

    private zzzv() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzx, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0001\u0000\u0001᠌\u0001\u0002᠌\u0002\u0003င\u0003\u0004ဉ\u0006\u0005ဉ\u0007\u0006ဉ\b\u0007ဉ\t\bဇ\u0004\tဉ\n\nဉ\u000b\u000b\u0016\fင\u0005\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011င\u0000\u0012ဉ\u0010\u0013ဉ\u0011", new Object[]{"zzb", "zzf", zzzt.zza, "zzg", zzzu.zza, "zzh", "zzl", "zzm", "zzn", "zzo", "zzi", "zzp", "zzq", "zzj", "zzk", "zzr", "zzs", "zzt", "zzu", "zze", "zzv", "zzw"});
        }
        if (i15 == 3) {
            return new zzzv();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzzs(bArr);
        }
        if (i15 == 5) {
            return zzx;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzy;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzzv.class) {
            try {
                zzapkVar = zzy;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzx);
                    zzy = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
