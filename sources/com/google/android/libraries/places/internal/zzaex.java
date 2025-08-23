package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaex extends zzapo implements zzaqv {
    private static final zzaex zzp;
    private static volatile zzarb zzq;
    private int zzb;
    private int zze;
    private boolean zzg;
    private double zzh;
    private int zzi;
    private boolean zzk;
    private zzaeg zzl;
    private zzaev zzm;
    private zzafl zzn;
    private boolean zzo;
    private String zzf = "";
    private zzapv zzj = zzapo.zzbn();

    static {
        zzaex zzaexVar = new zzaex();
        zzp = zzaexVar;
        zzapo.zzbk(zzaex.class, zzaexVar);
    }

    private zzaex() {
    }

    public static zzaet zza() {
        return (zzaet) zzp.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzp, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004က\u0003\u0005င\u0004\u0006'\u0007ဇ\u0005\bဉ\u0006\tဉ\u0007\nဉ\b\u000bဇ\t", new Object[]{"zzb", "zze", zzaew.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i15 == 3) {
            return new zzaex();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaet(bArr);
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
        synchronized (zzaex.class) {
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

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(boolean z14) {
        this.zzb |= 4;
        this.zzg = z14;
    }

    public final /* synthetic */ void zze(double d14) {
        this.zzb |= 8;
        this.zzh = d14;
    }

    public final /* synthetic */ void zzf(int i14) {
        this.zzb |= 16;
        this.zzi = i14;
    }

    public final /* synthetic */ void zzg(Iterable iterable) {
        zzapv zzapvVar = this.zzj;
        if (!zzapvVar.zza()) {
            this.zzj = zzapo.zzbo(zzapvVar);
        }
        zzanx.zzaZ(iterable, this.zzj);
    }

    public final /* synthetic */ void zzh(boolean z14) {
        this.zzb |= 32;
        this.zzk = z14;
    }

    public final /* synthetic */ void zzi(zzaeg zzaegVar) {
        zzaegVar.getClass();
        this.zzl = zzaegVar;
        this.zzb |= 64;
    }

    public final /* synthetic */ void zzj(zzaev zzaevVar) {
        zzaevVar.getClass();
        this.zzm = zzaevVar;
        this.zzb |= 128;
    }

    public final /* synthetic */ void zzk(zzafl zzaflVar) {
        zzaflVar.getClass();
        this.zzn = zzaflVar;
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzl(boolean z14) {
        this.zzb |= 512;
        this.zzo = z14;
    }

    public final /* synthetic */ void zzn(int i14) {
        this.zze = i14 - 1;
        this.zzb |= 1;
    }
}
