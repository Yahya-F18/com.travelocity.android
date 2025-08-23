package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzh {
    private final zzic zza;
    private Long zzaa;
    private Long zzab;
    private long zzac;
    private String zzad;
    private int zzae;
    private int zzaf;
    private long zzag;
    private String zzah;
    private byte[] zzai;
    private int zzaj;
    private long zzak;
    private long zzal;
    private long zzam;
    private long zzan;
    private long zzao;
    private long zzap;
    private String zzaq;
    private boolean zzar;
    private long zzas;
    private long zzat;
    private final String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private String zzj;
    private long zzk;
    private String zzl;
    private long zzm;
    private long zzn;
    private boolean zzo;
    private boolean zzp;
    private String zzq;
    private Boolean zzr;
    private long zzs;
    private List<String> zzt;
    private String zzu;
    private boolean zzv;
    private long zzw;
    private long zzx;
    private int zzy;
    private boolean zzz;

    public zzh(zzic zzicVar, String str) {
        Preconditions.checkNotNull(zzicVar);
        Preconditions.checkNotEmpty(str);
        this.zza = zzicVar;
        this.zzb = str;
        zzicVar.zzl().zzv();
    }

    public final int zza() {
        this.zza.zzl().zzv();
        return this.zzy;
    }

    public final String zzaa() {
        this.zza.zzl().zzv();
        return this.zzq;
    }

    public final String zzab() {
        this.zza.zzl().zzv();
        String str = this.zzaq;
        zzg((String) null);
        return str;
    }

    public final String zzac() {
        this.zza.zzl().zzv();
        return this.zzb;
    }

    public final String zzad() {
        this.zza.zzl().zzv();
        return this.zzc;
    }

    public final String zzae() {
        this.zza.zzl().zzv();
        return this.zzl;
    }

    public final String zzaf() {
        this.zza.zzl().zzv();
        return this.zzj;
    }

    public final String zzag() {
        this.zza.zzl().zzv();
        return this.zzf;
    }

    public final String zzah() {
        this.zza.zzl().zzv();
        return this.zzd;
    }

    public final String zzai() {
        this.zza.zzl().zzv();
        return this.zzaq;
    }

    public final String zzaj() {
        this.zza.zzl().zzv();
        return this.zze;
    }

    public final String zzak() {
        this.zza.zzl().zzv();
        return this.zzah;
    }

    public final String zzal() {
        this.zza.zzl().zzv();
        return this.zzu;
    }

    public final String zzam() {
        this.zza.zzl().zzv();
        return this.zzad;
    }

    public final List<String> zzan() {
        this.zza.zzl().zzv();
        return this.zzt;
    }

    public final void zzao() {
        this.zza.zzl().zzv();
        this.zzar = false;
    }

    public final void zzap() throws IllegalStateException {
        this.zza.zzl().zzv();
        long j14 = this.zzg + 1;
        if (j14 > 2147483647L) {
            this.zza.zzj().zzr().zza("Bundle index overflow. appId", zzgo.zza(this.zzb));
            j14 = 0;
        }
        this.zzar = true;
        this.zzg = j14;
    }

    public final boolean zzaq() {
        this.zza.zzl().zzv();
        return this.zzp;
    }

    public final boolean zzar() {
        this.zza.zzl().zzv();
        return this.zzo;
    }

    public final boolean zzas() {
        this.zza.zzl().zzv();
        return this.zzar;
    }

    public final boolean zzat() {
        this.zza.zzl().zzv();
        return this.zzv;
    }

    public final boolean zzau() {
        this.zza.zzl().zzv();
        return this.zzz;
    }

    public final byte[] zzav() {
        this.zza.zzl().zzv();
        return this.zzai;
    }

    public final int zzb() {
        this.zza.zzl().zzv();
        return this.zzaj;
    }

    public final int zzc() {
        this.zza.zzl().zzv();
        return this.zzaf;
    }

    public final int zzd() {
        this.zza.zzl().zzv();
        return this.zzae;
    }

    public final long zze() {
        this.zza.zzl().zzv();
        return this.zzk;
    }

    public final long zzf() {
        this.zza.zzl().zzv();
        return this.zzac;
    }

    public final long zzg() {
        this.zza.zzl().zzv();
        return this.zzas;
    }

    public final long zzh() {
        this.zza.zzl().zzv();
        return this.zzan;
    }

    public final long zzi() {
        this.zza.zzl().zzv();
        return this.zzao;
    }

    public final long zzj() {
        this.zza.zzl().zzv();
        return this.zzam;
    }

    public final long zzk() {
        this.zza.zzl().zzv();
        return this.zzal;
    }

    public final long zzl() {
        this.zza.zzl().zzv();
        return this.zzap;
    }

    public final long zzm() {
        this.zza.zzl().zzv();
        return this.zzak;
    }

    public final long zzn() {
        this.zza.zzl().zzv();
        return this.zzn;
    }

    public final long zzo() {
        this.zza.zzl().zzv();
        return this.zzs;
    }

    public final long zzp() {
        this.zza.zzl().zzv();
        return this.zzat;
    }

    public final long zzq() {
        this.zza.zzl().zzv();
        return this.zzm;
    }

    public final long zzr() {
        this.zza.zzl().zzv();
        return this.zzag;
    }

    public final long zzs() {
        this.zza.zzl().zzv();
        return this.zzi;
    }

    public final long zzt() {
        this.zza.zzl().zzv();
        return this.zzg;
    }

    public final long zzu() {
        this.zza.zzl().zzv();
        return this.zzh;
    }

    public final long zzv() {
        this.zza.zzl().zzv();
        return this.zzx;
    }

    public final long zzw() {
        this.zza.zzl().zzv();
        return this.zzw;
    }

    public final Boolean zzx() {
        this.zza.zzl().zzv();
        return this.zzr;
    }

    public final Long zzy() {
        this.zza.zzl().zzv();
        return this.zzaa;
    }

    public final Long zzz() {
        this.zza.zzl().zzv();
        return this.zzab;
    }

    public final void zza(long j14) throws IllegalStateException {
        this.zza.zzl().zzv();
        long j15 = this.zzg + j14;
        if (j15 > 2147483647L) {
            this.zza.zzj().zzr().zza("Bundle index overflow. appId", zzgo.zza(this.zzb));
            j15 = j14 - 1;
        }
        long j16 = this.zzag + 1;
        if (j16 > 2147483647L) {
            this.zza.zzj().zzr().zza("Delivery index overflow. appId", zzgo.zza(this.zzb));
            j16 = 0;
        }
        this.zzar = true;
        this.zzg = j15;
        this.zzag = j16;
    }

    public final void zzb(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzc, str);
        this.zzc = str;
    }

    public final void zzc(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzl, str);
        this.zzl = str;
    }

    public final void zzd(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzj, str);
        this.zzj = str;
    }

    public final void zze(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzan != j14;
        this.zzan = j14;
    }

    public final void zzf(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzao != j14;
        this.zzao = j14;
    }

    public final void zzg(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzam != j14;
        this.zzam = j14;
    }

    public final void zzh(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzal != j14;
        this.zzal = j14;
    }

    public final void zzi(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzap != j14;
        this.zzap = j14;
    }

    public final void zzj(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzak != j14;
        this.zzak = j14;
    }

    public final void zzk(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzn != j14;
        this.zzn = j14;
    }

    public final void zzl(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzs != j14;
        this.zzs = j14;
    }

    public final void zzm(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzat != j14;
        this.zzat = j14;
    }

    public final void zzn(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzm != j14;
        this.zzm = j14;
    }

    public final void zzo(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzag != j14;
        this.zzag = j14;
    }

    public final void zzp(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzi != j14;
        this.zzi = j14;
    }

    public final void zzq(long j14) {
        Preconditions.checkArgument(j14 >= 0);
        this.zza.zzl().zzv();
        this.zzar |= this.zzg != j14;
        this.zzg = j14;
    }

    public final void zzr(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzh != j14;
        this.zzh = j14;
    }

    public final void zzs(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzx != j14;
        this.zzx = j14;
    }

    public final void zzt(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzw != j14;
        this.zzw = j14;
    }

    public final void zzb(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzk != j14;
        this.zzk = j14;
    }

    public final void zzc(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzac != j14;
        this.zzac = j14;
    }

    public final void zzd(long j14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzas != j14;
        this.zzas = j14;
    }

    public final void zze(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzf, str);
        this.zzf = str;
    }

    public final void zzf(String str) {
        this.zza.zzl().zzv();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.zzar |= !Objects.equals(this.zzd, str);
        this.zzd = str;
    }

    public final void zzg(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzaq, str);
        this.zzaq = str;
    }

    public final void zzh(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zze, str);
        this.zze = str;
    }

    public final void zzi(String str) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzah != str;
        this.zzah = str;
    }

    public final void zzj(String str) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzu, str);
        this.zzu = str;
    }

    public final void zzk(String str) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzad != str;
        this.zzad = str;
    }

    public final void zzb(int i14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzaj != i14;
        this.zzaj = i14;
    }

    public final void zzc(int i14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzaf != i14;
        this.zzaf = i14;
    }

    public final void zzd(int i14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzae != i14;
        this.zzae = i14;
    }

    public final void zza(byte[] bArr) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzai != bArr;
        this.zzai = bArr;
    }

    public final void zzb(boolean z14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzo != z14;
        this.zzo = z14;
    }

    public final void zzc(boolean z14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzv != z14;
        this.zzv = z14;
    }

    public final void zzd(boolean z14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzz != z14;
        this.zzz = z14;
    }

    public final void zza(String str) {
        this.zza.zzl().zzv();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.zzar |= !Objects.equals(this.zzq, str);
        this.zzq = str;
    }

    public final void zzb(Long l14) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzab, l14);
        this.zzab = l14;
    }

    public final void zza(int i14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzy != i14;
        this.zzy = i14;
    }

    public final void zza(boolean z14) {
        this.zza.zzl().zzv();
        this.zzar |= this.zzp != z14;
        this.zzp = z14;
    }

    public final void zza(Boolean bool) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzr, bool);
        this.zzr = bool;
    }

    public final void zza(List<String> list) {
        this.zza.zzl().zzv();
        if (Objects.equals(this.zzt, list)) {
            return;
        }
        this.zzar = true;
        this.zzt = list != null ? new ArrayList(list) : null;
    }

    public final void zza(Long l14) {
        this.zza.zzl().zzv();
        this.zzar |= !Objects.equals(this.zzaa, l14);
        this.zzaa = l14;
    }
}
