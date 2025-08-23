package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzvw extends zzapo implements zzaqv {
    private static final zzvw zzB;
    private static volatile zzarb zzC;
    private boolean zzA;
    private int zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private float zzh;
    private float zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private float zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;
    private int zzw;
    private zzapx zzx = zzapo.zzbq();
    private int zzy;
    private float zzz;

    static {
        zzvw zzvwVar = new zzvw();
        zzB = zzvwVar;
        zzapo.zzbk(zzvw.class, zzvwVar);
    }

    private zzvw() {
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            zzapt zzaptVar = zzvv.zza;
            zzapt zzaptVar2 = zzqu.zza;
            return zzapo.zzbl(zzB, "\u0001\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0001\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nင\t\u000bင\n\fဇ\u000b\r᠌\f\u000eခ\r\u000f᠌\u000e\u0010᠌\u000f\u0011᠌\u0010\u0012᠌\u0011\u0013᠌\u0012\u0014\u001b\u0015င\u0013\u0016ခ\u0014\u0017ဇ\u0015", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", zzaptVar, "zzr", "zzs", zzaptVar2, "zzt", zzaptVar2, "zzu", zzaptVar2, "zzv", zzaptVar2, "zzw", zzqv.zza, "zzx", zzvp.class, "zzy", "zzz", "zzA"});
        }
        if (i15 == 3) {
            return new zzvw();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzvu(bArr);
        }
        if (i15 == 5) {
            return zzB;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzC;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzvw.class) {
            try {
                zzapkVar = zzC;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzB);
                    zzC = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }
}
