package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzte extends zzapo implements zzaqv {
    private static final zzte zzr;
    private static volatile zzarb zzs;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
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

    static {
        zzte zzteVar = new zzte();
        zzr = zzteVar;
        zzapo.zzbk(zzte.class, zzteVar);
    }

    private zzte() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzr, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဋ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rဋ\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        }
        if (i15 == 3) {
            return new zzte();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zztd(bArr);
        }
        if (i15 == 5) {
            return zzr;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzs;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzte.class) {
            try {
                zzapkVar = zzs;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzr);
                    zzs = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
