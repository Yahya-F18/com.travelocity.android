package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.shared.CarResultsActivityKt;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjj;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzha extends zzji {
    static final Pair<String, Long> zza = new Pair<>("", 0L);
    private long zzaa;
    public zzhe zzb;
    public final zzhf zzc;
    public final zzhf zzd;
    public final zzhh zze;
    public final zzhf zzf;
    public final zzhd zzg;
    public final zzhh zzh;
    public final zzhc zzi;
    public final zzhd zzj;
    public final zzhf zzk;
    public final zzhf zzl;
    public boolean zzm;
    public zzhd zzn;
    public zzhd zzo;
    public zzhf zzp;
    public final zzhh zzq;
    public final zzhh zzr;
    public final zzhf zzs;
    public final zzhc zzt;
    private SharedPreferences zzv;
    private Object zzw;
    private SharedPreferences zzx;
    private String zzy;
    private boolean zzz;

    public zzha(zzic zzicVar) {
        super(zzicVar);
        this.zzw = new Object();
        this.zzf = new zzhf(this, "session_timeout", CarResultsActivityKt.INACTIVITY_TIME_MILLISECONDS);
        this.zzg = new zzhd(this, "start_new_session", true);
        this.zzk = new zzhf(this, "last_pause_time", 0L);
        this.zzl = new zzhf(this, "session_id", 0L);
        this.zzh = new zzhh(this, "non_personalized_ads", null);
        this.zzi = new zzhc(this, "last_received_uri_timestamps_by_source", null);
        this.zzj = new zzhd(this, "allow_remote_dynamite", false);
        this.zzc = new zzhf(this, "first_open_time", 0L);
        this.zzd = new zzhf(this, "app_install_time", 0L);
        this.zze = new zzhh(this, Constants.FIREBASE_APPINSTANCE_COOKIE, null);
        this.zzn = new zzhd(this, "app_backgrounded", false);
        this.zzo = new zzhd(this, "deep_link_retrieval_complete", false);
        this.zzp = new zzhf(this, "deep_link_retrieval_attempts", 0L);
        this.zzq = new zzhh(this, "firebase_feature_rollouts", null);
        this.zzr = new zzhh(this, "deferred_attribution_cache", null);
        this.zzs = new zzhf(this, "deferred_attribution_cache_timestamp", 0L);
        this.zzt = new zzhc(this, "default_event_parameters", null);
    }

    public final Pair<String, Boolean> zza(String str) {
        zzv();
        if (!zzp().zza(zzjj.zza.AD_STORAGE)) {
            return new Pair<>("", Boolean.FALSE);
        }
        long jElapsedRealtime = zzb().elapsedRealtime();
        if (this.zzy != null && jElapsedRealtime < this.zzaa) {
            return new Pair<>(this.zzy, Boolean.valueOf(this.zzz));
        }
        this.zzaa = jElapsedRealtime + zze().zzd(str);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(zza());
            this.zzy = "";
            String id4 = advertisingIdInfo.getId();
            if (id4 != null) {
                this.zzy = id4;
            }
            this.zzz = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e14) {
            zzj().zzc().zza("Unable to get advertising id", e14);
            this.zzy = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(this.zzy, Boolean.valueOf(this.zzz));
    }

    public final void zzaa() {
        zzv();
        Boolean boolZzw = zzw();
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.clear();
        editorEdit.apply();
        if (boolZzw != null) {
            zza(boolZzw);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzji
    public final void zzab() {
        SharedPreferences sharedPreferences = zza().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzv = sharedPreferences;
        boolean z14 = sharedPreferences.getBoolean("has_been_opened", false);
        this.zzm = z14;
        if (!z14) {
            SharedPreferences.Editor editorEdit = this.zzv.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.zzb = new zzhe(this, "health_monitor", Math.max(0L, zzbn.zzc.zza(null).longValue()));
    }

    public final boolean zzac() {
        SharedPreferences sharedPreferences = this.zzv;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    public final void zzb(String str) {
        zzv();
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putString("admob_app_id", str);
        editorEdit.apply();
    }

    public final SharedPreferences zzc() {
        zzv();
        zzad();
        if (this.zzx == null) {
            synchronized (this.zzw) {
                try {
                    if (this.zzx == null) {
                        String str = zza().getPackageName() + "_preferences";
                        zzj().zzq().zza("Default prefs file", str);
                        this.zzx = zza().getSharedPreferences(str, 0);
                    }
                } finally {
                }
            }
        }
        return this.zzx;
    }

    public final SharedPreferences zzg() {
        zzv();
        zzad();
        Preconditions.checkNotNull(this.zzv);
        return this.zzv;
    }

    @Override // com.google.android.gms.measurement.internal.zzji
    public final boolean zzh() {
        return true;
    }

    public final SparseArray<Long> zzm() throws IllegalStateException {
        Bundle bundleZza = this.zzi.zza();
        if (bundleZza == null) {
            return new SparseArray<>();
        }
        int[] intArray = bundleZza.getIntArray("uriSources");
        long[] longArray = bundleZza.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray<>();
        }
        if (intArray.length != longArray.length) {
            zzj().zzg().zza("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray<>();
        }
        SparseArray<Long> sparseArray = new SparseArray<>();
        for (int i14 = 0; i14 < intArray.length; i14++) {
            sparseArray.put(intArray[i14], Long.valueOf(longArray[i14]));
        }
        return sparseArray;
    }

    public final zzbd zzo() {
        zzv();
        return zzbd.zza(zzg().getString("dma_consent_settings", null));
    }

    public final zzjj zzp() {
        zzv();
        return zzjj.zza(zzg().getString("consent_settings", "G1"), zzg().getInt("consent_source", 100));
    }

    public final Boolean zzq() {
        zzv();
        if (zzg().contains("use_service")) {
            return Boolean.valueOf(zzg().getBoolean("use_service", false));
        }
        return null;
    }

    public final Boolean zzr() {
        zzv();
        if (zzg().contains("measurement_enabled_from_api")) {
            return Boolean.valueOf(zzg().getBoolean("measurement_enabled_from_api", true));
        }
        return null;
    }

    public final Boolean zzw() {
        zzv();
        if (zzg().contains("measurement_enabled")) {
            return Boolean.valueOf(zzg().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    public final String zzx() {
        zzv();
        String string = zzg().getString("previous_os_version", null);
        zzf().zzad();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor editorEdit = zzg().edit();
            editorEdit.putString("previous_os_version", str);
            editorEdit.apply();
        }
        return string;
    }

    public final String zzy() {
        zzv();
        return zzg().getString("admob_app_id", null);
    }

    public final String zzz() {
        zzv();
        return zzg().getString("gmp_app_id", null);
    }

    public final void zzb(Boolean bool) {
        zzv();
        SharedPreferences.Editor editorEdit = zzg().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled_from_api");
        }
        editorEdit.apply();
    }

    public final void zzb(boolean z14) {
        zzv();
        zzj().zzq().zza("App measurement setting deferred collection", Boolean.valueOf(z14));
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z14);
        editorEdit.apply();
    }

    public final void zzc(String str) {
        zzv();
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putString("gmp_app_id", str);
        editorEdit.apply();
    }

    public final void zza(Boolean bool) {
        zzv();
        SharedPreferences.Editor editorEdit = zzg().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    public final void zza(boolean z14) {
        zzv();
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putBoolean("use_service", z14);
        editorEdit.apply();
    }

    public final boolean zza(long j14) {
        return j14 - this.zzf.zza() > this.zzk.zza();
    }

    public final boolean zza(zzbd zzbdVar) {
        zzv();
        if (!zzjj.zza(zzbdVar.zza(), zzo().zza())) {
            return false;
        }
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putString("dma_consent_settings", zzbdVar.zzf());
        editorEdit.apply();
        return true;
    }

    public final boolean zza(zzjj zzjjVar) {
        zzv();
        int iZza = zzjjVar.zza();
        if (!zza(iZza)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putString("consent_settings", zzjjVar.zzf());
        editorEdit.putInt("consent_source", iZza);
        editorEdit.apply();
        return true;
    }

    public final boolean zza(int i14) {
        return zzjj.zza(i14, zzg().getInt("consent_source", 100));
    }

    public final boolean zza(zzoe zzoeVar) {
        zzv();
        String string = zzg().getString("stored_tcf_param", "");
        String strZzc = zzoeVar.zzc();
        if (strZzc.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = zzg().edit();
        editorEdit.putString("stored_tcf_param", strZzc);
        editorEdit.apply();
        return true;
    }
}
