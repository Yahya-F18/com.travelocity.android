package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzanh extends zzapo implements zzaqv {
    private static final zzanh zzs;
    private static volatile zzarb zzt;
    private int zzb;
    private int zzk;
    private zzang zzl;
    private int zzm;
    private zzamx zzn;
    private boolean zzo;
    private double zzp;
    private boolean zzr;
    private String zze = "";
    private String zzf = "";
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzh = zzapo.zzbq();
    private zzapx zzi = zzapo.zzbq();
    private zzapx zzj = zzapo.zzbq();
    private zzapv zzq = zzapo.zzbn();

    static {
        zzanh zzanhVar = new zzanh();
        zzs = zzanhVar;
        zzapo.zzbk(zzanh.class, zzanhVar);
    }

    private zzanh() {
    }

    public static zzanc zza() {
        return (zzanc) zzs.zzbg();
    }

    public static zzanh zzc() {
        return zzs;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzs, "\u0000\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0005\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ț\u0005Ț\u0006Ț\u0007\u0004\bဉ\u0000\t\f\nဉ\u0001\u000b\u0007\f\u0000\r,\u000e\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i15 == 3) {
            return new zzanh();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzanc(bArr);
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
        synchronized (zzanh.class) {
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

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zze = str;
    }

    public final /* synthetic */ void zze(String str) {
        this.zzf = str;
    }

    public final /* synthetic */ void zzf(Iterable iterable) {
        zzapx zzapxVar = this.zzg;
        if (!zzapxVar.zza()) {
            this.zzg = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzg);
    }

    public final /* synthetic */ void zzg(Iterable iterable) {
        zzapx zzapxVar = this.zzh;
        if (!zzapxVar.zza()) {
            this.zzh = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzh);
    }

    public final /* synthetic */ void zzh(Iterable iterable) {
        zzapx zzapxVar = this.zzi;
        if (!zzapxVar.zza()) {
            this.zzi = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzi);
    }

    public final /* synthetic */ void zzi(Iterable iterable) {
        zzapx zzapxVar = this.zzj;
        if (!zzapxVar.zza()) {
            this.zzj = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzj);
    }

    public final /* synthetic */ void zzj(int i14) {
        this.zzk = i14;
    }

    public final /* synthetic */ void zzk(zzang zzangVar) {
        zzangVar.getClass();
        this.zzl = zzangVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzl(zzamx zzamxVar) {
        zzamxVar.getClass();
        this.zzn = zzamxVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzn(int i14) {
        this.zzm = i14 - 2;
    }
}
