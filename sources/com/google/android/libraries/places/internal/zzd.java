package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzd extends zzapo implements zzaqv {
    private static final zzd zzq;
    private static volatile zzarb zzr;
    private int zzb;
    private zzcd zze;
    private zzah zzf;
    private zzk zzg;
    private zzm zzh;
    private zzh zzi;
    private zzv zzj;
    private zzf zzk;
    private zzq zzl;
    private zzab zzm;
    private zzz zzn;
    private zzs zzo;
    private zzx zzp;

    static {
        zzd zzdVar = new zzd();
        zzq = zzdVar;
        zzapo.zzbk(zzd.class, zzdVar);
    }

    private zzd() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzq, "\u0004\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0003\u0004ဉ\u0004\u0005ဉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bဉ\b\tဉ\t\nဉ\u0000\u000bဉ\n\fဉ\u000b", new Object[]{"zzb", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zze", "zzo", "zzp"});
        }
        if (i15 == 3) {
            return new zzd();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzc(bArr);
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
        synchronized (zzd.class) {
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
