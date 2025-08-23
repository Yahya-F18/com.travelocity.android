package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzcq extends zzapo implements zzaqv {
    private static final zzcq zzv;
    private static volatile zzarb zzw;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private float zzi;
    private int zzj;
    private int zzk;
    private float zzl;
    private int zzm;
    private int zzn;
    private float zzo;
    private int zzp;
    private float zzq;
    private int zzr;
    private int zzs;
    private float zzt;
    private int zzu;

    static {
        zzcq zzcqVar = new zzcq();
        zzv = zzcqVar;
        zzapo.zzbk(zzcq.class, zzcqVar);
    }

    private zzcq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzv, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004င\u0003\u0005ခ\u0004\u0006င\u0005\u0007င\u0006\bခ\u0007\tင\b\nင\t\u000bခ\n\fင\u000b\rခ\f\u000eင\r\u000fင\u000e\u0010ခ\u000f\u0011င\u0010", new Object[]{"zzb", "zze", zzcf.zza(), "zzf", zzch.zza(), "zzg", zzasn.zza(), "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i15 == 3) {
            return new zzcq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzcp(bArr);
        }
        if (i15 == 5) {
            return zzv;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzw;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzcq.class) {
            try {
                zzapkVar = zzw;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzv);
                    zzw = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
