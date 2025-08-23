package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzuf extends zzapo implements zzaqv {
    private static final zzuf zzs;
    private static volatile zzarb zzt;
    private int zzb;
    private long zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private zzapw zzk = zzapo.zzbp();
    private long zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private int zzq;
    private long zzr;

    static {
        zzuf zzufVar = new zzuf();
        zzs = zzufVar;
        zzapo.zzbk(zzuf.class, zzufVar);
    }

    private zzuf() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            zzapt zzaptVar = zzuc.zza;
            zzapt zzaptVar2 = zzub.zza;
            zzapt zzaptVar3 = zztz.zza;
            return zzapo.zzbl(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001ဂ\u0000\u0002င\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006င\u0005\u0007\u0014\bဂ\u0006\t᠌\u0007\n᠌\b\u000b᠌\t\fဂ\n\rင\u000b\u000eဂ\f", new Object[]{"zzb", "zze", "zzf", "zzg", zzaptVar, "zzh", zzaptVar2, "zzi", zzaptVar3, "zzj", "zzk", "zzl", "zzm", zzaptVar, "zzn", zzaptVar2, "zzo", zzaptVar3, "zzp", "zzq", "zzr"});
        }
        if (i15 == 3) {
            return new zzuf();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzue(bArr);
        }
        if (i15 == 5) {
            return zzs;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzt;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzuf.class) {
            try {
                zzapkVar = zzt;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzs);
                    zzt = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
