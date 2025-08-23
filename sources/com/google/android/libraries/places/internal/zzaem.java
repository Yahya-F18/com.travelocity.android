package com.google.android.libraries.places.internal;

import com.expedia.bookings.utils.Constants;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzaem extends zzapo implements zzaqv {
    private static final zzaem zzB;
    private static volatile zzarb zzC;
    private int zzb;
    private int zze;
    private zzaby zzh;
    private zzafd zzi;
    private zzadk zzj;
    private zzaci zzk;
    private zzadi zzl;
    private zzack zzm;
    private zzadg zzn;
    private zzaff zzo;
    private zzaff zzp;
    private zzadm zzq;
    private zzacu zzr;
    private zzaeo zzs;
    private zzaeq zzt;
    private zzaeb zzu;
    private zzadr zzv;
    private zzaes zzw;
    private zzaex zzx;
    private zzafa zzy;
    private zzadi zzz;
    private byte zzA = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        zzaem zzaemVar = new zzaem();
        zzB = zzaemVar;
        zzapo.zzbk(zzaem.class, zzaemVar);
    }

    private zzaem() {
    }

    public static zzaek zza() {
        return (zzaek) zzB.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzB, "\u0001\u0016\u0000\u0001\u0001\u0016\u0016\u0000\u0000\u0004\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003\u0005ᐉ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bဉ\u0007\tᐉ\b\nဉ\t\u000bဉ\u000b\fဉ\n\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012\u0014ဉ\u0013\u0015ဉ\u0014\u0016ဉ\u0015", new Object[]{"zzb", "zze", zzael.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzp", "zzo", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz"});
        }
        if (i15 == 3) {
            return new zzaem();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzaek(bArr);
        }
        if (i15 == 5) {
            return zzB;
        }
        if (i15 != 6) {
            this.zzA = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzC;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzaem.class) {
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zze(zzadi zzadiVar) {
        zzadiVar.getClass();
        this.zzl = zzadiVar;
        this.zzb |= 128;
    }

    public final /* synthetic */ void zzf(zzack zzackVar) {
        zzackVar.getClass();
        this.zzm = zzackVar;
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzg(zzaex zzaexVar) {
        zzaexVar.getClass();
        this.zzx = zzaexVar;
        this.zzb |= 524288;
    }

    public final /* synthetic */ void zzh(zzafa zzafaVar) {
        zzafaVar.getClass();
        this.zzy = zzafaVar;
        this.zzb |= Constants.DEFAULT_MAX_CACHE_SIZE;
    }

    public final /* synthetic */ void zzi(zzadi zzadiVar) {
        zzadiVar.getClass();
        this.zzz = zzadiVar;
        this.zzb |= 2097152;
    }

    public final /* synthetic */ void zzk(int i14) {
        this.zze = i14 - 1;
        this.zzb |= 1;
    }
}
