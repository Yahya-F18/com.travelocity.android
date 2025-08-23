package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzcb extends zzapo implements zzaqv {
    private static volatile zzarb zzA;
    private static final zzcb zzz;
    private int zzb;
    private int zze;
    private int zzf;
    private float zzg;
    private int zzh;
    private int zzi;
    private float zzj;
    private int zzk;
    private int zzl;
    private float zzm;
    private int zzn;
    private int zzo;
    private float zzp;
    private int zzq;
    private float zzr;
    private float zzs;
    private double zzt;
    private int zzu;
    private boolean zzv;
    private int zzw;
    private boolean zzx;
    private int zzy;

    static {
        zzcb zzcbVar = new zzcb();
        zzz = zzcbVar;
        zzapo.zzbk(zzcb.class, zzcbVar);
    }

    private zzcb() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzz, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ခ\u0002\u0004င\u0003\u0005င\u0004\u0006ခ\u0005\u0007င\u0006\bင\u0007\tခ\b\nင\t\u000bင\n\fခ\u000b\rင\f\u000eခ\r\u000fခ\u000e\u0010က\u000f\u0011᠌\u0010\u0012ဇ\u0011\u0013᠌\u0012\u0014ဇ\u0013\u0015᠌\u0014", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", zzca.zza, "zzv", "zzw", zzby.zza, "zzx", "zzy", zzbz.zza});
        }
        if (i15 == 3) {
            return new zzcb();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzbx(bArr);
        }
        if (i15 == 5) {
            return zzz;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzA;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzcb.class) {
            try {
                zzapkVar = zzA;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzz);
                    zzA = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
