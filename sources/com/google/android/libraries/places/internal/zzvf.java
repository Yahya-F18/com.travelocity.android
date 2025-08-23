package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzvf extends zzapo implements zzaqv {
    private static final zzvf zzv;
    private static volatile zzarb zzw;
    private int zzb;
    private zzvc zze;
    private zzuo zzg;
    private zzuo zzh;
    private zzqn zzi;
    private int zzj;
    private zzuq zzk;
    private zzum zzl;
    private zzuj zzm;
    private zzus zzn;
    private zzuh zzp;
    private zzuu zzq;
    private zztw zzr;
    private zzvw zzs;
    private zzvy zzt;
    private zzvn zzu;
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzo = zzapo.zzbq();

    static {
        zzvf zzvfVar = new zzvf();
        zzv = zzvfVar;
        zzapo.zzbk(zzvf.class, zzvfVar);
    }

    private zzvf() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzv, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004ဉ\u0002\u0005ဉ\u0003\u0006᠌\u0004\u0007ဉ\u0005\bဉ\u0006\tဉ\u0007\nဉ\b\u000b\u001b\fဉ\t\rဉ\n\u000eဉ\u000b\u000fဉ\f\u0010ဉ\r\u0011ဉ\u000e", new Object[]{"zzb", "zze", "zzf", zzvh.class, "zzg", "zzh", "zzi", "zzj", zzve.zza, "zzk", "zzl", "zzm", "zzn", "zzo", zzuy.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i15 == 3) {
            return new zzvf();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzvd(bArr);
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
        synchronized (zzvf.class) {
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
