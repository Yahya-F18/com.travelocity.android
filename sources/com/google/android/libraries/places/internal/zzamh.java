package com.google.android.libraries.places.internal;

import com.expedia.bookings.utils.Constants;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzamh extends zzapo implements zzaqv {
    private static final zzamh zzaB;
    private static volatile zzarb zzaC;
    private int zzB;
    private int zzC;
    private int zzE;
    private boolean zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private boolean zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private zzaly zzT;
    private zzast zzW;
    private boolean zzX;
    private boolean zzY;
    private boolean zzZ;
    private zzamp zzaA;
    private boolean zzaa;
    private boolean zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private boolean zzag;
    private boolean zzah;
    private boolean zzai;
    private zzamc zzaj;
    private zzama zzak;
    private zzalb zzam;
    private boolean zzan;
    private boolean zzao;
    private boolean zzap;
    private boolean zzaq;
    private boolean zzar;
    private zzakp zzas;
    private zzakj zzat;
    private zzaln zzau;
    private zzalf zzav;
    private boolean zzax;
    private zzaip zzay;
    private zzalp zzaz;
    private int zzb;
    private int zze;
    private zzast zzh;
    private zzast zzk;
    private zzame zzq;
    private zzasr zzr;
    private zzahe zzs;
    private double zzt;
    private zzaly zzx;
    private int zzy;
    private String zzf = "";
    private String zzg = "";
    private zzapx zzi = zzapo.zzbq();
    private String zzj = "";
    private String zzl = "";
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private zzapx zzp = zzapo.zzbq();
    private String zzu = "";
    private String zzv = "";
    private zzapx zzw = zzapo.zzbq();
    private zzapx zzz = zzapo.zzbq();
    private String zzA = "";
    private zzapx zzD = zzapo.zzbq();
    private String zzF = "";
    private String zzG = "";
    private zzapx zzU = zzapo.zzbq();
    private zzapx zzV = zzapo.zzbq();
    private zzapx zzal = zzapo.zzbq();
    private zzapx zzaw = zzapo.zzbq();

    static {
        zzamh zzamhVar = new zzamh();
        zzaB = zzamhVar;
        zzapo.zzbk(zzamh.class, zzamhVar);
    }

    private zzamh() {
    }

    public static zzamh zzaT() {
        return zzaB;
    }

    public final boolean zzA() {
        return (this.zzb & 64) != 0;
    }

    public final int zzB() {
        return this.zzy;
    }

    public final List zzC() {
        return this.zzz;
    }

    public final String zzD() {
        return this.zzA;
    }

    public final zzalj zzE() {
        int i14 = this.zzB;
        zzalj zzaljVar = i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? null : zzalj.FUTURE_OPENING : zzalj.CLOSED_PERMANENTLY : zzalj.CLOSED_TEMPORARILY : zzalj.OPERATIONAL : zzalj.BUSINESS_STATUS_UNSPECIFIED;
        return zzaljVar == null ? zzalj.UNRECOGNIZED : zzaljVar;
    }

    public final zzamn zzF() {
        int i14 = this.zzC;
        zzamn zzamnVar = i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? null : zzamn.PRICE_LEVEL_VERY_EXPENSIVE : zzamn.PRICE_LEVEL_EXPENSIVE : zzamn.PRICE_LEVEL_MODERATE : zzamn.PRICE_LEVEL_INEXPENSIVE : zzamn.PRICE_LEVEL_FREE : zzamn.PRICE_LEVEL_UNSPECIFIED;
        return zzamnVar == null ? zzamn.UNRECOGNIZED : zzamnVar;
    }

    public final List zzG() {
        return this.zzD;
    }

    public final boolean zzH() {
        return (this.zzb & 128) != 0;
    }

    public final int zzI() {
        return this.zzE;
    }

    public final String zzJ() {
        return this.zzF;
    }

    public final String zzK() {
        return this.zzG;
    }

    public final boolean zzL() {
        return (this.zzb & 256) != 0;
    }

    public final boolean zzM() {
        return this.zzH;
    }

    public final boolean zzN() {
        return (this.zzb & 512) != 0;
    }

    public final boolean zzO() {
        return this.zzI;
    }

    public final boolean zzP() {
        return (this.zzb & 1024) != 0;
    }

    public final boolean zzQ() {
        return this.zzJ;
    }

    public final boolean zzR() {
        return (this.zzb & 2048) != 0;
    }

    public final boolean zzS() {
        return this.zzK;
    }

    public final boolean zzT() {
        return (this.zzb & 4096) != 0;
    }

    public final boolean zzU() {
        return this.zzL;
    }

    public final boolean zzV() {
        return (this.zzb & Segment.SIZE) != 0;
    }

    public final boolean zzW() {
        return this.zzM;
    }

    public final boolean zzX() {
        return (this.zzb & Http2.INITIAL_MAX_FRAME_SIZE) != 0;
    }

    public final boolean zzY() {
        return this.zzN;
    }

    public final boolean zzZ() {
        return (this.zzb & 32768) != 0;
    }

    public final String zza() {
        return this.zzf;
    }

    public final boolean zzaA() {
        return this.zzac;
    }

    public final boolean zzaB() {
        return (this.zzb & 536870912) != 0;
    }

    public final boolean zzaC() {
        return this.zzae;
    }

    public final boolean zzaD() {
        return (this.zzb & 1073741824) != 0;
    }

    public final boolean zzaE() {
        return this.zzaf;
    }

    public final boolean zzaF() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean zzaG() {
        return this.zzag;
    }

    public final boolean zzaH() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzaI() {
        return this.zzah;
    }

    public final boolean zzaJ() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzaK() {
        return this.zzai;
    }

    public final zzamc zzaL() {
        zzamc zzamcVar = this.zzaj;
        return zzamcVar == null ? zzamc.zzj() : zzamcVar;
    }

    public final zzama zzaM() {
        zzama zzamaVar = this.zzak;
        return zzamaVar == null ? zzama.zzp() : zzamaVar;
    }

    public final List zzaN() {
        return this.zzal;
    }

    public final zzalb zzaO() {
        zzalb zzalbVar = this.zzam;
        return zzalbVar == null ? zzalb.zzj() : zzalbVar;
    }

    public final boolean zzaP() {
        return (this.zze & 1024) != 0;
    }

    public final zzakp zzaQ() {
        zzakp zzakpVar = this.zzas;
        return zzakpVar == null ? zzakp.zzc() : zzakpVar;
    }

    public final boolean zzaR() {
        return (this.zze & 2048) != 0;
    }

    public final zzakj zzaS() {
        zzakj zzakjVar = this.zzat;
        return zzakjVar == null ? zzakj.zzd() : zzakjVar;
    }

    public final boolean zzaa() {
        return this.zzO;
    }

    public final boolean zzab() {
        return (this.zzb & 65536) != 0;
    }

    public final boolean zzac() {
        return this.zzP;
    }

    public final boolean zzad() {
        return (this.zzb & 131072) != 0;
    }

    public final boolean zzae() {
        return this.zzQ;
    }

    public final boolean zzaf() {
        return (this.zzb & 262144) != 0;
    }

    public final boolean zzag() {
        return this.zzR;
    }

    public final boolean zzah() {
        return (this.zzb & 524288) != 0;
    }

    public final boolean zzai() {
        return this.zzS;
    }

    public final boolean zzaj() {
        return (this.zzb & Constants.DEFAULT_MAX_CACHE_SIZE) != 0;
    }

    public final zzaly zzak() {
        zzaly zzalyVar = this.zzT;
        return zzalyVar == null ? zzaly.zzf() : zzalyVar;
    }

    public final List zzal() {
        return this.zzU;
    }

    public final List zzam() {
        return this.zzV;
    }

    public final boolean zzan() {
        return (this.zzb & 2097152) != 0;
    }

    public final zzast zzao() {
        zzast zzastVar = this.zzW;
        return zzastVar == null ? zzast.zze() : zzastVar;
    }

    public final boolean zzap() {
        return (this.zzb & 4194304) != 0;
    }

    public final boolean zzaq() {
        return this.zzX;
    }

    public final boolean zzar() {
        return (this.zzb & 8388608) != 0;
    }

    public final boolean zzas() {
        return this.zzY;
    }

    public final boolean zzat() {
        return (this.zzb & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0;
    }

    public final boolean zzau() {
        return this.zzZ;
    }

    public final boolean zzav() {
        return (this.zzb & 33554432) != 0;
    }

    public final boolean zzaw() {
        return this.zzaa;
    }

    public final boolean zzax() {
        return (this.zzb & 67108864) != 0;
    }

    public final boolean zzay() {
        return this.zzab;
    }

    public final boolean zzaz() {
        return (this.zzb & 134217728) != 0;
    }

    @Override // com.google.android.libraries.places.internal.zzapo
    public final Object zzb(int i14, Object obj, Object obj2) {
        zzarb zzapkVar;
        int i15 = i14 - 1;
        if (i15 == 0) {
            return (byte) 1;
        }
        if (i15 == 2) {
            return zzapo.zzbl(zzaB, "\u0000J\u0000\u0002\u0001VJ\u0000\t\u0000\u0001Ȉ\u0002Ȉ\u0005Ț\u0007Ȉ\bȈ\tȈ\n\u001b\u000bဉ\u0002\fဉ\u0003\rဉ\u0004\u000e\u0000\u000fȈ\u0010Ȉ\u0015ဉ\u0005\u0016င\u0006\u0018Ȉ\u0019\f\u001a\f\u001b\u001b\u001cင\u0007\u001dȈ\u001eȈ\u001fဉ\u0000 ဉ\u0001!ဇ\b\"ဇ\t#ဇ\n$ဇ\u000b&ဇ\f'ဇ\r(ဇ\u000e)ဇ\u000f*ဇ\u0010+ဇ\u0011,ဇ\u0012-ဇ\u0013.ဉ\u0014/\u001b1\u001b2Ȉ3Ȉ4ဉ\u00155\u001b6\u001b7ဇ\u00168ဇ\u00179ဇ\u0018:ဇ\u0019;ဇ\u001a<ဇ\u001b=ဇ\u001c>ဇ\u001d?ဇ\u001e@ဇ\u001fAဇ Bဇ!Cဉ\"Fဉ#G\u001bHဉ$Iဇ%Jဇ&Kဇ'Lဇ(Mဇ)Nဉ*Oဉ+Pဉ,Qဉ-R\u001bSဇ.Tဉ/Uဉ0Vဉ1", new Object[]{"zzb", "zze", "zzf", "zzg", "zzi", "zzl", "zzm", "zzn", "zzp", zzald.class, "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzx", "zzy", "zzA", "zzB", "zzC", "zzD", zzalh.class, "zzE", "zzF", "zzG", "zzh", "zzk", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", zzaly.class, "zzV", zzaly.class, "zzj", "zzo", "zzW", "zzw", zzamt.class, "zzz", zzakx.class, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", zzamg.class, "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", zzall.class, "zzax", "zzay", "zzaz", "zzaA"});
        }
        if (i15 == 3) {
            return new zzamh();
        }
        byte[] bArr = null;
        if (i15 == 4) {
            return new zzali(bArr);
        }
        if (i15 == 5) {
            return zzaB;
        }
        if (i15 != 6) {
            throw null;
        }
        zzarb zzarbVar = zzaC;
        if (zzarbVar != null) {
            return zzarbVar;
        }
        synchronized (zzamh.class) {
            try {
                zzapkVar = zzaC;
                if (zzapkVar == null) {
                    zzapkVar = new zzapk(zzaB);
                    zzaC = zzapkVar;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zzapkVar;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return (this.zzb & 1) != 0;
    }

    public final zzast zze() {
        zzast zzastVar = this.zzh;
        return zzastVar == null ? zzast.zze() : zzastVar;
    }

    public final List zzf() {
        return this.zzi;
    }

    public final String zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return (this.zzb & 2) != 0;
    }

    public final zzast zzi() {
        zzast zzastVar = this.zzk;
        return zzastVar == null ? zzast.zze() : zzastVar;
    }

    public final String zzj() {
        return this.zzl;
    }

    public final String zzk() {
        return this.zzm;
    }

    public final String zzl() {
        return this.zzn;
    }

    public final String zzm() {
        return this.zzo;
    }

    public final List zzn() {
        return this.zzp;
    }

    public final boolean zzo() {
        return (this.zzb & 4) != 0;
    }

    public final zzame zzp() {
        zzame zzameVar = this.zzq;
        return zzameVar == null ? zzame.zzd() : zzameVar;
    }

    public final boolean zzq() {
        return (this.zzb & 8) != 0;
    }

    public final zzasr zzr() {
        zzasr zzasrVar = this.zzr;
        return zzasrVar == null ? zzasr.zzf() : zzasrVar;
    }

    public final boolean zzs() {
        return (this.zzb & 16) != 0;
    }

    public final zzahe zzt() {
        zzahe zzaheVar = this.zzs;
        return zzaheVar == null ? zzahe.zze() : zzaheVar;
    }

    public final double zzu() {
        return this.zzt;
    }

    public final String zzv() {
        return this.zzu;
    }

    public final String zzw() {
        return this.zzv;
    }

    public final List zzx() {
        return this.zzw;
    }

    public final boolean zzy() {
        return (this.zzb & 32) != 0;
    }

    public final zzaly zzz() {
        zzaly zzalyVar = this.zzx;
        return zzalyVar == null ? zzaly.zzf() : zzalyVar;
    }
}
