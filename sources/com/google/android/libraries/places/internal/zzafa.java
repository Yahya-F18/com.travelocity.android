package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzafa extends zzapo implements zzaqv {
    private static final zzafa zzn;
    private static volatile zzarb zzo;
    private int zzb;
    private int zze;
    private zzapx zzf = zzapo.zzbq();
    private zzapx zzg = zzapo.zzbq();
    private zzapx zzh = zzapo.zzbq();
    private zzapx zzi = zzapo.zzbq();
    private int zzj;
    private zzaeg zzk;
    private zzafl zzl;
    private boolean zzm;

    static {
        zzafa zzafaVar = new zzafa();
        zzn = zzafaVar;
        zzapo.zzbk(zzafa.class, zzafaVar);
    }

    private zzafa() {
    }

    public static zzaey zza() {
        return (zzaey) zzn.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001᠌\u0000\u0002\u001a\u0003\u001a\u0004\u001a\u0005\u001a\u0006င\u0001\u0007ဉ\u0002\bဉ\u0003\tဇ\u0004", new Object[]{"zzb", "zze", zzaez.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i15 == 3) {
            return new zzafa();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaey(bArr);
        }
        if (i15 == 5) {
            return zzn;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzo;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzafa.class) {
            try {
                zzapkVar = zzo;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzn);
                    zzo = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzapx zzapxVar = this.zzf;
        if (!zzapxVar.zza()) {
            this.zzf = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzf);
    }

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzapx zzapxVar = this.zzg;
        if (!zzapxVar.zza()) {
            this.zzg = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzg);
    }

    public final /* synthetic */ void zze(Iterable iterable) {
        zzapx zzapxVar = this.zzh;
        if (!zzapxVar.zza()) {
            this.zzh = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzh);
    }

    public final /* synthetic */ void zzf(Iterable iterable) {
        zzapx zzapxVar = this.zzi;
        if (!zzapxVar.zza()) {
            this.zzi = zzapo.zzbr(zzapxVar);
        }
        zzanx.zzaZ(iterable, this.zzi);
    }

    public final /* synthetic */ void zzg(int i14) {
        this.zzb |= 2;
        this.zzj = i14;
    }

    public final /* synthetic */ void zzh(zzaeg zzaegVar) {
        zzaegVar.getClass();
        this.zzk = zzaegVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzi(zzafl zzaflVar) {
        zzaflVar.getClass();
        this.zzl = zzaflVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzj(boolean z14) {
        this.zzb |= 16;
        this.zzm = z14;
    }

    public final /* synthetic */ void zzl(int i14) {
        this.zze = i14 - 1;
        this.zzb |= 1;
    }
}
