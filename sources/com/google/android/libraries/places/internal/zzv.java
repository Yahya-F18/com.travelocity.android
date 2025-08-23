package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzv extends zzapo implements zzaqv {
    private static final zzv zzw;
    private static volatile zzarb zzx;
    private int zzb;
    private zzbu zze;
    private int zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private float zzm;
    private long zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private zzapx zzr = zzapo.zzbq();
    private zzapx zzs = zzapo.zzbq();
    private int zzt;
    private int zzu;
    private long zzv;

    static {
        zzv zzvVar = new zzv();
        zzw = zzvVar;
        zzapo.zzbk(zzv.class, zzvVar);
    }

    private zzv() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzw, "\u0004\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0002\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tခ\b\nဂ\t\u000bင\n\fဇ\u000b\r᠌\f\u000e\u001b\u000f\u001b\u0010င\r\u0011င\u000e\u0012ဂ\u000f", new Object[]{"zzb", "zze", "zzf", zzu.zza, "zzg", "zzh", zzap.zza, "zzi", zzn.zza, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", zzac.zza, "zzr", zzao.class, "zzs", zzao.class, "zzt", "zzu", "zzv"});
        }
        if (i15 == 3) {
            return new zzv();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzt(bArr);
        }
        if (i15 == 5) {
            return zzw;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzx;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzv.class) {
            try {
                zzapkVar = zzx;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzw);
                    zzx = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
