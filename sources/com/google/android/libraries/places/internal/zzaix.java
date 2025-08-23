package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaix extends zzapo implements zzaqv {
    private static final zzaix zzq;
    private static volatile zzarb zzr;
    private int zzb;
    private zzaiu zzf;
    private zzaiw zzg;
    private zzasr zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzp;
    private String zze = "";
    private zzapx zzh = zzapo.zzbq();
    private zzapx zzi = zzapo.zzbq();
    private String zzj = "";
    private String zzk = "";
    private String zzo = "";

    static {
        zzaix zzaixVar = new zzaix();
        zzq = zzaixVar;
        zzapo.zzbk(zzaix.class, zzaixVar);
    }

    private zzaix() {
    }

    public static zzais zza() {
        return (zzais) zzq.zzbg();
    }

    public static zzaix zzc() {
        return zzq;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzq, "\u0000\f\u0000\u0001\u0001\f\f\u0000\u0002\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ț\u0005Ț\u0006Ȉ\u0007Ȉ\bဉ\u0002\t\u0004\n\u0007\u000bȈ\f\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i15 == 3) {
            return new zzaix();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzais(bArr);
        }
        if (i15 == 5) {
            return zzq;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzr;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaix.class) {
            try {
                zzapkVar = zzr;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzq);
                    zzr = zzapkVar;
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

    public final /* synthetic */ void zze(zzaiu zzaiuVar) {
        zzaiuVar.getClass();
        this.zzf = zzaiuVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzf(zzaiw zzaiwVar) {
        zzaiwVar.getClass();
        this.zzg = zzaiwVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzg(String str) {
        str.getClass();
        zzapx zzapxVar = this.zzh;
        if (!zzapxVar.zza()) {
            this.zzh = zzapo.zzbr(zzapxVar);
        }
        this.zzh.add(str);
    }

    public final /* synthetic */ void zzh(String str) {
        str.getClass();
        zzapx zzapxVar = this.zzi;
        if (!zzapxVar.zza()) {
            this.zzi = zzapo.zzbr(zzapxVar);
        }
        this.zzi.add(str);
    }

    public final /* synthetic */ void zzi(String str) {
        str.getClass();
        this.zzj = str;
    }

    public final /* synthetic */ void zzj(String str) {
        this.zzk = str;
    }

    public final /* synthetic */ void zzk(zzasr zzasrVar) {
        zzasrVar.getClass();
        this.zzl = zzasrVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzl(int i14) {
        this.zzm = i14;
    }

    public final /* synthetic */ void zzm(String str) {
        str.getClass();
        this.zzo = str;
    }
}
