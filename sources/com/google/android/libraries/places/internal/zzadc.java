package com.google.android.libraries.places.internal;

import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzadc extends zzapo implements zzaqv {
    private static final zzadc zzS;
    private static volatile zzarb zzT;
    private zzabj zzA;
    private zzagb zzB;
    private boolean zzC;
    private zzabt zzE;
    private boolean zzF;
    private int zzH;
    private int zzK;
    private int zzM;
    private int zzN;
    private zzasl zzO;
    private zzaap zzP;
    private boolean zzQ;
    private int zzb;
    private int zze;
    private int zzf;
    private zzou zzh;
    private zzta zzi;
    private int zzj;
    private float zzk;
    private zzaem zzm;
    private zzabw zzo;
    private zzacd zzp;
    private zzaee zzq;
    private zzadp zzr;
    private zzadx zzs;
    private zzadt zzt;
    private zzaej zzu;
    private zzacp zzv;
    private zzade zzw;
    private zzadz zzx;
    private zzacs zzy;
    private zzacg zzz;
    private byte zzR = 2;
    private int zzg = 1;
    private zzapx zzl = zzapo.zzbq();
    private zzapx zzn = zzapo.zzbq();
    private String zzD = "";
    private String zzG = "";
    private String zzI = "";
    private String zzJ = "";
    private String zzL = "";

    static {
        zzadc zzadcVar = new zzadc();
        zzS = zzadcVar;
        zzapo.zzbk(zzadc.class, zzadcVar);
    }

    private zzadc() {
    }

    public static zzacv zza() {
        return (zzacv) zzS.zzbg();
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return Byte.valueOf(this.zzR);
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzS, "\u0001&\u0000\u0002\u0001&&\u0000\u0002\u0003\u0001᠌\u0001\u0002ဉ\u0002\u0003ᐉ\u0003\u0004\u001b\u0005ᐉ\u0006\u0006\u001b\u0007ဉ\u0007\bᐉ\b\t᠌\u0004\nခ\u0005\u000bဇ\u0015\fဉ\t\rဈ\u0016\u000eဉ\n\u000fဉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012ဉ\u000e\u0013ဉ\u000f\u0014ဉ\u0010\u0015ဉ\u0011\u0016ဉ\u0012\u0017ဉ\u0013\u0018ဉ\u0017\u0019င\u0000\u001aဉ\u0014\u001bဇ\u0018\u001cဈ\u0019\u001d᠌\u001a\u001eဈ\u001b\u001fဈ\u001c ᠌\u001d!ဈ\u001e\"᠌\u001f#᠌ $ဉ!%ဉ\"&ဇ#", new Object[]{"zzb", "zze", "zzg", zzacx.zza, "zzh", "zzi", "zzl", zzagf.class, "zzm", "zzn", zzabw.class, "zzo", "zzp", "zzj", zzacw.zza, "zzk", "zzC", "zzq", "zzD", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzE", "zzf", "zzB", "zzF", "zzG", "zzH", zzacy.zza, "zzI", "zzJ", "zzK", zzadb.zza, "zzL", "zzM", zzada.zza, "zzN", zzacz.zza, "zzO", "zzP", "zzQ"});
        }
        if (i15 == 3) {
            return new zzadc();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzacv(bArr);
        }
        if (i15 == 5) {
            return zzS;
        }
        if (i15 != 6) {
            this.zzR = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzarb zzarbVar = zzT;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzadc.class) {
            try {
                zzapkVar = zzT;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzS);
                    zzT = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final /* synthetic */ void zzc(zzou zzouVar) {
        zzouVar.getClass();
        this.zzh = zzouVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzd(zzaem zzaemVar) {
        zzaemVar.getClass();
        this.zzm = zzaemVar;
        this.zzb |= 64;
    }

    public final /* synthetic */ void zze(zzaee zzaeeVar) {
        zzaeeVar.getClass();
        this.zzq = zzaeeVar;
        this.zzb |= 512;
    }

    public final /* synthetic */ void zzf(zzadp zzadpVar) {
        zzadpVar.getClass();
        this.zzr = zzadpVar;
        this.zzb |= 1024;
    }

    public final /* synthetic */ void zzg(zzacp zzacpVar) {
        zzacpVar.getClass();
        this.zzv = zzacpVar;
        this.zzb |= Http2.INITIAL_MAX_FRAME_SIZE;
    }

    public final /* synthetic */ void zzh(zzabt zzabtVar) {
        zzabtVar.getClass();
        this.zzE = zzabtVar;
        this.zzb |= 8388608;
    }

    public final /* synthetic */ void zzi(boolean z14) {
        this.zzb |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        this.zzF = z14;
    }

    public final /* synthetic */ void zzj(String str) {
        str.getClass();
        this.zzb |= 33554432;
        this.zzG = str;
    }

    public final /* synthetic */ void zzk(String str) {
        this.zzb |= 134217728;
        this.zzI = "4.1.0";
    }

    public final /* synthetic */ void zzl(String str) {
        str.getClass();
        this.zzb |= 1073741824;
        this.zzL = str;
    }

    public final /* synthetic */ void zzm(zzaap zzaapVar) {
        zzaapVar.getClass();
        this.zzP = zzaapVar;
        this.zze |= 4;
    }

    public final /* synthetic */ void zzn(boolean z14) {
        this.zze |= 8;
        this.zzQ = z14;
    }

    public final /* synthetic */ void zzp(int i14) {
        this.zzg = i14;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzq(int i14) {
        this.zzK = i14 - 1;
        this.zzb |= 536870912;
    }

    public final /* synthetic */ void zzr(int i14) {
        this.zzM = i14 - 1;
        this.zzb |= Integer.MIN_VALUE;
    }

    public final /* synthetic */ void zzs(int i14) {
        this.zzN = i14 - 1;
        this.zze |= 1;
    }
}
