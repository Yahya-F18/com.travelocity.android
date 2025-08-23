package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzcy extends zzapo implements zzaqv {
    private static final zzcy zzr;
    private static volatile zzarb zzs;
    private int zzb;
    private int zze;
    private float zzf;
    private int zzg;
    private int zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private float zzm;
    private float zzn;
    private float zzo;
    private float zzp;
    private int zzq;

    static {
        zzcy zzcyVar = new zzcy();
        zzr = zzcyVar;
        zzapo.zzbk(zzcy.class, zzcyVar);
    }

    private zzcy() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzr, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003င\u0002\u0004င\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tခ\b\nခ\t\u000bခ\n\fခ\u000b\rင\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        }
        if (i15 == 3) {
            return new zzcy();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzcx(bArr);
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
        synchronized (zzcy.class) {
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
