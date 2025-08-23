package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzth extends zzapo implements zzaqv {
    private static final zzth zzB;
    private static volatile zzarb zzC;
    private int zzA;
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
    private zzto zzt;
    private zztq zzu;
    private zzte zzv;
    private zztj zzw;
    private zztl zzx;
    private int zzy;
    private int zzz;

    static {
        zzth zzthVar = new zzth();
        zzB = zzthVar;
        zzapo.zzbk(zzth.class, zzthVar);
    }

    private zzth() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzB, "\u0001\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001ဋ\u0001\u0002ဋ\u0002\u0003ဋ\u0003\u0004ဋ\u0004\u0005ဋ\u0005\u0006ဋ\u0006\u0007ဋ\u0007\bဋ\b\tဋ\t\nဋ\n\u000bဋ\u000b\fဋ\f\rဋ\r\u000eဋ\u000e\u000fဉ\u000f\u0010ဋ\u0000\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012\u0014ဉ\u0013\u0015᠌\u0014\u0016ဋ\u0015\u0017ဋ\u0016", new Object[]{"zzb", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zze", "zzu", "zzv", "zzw", "zzx", "zzy", zztg.zza, "zzz", "zzA"});
        }
        if (i15 == 3) {
            return new zzth();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zztf(bArr);
        }
        if (i15 == 5) {
            return zzB;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzC;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzth.class) {
            try {
                zzapkVar = zzC;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzB);
                    zzC = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
