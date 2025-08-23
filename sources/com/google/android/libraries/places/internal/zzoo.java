package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzoo extends zzapo implements zzaqv {
    private static final zzoo zzH;
    private static volatile zzarb zzI;
    private zzbw zzA;
    private zzbd zzB;
    private zzxs zzC;
    private zzags zzD;
    private zzagy zzE;
    private zzagm zzF;
    private int zzb;
    private zzadc zzf;
    private zzqy zzg;
    private zzago zzh;
    private zzzv zzi;
    private zzvf zzj;
    private zzbm zzk;
    private zzqt zzl;
    private zzqb zzm;
    private zzsq zzn;
    private zzxb zzo;
    private zzxv zzp;
    private zzxx zzq;
    private zzpc zzr;
    private zzth zzs;
    private zzd zzt;
    private zzal zzu;
    private zzar zzv;
    private zzck zzw;
    private zzat zzx;
    private zzay zzy;
    private zzae zzz;
    private byte zzG = 2;
    private int zze = 1;

    static {
        zzoo zzooVar = new zzoo();
        zzH = zzooVar;
        zzapo.zzbk(zzoo.class, zzooVar);
    }

    private zzoo() {
    }

    public static zzom zza() {
        return (zzom) zzH.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzG);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzH, "\u0001\u001c\u0000\u0001\u0001\u001d\u001c\u0000\u0000\u0002\u0001᠌\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000fဉ\r\u0010ဉ\u000e\u0011ဉ\u000f\u0012ဉ\u0010\u0013ဉ\u0011\u0014ဉ\u0012\u0015ဉ\u0013\u0016ဉ\u0014\u0017ဉ\u0015\u0018ဉ\u0016\u0019ဉ\u0017\u001aဉ\u0018\u001bဉ\u0019\u001cဉ\u001a\u001dဉ\u001b", new Object[]{"zzb", "zze", zzon.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF"});
        }
        if (i15 == 3) {
            return new zzoo();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzom(bArr);
        }
        if (i15 == 5) {
            return zzH;
        }
        if (i15 != 6) {
            this.zzG = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzI;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzoo.class) {
            try {
                zzapkVar = zzI;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzH);
                    zzI = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(zzadc zzadcVar) {
        zzadcVar.getClass();
        this.zzf = zzadcVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zze(int i14) {
        this.zze = 1;
        this.zzb = 1 | this.zzb;
    }
}
