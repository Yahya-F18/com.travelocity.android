package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzwo extends zzapo implements zzaqv {
    private static final zzwo zzv;
    private static volatile zzarb zzw;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzapx zzj = zzapo.zzbq();
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private int zzu;

    static {
        zzwo zzwoVar = new zzwo();
        zzv = zzwoVar;
        zzapo.zzbk(zzwo.class, zzwoVar);
    }

    private zzwo() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzv, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006\u001b\u0007င\u0005\bင\u0006\tင\u0007\nင\b\u000bင\t\fင\n\rင\u000b\u000eင\f\u000fင\r\u0010င\u000e\u0011င\u000f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzwn.class, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i15 == 3) {
            return new zzwo();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzwl(bArr);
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
        synchronized (zzwo.class) {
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
