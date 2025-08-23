package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzrv extends zzapo implements zzaqv {
    private static final zzrv zzv;
    private static volatile zzarb zzw;
    private int zzb;
    private int zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private float zzs;
    private float zzt;
    private int zzu;

    static {
        zzrv zzrvVar = new zzrv();
        zzv = zzrvVar;
        zzapo.zzbk(zzrv.class, zzrvVar);
    }

    private zzrv() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzv, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0000\u0000\u0001င\u0002\u0002င\u0003\u0003င\u0004\u0004ဇ\u0005\u0005င\u0006\u0006င\u0007\u0007င\b\bင\t\tဇ\n\nင\u000b\u000bင\f\fင\r\rခ\u000e\u000eခ\u000f\u000fင\u0010\u0010᠌\u0000\u0011ဂ\u0001", new Object[]{"zzb", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zze", zzrl.zza, "zzf"});
        }
        if (i15 == 3) {
            return new zzrv();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzru(bArr);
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
        synchronized (zzrv.class) {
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
