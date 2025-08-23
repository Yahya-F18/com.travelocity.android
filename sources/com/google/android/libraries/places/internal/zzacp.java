package com.google.android.libraries.places.internal;

import okio.Segment;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzacp extends zzapo implements zzaqv {
    private static final zzacp zzu;
    private static volatile zzarb zzv;
    private int zzb;
    private int zze;
    private int zzf = 1;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private int zzt;

    static {
        zzacp zzacpVar = new zzacp();
        zzu = zzacpVar;
        zzapo.zzbk(zzacp.class, zzacpVar);
    }

    private zzacp() {
    }

    public static zzacm zza() {
        return (zzacm) zzu.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzu, "\u0001\u0010\u0000\u0001\u0001\u0011\u0010\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\nဋ\t\u000bဋ\n\fဋ\u000b\rဇ\f\u000eဋ\r\u000fဋ\b\u0010ဋ\u000e\u0011᠌\u000f", new Object[]{"zzb", "zze", zzaco.zza, "zzf", zzacl.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzm", "zzs", "zzt", zzacn.zza});
        }
        if (i15 == 3) {
            return new zzacp();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzacm(bArr);
        }
        if (i15 == 5) {
            return zzu;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzv;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzacp.class) {
            try {
                zzapkVar = zzv;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzu);
                    zzv = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(boolean z14) {
        this.zzb |= 4;
        this.zzg = z14;
    }

    public final /* synthetic */ void zzd(boolean z14) {
        this.zzb |= 8;
        this.zzh = z14;
    }

    public final /* synthetic */ void zze(boolean z14) {
        this.zzb |= 16;
        this.zzi = z14;
    }

    public final /* synthetic */ void zzf(int i14) {
        this.zzb |= 32;
        this.zzj = i14;
    }

    public final /* synthetic */ void zzg(int i14) {
        this.zzb |= 64;
        this.zzk = i14;
    }

    public final /* synthetic */ void zzh(int i14) {
        this.zzb |= 128;
        this.zzl = i14;
    }

    public final /* synthetic */ void zzi(int i14) {
        this.zzb |= 256;
        this.zzm = i14;
    }

    public final /* synthetic */ void zzj(int i14) {
        this.zzb |= 512;
        this.zzn = i14;
    }

    public final /* synthetic */ void zzk(int i14) {
        this.zzb |= 1024;
        this.zzo = i14;
    }

    public final /* synthetic */ void zzl(int i14) {
        this.zzb |= 2048;
        this.zzp = i14;
    }

    public final /* synthetic */ void zzm(boolean z14) {
        this.zzb |= 4096;
        this.zzq = z14;
    }

    public final /* synthetic */ void zzn(int i14) {
        this.zzb |= Segment.SIZE;
        this.zzr = i14;
    }

    public final /* synthetic */ void zzp(int i14) {
        this.zze = i14 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzq(int i14) {
        this.zzf = i14;
        this.zzb |= 2;
    }
}
