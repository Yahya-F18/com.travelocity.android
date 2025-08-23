package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzzr extends zzapo implements zzaqv {
    private static final zzzr zzq;
    private static volatile zzarb zzr;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zzapx zzm = zzapo.zzbq();
    private int zzn;
    private int zzo;
    private int zzp;

    static {
        zzzr zzzrVar = new zzzr();
        zzq = zzzrVar;
        zzapo.zzbk(zzzr.class, zzzrVar);
    }

    private zzzr() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzq, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\t\u001b\nင\b\u000b᠌\t\fင\n", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzzq.class, "zzn", "zzo", zzyu.zza, "zzp"});
        }
        if (i15 == 3) {
            return new zzzr();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzzo(bArr);
        }
        if (i15 == 5) {
            return zzq;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzr;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzzr.class) {
            try {
                zzapkVar = zzr;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzq);
                    zzr = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
