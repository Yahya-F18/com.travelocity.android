package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.C1737a;
import androidx.collection.C1738a0;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgr;
import com.google.android.gms.measurement.internal.zzjj;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzhm extends zzot implements zzak {
    final C1738a0<String, com.google.android.gms.internal.measurement.zzb> zza;
    private final Map<String, Map<String, String>> zzb;
    private final Map<String, Set<String>> zzc;
    private final Map<String, Map<String, Boolean>> zzd;
    private final Map<String, Map<String, Boolean>> zze;
    private final Map<String, zzgc.zzd> zzf;
    private final Map<String, Map<String, Integer>> zzh;
    private final com.google.android.gms.internal.measurement.zzv zzi;
    private final Map<String, String> zzj;
    private final Map<String, String> zzk;
    private final Map<String, String> zzl;

    public zzhm(zzou zzouVar) {
        super(zzouVar);
        this.zzb = new C1737a();
        this.zzc = new C1737a();
        this.zzd = new C1737a();
        this.zze = new C1737a();
        this.zzf = new C1737a();
        this.zzj = new C1737a();
        this.zzk = new C1737a();
        this.zzl = new C1737a();
        this.zzh = new C1737a();
        this.zza = new zzhs(this, 20);
        this.zzi = new zzhr(this);
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    /* renamed from: h_ */
    public final /* bridge */ /* synthetic */ zzpj mo49785h_() {
        return super.mo49785h_();
    }

    public final long zza(String str) throws Throwable {
        String strZza = zza(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strZza)) {
            return 0L;
        }
        try {
            return Long.parseLong(strZza);
        } catch (NumberFormatException e14) {
            this.zzj().zzr().zza("Unable to parse timezone offset. appId", zzgo.zza(str), e14);
            return 0L;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzot
    public final boolean zzc() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzaf zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzai zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzbf zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzx zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzar zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzgl zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzhm zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zznp zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzok
    public final /* bridge */ /* synthetic */ zzos zzp() {
        return super.zzp();
    }

    public final boolean zzq(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && this.zzc.get(str).contains("enhanced_user_id");
    }

    public final boolean zzr(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && this.zzc.get(str).contains("google_signals");
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    private final void zzu(String str) throws Throwable {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        if (this.zzf.get(str) == null) {
            zzat zzatVarZze = zzh().zze(str);
            if (zzatVarZze != null) {
                zzgc.zzd.zza zzaVarZzch = zza(str, zzatVarZze.zza).zzch();
                zza(str, zzaVarZzch);
                this.zzb.put(str, zza((zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj())));
                this.zzf.put(str, (zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj()));
                zza(str, (zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj()));
                this.zzj.put(str, zzaVarZzch.zzc());
                this.zzk.put(str, zzatVarZze.zzb);
                this.zzl.put(str, zzatVarZze.zzc);
                return;
            }
            this.zzb.put(str, null);
            this.zzd.put(str, null);
            this.zzc.put(str, null);
            this.zze.put(str, null);
            this.zzf.put(str, null);
            this.zzj.put(str, null);
            this.zzk.put(str, null);
            this.zzl.put(str, null);
            this.zzh.put(str, null);
        }
    }

    public final int zzb(String str, String str2) throws Throwable {
        Integer num;
        zzv();
        zzu(str);
        Map<String, Integer> map = this.zzh.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final zzgc.zzd zzc(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        zzu(str);
        return this.zzf.get(str);
    }

    public final String zzd(String str) {
        zzv();
        return this.zzl.get(str);
    }

    public final String zze(String str) {
        zzv();
        return this.zzk.get(str);
    }

    public final String zzf(String str) {
        zzv();
        zzu(str);
        return this.zzj.get(str);
    }

    public final Set<String> zzg(String str) {
        zzv();
        zzu(str);
        return this.zzc.get(str);
    }

    public final SortedSet<String> zzh(String str) {
        zzv();
        zzu(str);
        TreeSet treeSet = new TreeSet();
        zzgc.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb != null) {
            Iterator<zzgc.zza.zzf> it = zzaVarZzb.zzc().iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().zzb());
            }
        }
        return treeSet;
    }

    public final void zzi(String str) {
        zzv();
        this.zzk.put(str, null);
    }

    public final void zzj(String str) {
        zzv();
        this.zzf.remove(str);
    }

    public final boolean zzk(String str) {
        zzgc.zzd zzdVar;
        return (TextUtils.isEmpty(str) || (zzdVar = this.zzf.get(str)) == null || zzdVar.zza() == 0) ? false : true;
    }

    public final boolean zzl(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    public final boolean zzm(String str) {
        zzv();
        zzu(str);
        zzgc.zza zzaVarZzb = zzb(str);
        return zzaVarZzb == null || !zzaVarZzb.zzh() || zzaVarZzb.zzg();
    }

    public final boolean zzn(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_public"));
    }

    public final boolean zzo(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && this.zzc.get(str).contains(Constants.FIREBASE_APPINSTANCE_COOKIE);
    }

    public final boolean zzp(String str) throws Throwable {
        zzv();
        zzu(str);
        if (this.zzc.get(str) != null) {
            return this.zzc.get(str).contains("device_model") || this.zzc.get(str).contains("device_info");
        }
        return false;
    }

    public final boolean zzs(String str) throws Throwable {
        zzv();
        zzu(str);
        if (this.zzc.get(str) != null) {
            return this.zzc.get(str).contains("os_version") || this.zzc.get(str).contains("device_info");
        }
        return false;
    }

    public final boolean zzt(String str) throws Throwable {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && this.zzc.get(str).contains("user_id");
    }

    public final boolean zzd(String str, String str2) throws Throwable {
        Boolean bool;
        zzv();
        zzu(str);
        if (zzl(str) && zzpn.zzf(str2)) {
            return true;
        }
        if (zzn(str) && zzpn.zzg(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zzd.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    public final boolean zzc(String str, zzjj.zza zzaVar) throws Throwable {
        zzv();
        zzu(str);
        zzgc.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb == null) {
            return false;
        }
        Iterator<zzgc.zza.zzb> it = zzaVarZzb.zzd().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzgc.zza.zzb next = it.next();
            if (zzaVar == zza(next.zzc())) {
                if (next.zzb() == zzgc.zza.zzd.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ com.google.android.gms.internal.measurement.zzb zza(zzhm zzhmVar, String str) throws Throwable {
        zzhmVar.zzam();
        Preconditions.checkNotEmpty(str);
        if (!zzhmVar.zzk(str)) {
            return null;
        }
        if (zzhmVar.zzf.containsKey(str) && zzhmVar.zzf.get(str) != null) {
            zzhmVar.zza(str, zzhmVar.zzf.get(str));
        } else {
            zzhmVar.zzu(str);
        }
        return zzhmVar.zza.snapshot().get(str);
    }

    public final zzjj.zza zzb(String str, zzjj.zza zzaVar) {
        zzv();
        zzu(str);
        zzgc.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb == null) {
            return null;
        }
        for (zzgc.zza.zzc zzcVar : zzaVarZzb.zze()) {
            if (zzaVar == zza(zzcVar.zzc())) {
                return zza(zzcVar.zzb());
            }
        }
        return null;
    }

    public final boolean zzc(String str, String str2) throws Throwable {
        Boolean bool;
        zzv();
        zzu(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zze.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final zzgc.zza zzb(String str) throws Throwable {
        zzv();
        zzu(str);
        zzgc.zzd zzdVarZzc = zzc(str);
        if (zzdVarZzc == null || !zzdVarZzc.zzo()) {
            return null;
        }
        return zzdVarZzc.zzd();
    }

    public static /* synthetic */ com.google.android.gms.internal.measurement.zzal zza(zzhm zzhmVar) {
        return new com.google.android.gms.internal.measurement.zzr(zzhmVar.zzi);
    }

    public final zzjm zza(String str, zzjj.zza zzaVar) {
        zzv();
        zzu(str);
        zzgc.zza zzaVarZzb = zzb(str);
        if (zzaVarZzb == null) {
            return zzjm.UNINITIALIZED;
        }
        for (zzgc.zza.zzb zzbVar : zzaVarZzb.zzf()) {
            if (zza(zzbVar.zzc()) == zzaVar) {
                int i14 = zzht.zzc[zzbVar.zzb().ordinal()];
                if (i14 == 1) {
                    return zzjm.DENIED;
                }
                if (i14 != 2) {
                    return zzjm.UNINITIALIZED;
                }
                return zzjm.GRANTED;
            }
        }
        return zzjm.UNINITIALIZED;
    }

    private static zzjj.zza zza(zzgc.zza.zze zzeVar) {
        int i14 = zzht.zzb[zzeVar.ordinal()];
        if (i14 == 1) {
            return zzjj.zza.AD_STORAGE;
        }
        if (i14 == 2) {
            return zzjj.zza.ANALYTICS_STORAGE;
        }
        if (i14 == 3) {
            return zzjj.zza.AD_USER_DATA;
        }
        if (i14 != 4) {
            return null;
        }
        return zzjj.zza.AD_PERSONALIZATION;
    }

    private final zzgc.zzd zza(String str, byte[] bArr) throws IllegalStateException {
        if (bArr == null) {
            return zzgc.zzd.zzg();
        }
        try {
            zzgc.zzd zzdVar = (zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) ((zzgc.zzd.zza) zzpj.zza(zzgc.zzd.zze(), bArr)).zzaj());
            zzj().zzq().zza("Parsed config. version, gmp_app_id", zzdVar.zzr() ? Long.valueOf(zzdVar.zzc()) : null, zzdVar.zzp() ? zzdVar.zzi() : null);
            return zzdVar;
        } catch (com.google.android.gms.internal.measurement.zzkp e14) {
            zzj().zzr().zza("Unable to merge remote config. appId", zzgo.zza(str), e14);
            return zzgc.zzd.zzg();
        } catch (RuntimeException e15) {
            zzj().zzr().zza("Unable to merge remote config. appId", zzgo.zza(str), e15);
            return zzgc.zzd.zzg();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzak
    public final String zza(String str, String str2) throws Throwable {
        zzv();
        zzu(str);
        Map<String, String> map = this.zzb.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    private static Map<String, String> zza(zzgc.zzd zzdVar) {
        C1737a c1737a = new C1737a();
        if (zzdVar != null) {
            for (zzgc.zzh zzhVar : zzdVar.zzn()) {
                c1737a.put(zzhVar.zzb(), zzhVar.zzc());
            }
        }
        return c1737a;
    }

    private final void zza(String str, zzgc.zzd.zza zzaVar) throws IllegalStateException {
        HashSet hashSet = new HashSet();
        C1737a c1737a = new C1737a();
        C1737a c1737a2 = new C1737a();
        C1737a c1737a3 = new C1737a();
        if (zzaVar != null) {
            Iterator<zzgc.zzb> it = zzaVar.zze().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().zzb());
            }
            for (int i14 = 0; i14 < zzaVar.zza(); i14++) {
                zzgc.zzc.zza zzaVarZzch = zzaVar.zza(i14).zzch();
                if (zzaVarZzch.zzb().isEmpty()) {
                    zzj().zzr().zza("EventConfig contained null event name");
                } else {
                    String strZzb = zzaVarZzch.zzb();
                    String strZzb2 = zzjp.zzb(zzaVarZzch.zzb());
                    if (!TextUtils.isEmpty(strZzb2)) {
                        zzaVarZzch = zzaVarZzch.zza(strZzb2);
                        zzaVar.zza(i14, zzaVarZzch);
                    }
                    if (zzaVarZzch.zze() && zzaVarZzch.zzc()) {
                        c1737a.put(strZzb, Boolean.TRUE);
                    }
                    if (zzaVarZzch.zzf() && zzaVarZzch.zzd()) {
                        c1737a2.put(zzaVarZzch.zzb(), Boolean.TRUE);
                    }
                    if (zzaVarZzch.zzg()) {
                        if (zzaVarZzch.zza() >= 2 && zzaVarZzch.zza() <= 65535) {
                            c1737a3.put(zzaVarZzch.zzb(), Integer.valueOf(zzaVarZzch.zza()));
                        } else {
                            zzj().zzr().zza("Invalid sampling rate. Event name, sample rate", zzaVarZzch.zzb(), Integer.valueOf(zzaVarZzch.zza()));
                        }
                    }
                }
            }
        }
        this.zzc.put(str, hashSet);
        this.zzd.put(str, c1737a);
        this.zze.put(str, c1737a2);
        this.zzh.put(str, c1737a3);
    }

    private final void zza(final String str, zzgc.zzd zzdVar) throws IllegalStateException {
        if (zzdVar.zza() == 0) {
            this.zza.remove(str);
            return;
        }
        zzj().zzq().zza("EES programs found", Integer.valueOf(zzdVar.zza()));
        zzgr.zzc zzcVar = zzdVar.zzm().get(0);
        try {
            com.google.android.gms.internal.measurement.zzb zzbVar = new com.google.android.gms.internal.measurement.zzb();
            zzbVar.zza("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.zzho
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.zzm("internal.remoteConfig", new zzhu(this.zza, str));
                }
            });
            zzbVar.zza("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhn
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final zzhm zzhmVar = this.zza;
                    final String str2 = str;
                    return new com.google.android.gms.internal.measurement.zzx("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhp
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            zzhm zzhmVar2 = zzhmVar;
                            String str3 = str2;
                            zzh zzhVarZzd = zzhmVar2.zzh().zzd(str3);
                            HashMap map = new HashMap();
                            map.put(C20314k.a.f69530b, "android");
                            map.put("package_name", str3);
                            map.put("gmp_version", 114010L);
                            if (zzhVarZzd != null) {
                                String strZzaf = zzhVarZzd.zzaf();
                                if (strZzaf != null) {
                                    map.put(C20314k.a.f69545q, strZzaf);
                                }
                                map.put("app_version_int", Long.valueOf(zzhVarZzd.zze()));
                                map.put("dynamite_version", Long.valueOf(zzhVarZzd.zzo()));
                            }
                            return map;
                        }
                    });
                }
            });
            zzbVar.zza("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return zzhm.zza(this.zza);
                }
            });
            zzbVar.zza(zzcVar);
            this.zza.put(str, zzbVar);
            zzj().zzq().zza("EES program loaded for appId, activities", str, Integer.valueOf(zzcVar.zza().zza()));
            Iterator<zzgr.zzb> it = zzcVar.zza().zzd().iterator();
            while (it.hasNext()) {
                zzj().zzq().zza("EES program activity", it.next().zzb());
            }
        } catch (com.google.android.gms.internal.measurement.zzc unused) {
            zzj().zzg().zza("Failed to load EES program. appId", str);
        }
    }

    public final boolean zza(String str, byte[] bArr, String str2, String str3) throws IllegalStateException {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        zzgc.zzd.zza zzaVarZzch = zza(str, bArr).zzch();
        if (zzaVarZzch == null) {
            return false;
        }
        zza(str, zzaVarZzch);
        zza(str, (zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj()));
        this.zzf.put(str, (zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj()));
        this.zzj.put(str, zzaVarZzch.zzc());
        this.zzk.put(str, str2);
        this.zzl.put(str, str3);
        this.zzb.put(str, zza((zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj())));
        zzh().zza(str, new ArrayList(zzaVarZzch.zzd()));
        try {
            zzaVarZzch.zzb();
            bArr = ((zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj())).zzce();
        } catch (RuntimeException e14) {
            zzj().zzr().zza("Unable to serialize reduced-size config. Storing full config instead. appId", zzgo.zza(str), e14);
        }
        zzar zzarVarZzh = zzh();
        Preconditions.checkNotEmpty(str);
        zzarVarZzh.zzv();
        zzarVarZzh.zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (zzarVarZzh.m49783f_().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                zzarVarZzh.zzj().zzg().zza("Failed to update remote config (got 0). appId", zzgo.zza(str));
            }
        } catch (SQLiteException e15) {
            zzarVarZzh.zzj().zzg().zza("Error storing remote config. appId", zzgo.zza(str), e15);
        }
        this.zzf.put(str, (zzgc.zzd) ((com.google.android.gms.internal.measurement.zzkg) zzaVarZzch.zzaj()));
        return true;
    }
}
