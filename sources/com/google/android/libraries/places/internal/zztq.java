package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zztq extends zzapo implements zzaqv {
    private static final zztq zzo;
    private static volatile zzarb zzp;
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

    static {
        zztq zztqVar = new zztq();
        zzo = zztqVar;
        zzapo.zzbk(zztq.class, zztqVar);
    }

    private zztq() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဋ\b\nဋ\t", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i15 == 3) {
            return new zztq();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zztp(bArr);
        }
        if (i15 == 5) {
            return zzo;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzp;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zztq.class) {
            try {
                zzapkVar = zzp;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzo);
                    zzp = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
