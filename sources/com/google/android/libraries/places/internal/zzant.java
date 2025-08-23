package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzant extends zzapo implements zzaqv {
    private static final zzant zzw;
    private static volatile zzarb zzx;
    private int zzb;
    private int zzh;
    private boolean zzj;
    private double zzk;
    private int zzl;
    private int zzm;
    private boolean zzp;
    private zzano zzq;
    private zzanq zzr;
    private zzanm zzs;
    private zzamx zzt;
    private zzans zzu;
    private boolean zzv;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzi = "";
    private String zzn = "";
    private zzapv zzo = zzapo.zzbn();

    static {
        zzant zzantVar = new zzant();
        zzw = zzantVar;
        zzapo.zzbk(zzant.class, zzantVar);
    }

    private zzant() {
    }

    public static zzank zza() {
        return (zzank) zzw.zzbg();
    }

    public static zzant zzc() {
        return zzw;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzw, "\u0000\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0006Ȉ\u0007\u0007\t\u0000\n\u0004\u000b,\f\u0007\rဉ\u0000\u000eဉ\u0001\u000fဉ\u0002\u0010ဉ\u0003\u0011ဉ\u0004\u0012\u0004\u0013Ȉ\u0014\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzm", "zzn", "zzv"});
        }
        if (i15 == 3) {
            return new zzant();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzank(bArr);
        }
        if (i15 == 5) {
            return zzw;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzx;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzant.class) {
            try {
                zzapkVar = zzx;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzw);
                    zzx = zzapkVar;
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
        str.getClass();
        this.zzf = str;
    }

    public final /* synthetic */ void zzf(String str) {
        this.zzg = str;
    }

    public final /* synthetic */ void zzg(String str) {
        this.zzi = str;
    }

    public final /* synthetic */ void zzh(boolean z14) {
        this.zzj = z14;
    }

    public final /* synthetic */ void zzi(double d14) {
        this.zzk = d14;
    }

    public final /* synthetic */ void zzj(int i14) {
        this.zzl = i14;
    }

    public final /* synthetic */ void zzk(Iterable iterable) {
        zzapv zzapvVar = this.zzo;
        if (!zzapvVar.zza()) {
            this.zzo = zzapo.zzbo(zzapvVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzo.zzh(((zzamn) it.next()).zza());
        }
    }

    public final /* synthetic */ void zzl(boolean z14) {
        this.zzp = z14;
    }

    public final /* synthetic */ void zzm(zzano zzanoVar) {
        zzanoVar.getClass();
        this.zzq = zzanoVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzn(zzanq zzanqVar) {
        zzanqVar.getClass();
        this.zzr = zzanqVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzo(zzanm zzanmVar) {
        zzanmVar.getClass();
        this.zzs = zzanmVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzp(zzamx zzamxVar) {
        zzamxVar.getClass();
        this.zzt = zzamxVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzq(zzans zzansVar) {
        zzansVar.getClass();
        this.zzu = zzansVar;
        this.zzb |= 16;
    }

    public final /* synthetic */ void zzs(int i14) {
        this.zzh = i14 - 2;
    }
}
