package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzsl extends zzapo implements zzaqv {
    private static final zzsl zzp;
    private static volatile zzarb zzq;
    private int zzb;
    private int zze = 0;
    private Object zzf;
    private zzsk zzg;
    private zzsh zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzo;

    static {
        zzsl zzslVar = new zzsl();
        zzp = zzslVar;
        zzapo.zzbk(zzsl.class, zzslVar);
    }

    private zzsl() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            zzapt zzaptVar = zzsp.zza;
            zzapt zzaptVar2 = zzso.zza;
            return zzapo.zzbl(zzp, "\u0001\f\u0001\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u00035\u0000\u0004᠌\u0002\u0005᠌\u0003\u0006\u083f\u0000\u00077\u0000\bဂ\u0004\t᠌\u0005\n᠌\u0006\u000bဂ\u0007\fင\b", new Object[]{"zzf", "zze", "zzb", "zzg", "zzh", "zzi", zzaptVar, "zzj", zzaptVar2, zzb.zza(), "zzk", "zzl", zzaptVar, "zzm", zzaptVar2, "zzn", "zzo"});
        }
        if (i15 == 3) {
            return new zzsl();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzsf(bArr);
        }
        if (i15 == 5) {
            return zzp;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzq;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzsl.class) {
            try {
                zzapkVar = zzq;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzp);
                    zzq = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
