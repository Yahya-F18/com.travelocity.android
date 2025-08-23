package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzabt extends zzapo implements zzaqv {
    private static final zzabt zzt;
    private static volatile zzarb zzu;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzabh zzj;
    private zzaba zzk;
    private zzaaw zzl;
    private zzafo zzm;
    private zzabc zzn;
    private zzabf zzo;
    private zzafq zzp;
    private zzafy zzq;
    private zzafu zzr;
    private int zzs;

    static {
        zzabt zzabtVar = new zzabt();
        zzt = zzabtVar;
        zzapo.zzbk(zzabt.class, zzabtVar);
    }

    private zzabt() {
    }

    public static zzabo zza() {
        return (zzabo) zzt.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000f᠌\u000e", new Object[]{"zzb", "zze", zzabq.zza, "zzf", zzabs.zza, "zzg", "zzh", zzabp.zza, "zzi", zzabn.zza, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", zzabr.zza});
        }
        if (i15 == 3) {
            return new zzabt();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzabo(bArr);
        }
        if (i15 == 5) {
            return zzt;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzu;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzabt.class) {
            try {
                zzapkVar = zzu;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzt);
                    zzu = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(int i14) {
        this.zzb |= 4;
        this.zzg = i14;
    }

    public final /* synthetic */ void zzd(zzabh zzabhVar) {
        zzabhVar.getClass();
        this.zzj = zzabhVar;
        this.zzb |= 32;
    }

    public final /* synthetic */ void zze(zzaaw zzaawVar) {
        zzaawVar.getClass();
        this.zzl = zzaawVar;
        this.zzb |= 128;
    }

    public final /* synthetic */ void zzf(zzabc zzabcVar) {
        zzabcVar.getClass();
        this.zzn = zzabcVar;
        this.zzb |= 512;
    }

    public final /* synthetic */ void zzg(zzafy zzafyVar) {
        zzafyVar.getClass();
        this.zzq = zzafyVar;
        this.zzb |= 4096;
    }

    public final /* synthetic */ void zzi(int i14) {
        this.zze = i14 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzj(int i14) {
        this.zzf = i14 - 1;
        this.zzb |= 2;
    }
}
