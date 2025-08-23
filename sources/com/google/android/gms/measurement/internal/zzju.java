package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.C1737a;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.util.concurrent.C19202j;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.qualtrics.digital.QualtricsSurveyExpression;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import kotlin.Unit;
import p530q7.AbstractC62077a;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzju extends zzf {
    final zzu zza;
    private zzlk zzb;
    private zzjq zzc;
    private final Set<zzjt> zzd;
    private boolean zze;
    private final AtomicReference<String> zzf;
    private final Object zzg;
    private boolean zzh;
    private int zzi;
    private zzbb zzj;
    private zzbb zzk;
    private PriorityQueue<zzog> zzl;
    private boolean zzm;
    private zzjj zzn;
    private final AtomicLong zzo;
    private long zzp;
    private boolean zzq;
    private zzbb zzr;
    private SharedPreferences.OnSharedPreferenceChangeListener zzs;
    private zzbb zzt;
    private final zzpp zzv;

    public zzju(zzic zzicVar) {
        super(zzicVar);
        this.zzd = new CopyOnWriteArraySet();
        this.zzg = new Object();
        this.zzh = false;
        this.zzi = 1;
        this.zzq = true;
        this.zzv = new zzld(this);
        this.zzf = new AtomicReference<>();
        this.zzn = zzjj.zza;
        this.zzp = -1L;
        this.zzo = new AtomicLong(0L);
        this.zza = new zzu(zzicVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzay() throws IllegalStateException {
        zzju zzjuVar;
        zzv();
        String strZza = zzk().zzh.zza();
        if (strZza == null) {
            zzjuVar = this;
        } else if ("unset".equals(strZza)) {
            zzjuVar = this;
            zzjuVar.zza("app", "_npa", (Object) null, zzb().currentTimeMillis());
        } else {
            zzjuVar = this;
            zzjuVar.zza("app", "_npa", Long.valueOf(InterfaceC20301b.a.f69438p.equals(strZza) ? 1L : 0L), zzjuVar.zzb().currentTimeMillis());
        }
        if (!zzjuVar.zzu.zzae() || !zzjuVar.zzq) {
            zzjuVar.zzj().zzc().zza("Updating Scion state (FE)");
            zzjuVar.zzq().zzak();
        } else {
            zzjuVar.zzj().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
            zzjuVar.zzap();
            zzjuVar.zzr().zza.zza();
            zzjuVar.zzl().zzb(new zzkp(zzjuVar));
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    public final boolean zzab() {
        return false;
    }

    public final zzap zzac() {
        zzv();
        return zzq().zzac();
    }

    public final zzll zzad() {
        return this.zzb;
    }

    public final Boolean zzae() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) zzl().zza(atomicReference, 15000L, "boolean test flag value", new zzkg(this, atomicReference));
    }

    public final Double zzaf() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzl().zza(atomicReference, 15000L, "double test flag value", new zzle(this, atomicReference));
    }

    public final Integer zzag() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzl().zza(atomicReference, 15000L, "int test flag value", new zzlf(this, atomicReference));
    }

    public final Long zzah() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzl().zza(atomicReference, 15000L, "long test flag value", new zzlc(this, atomicReference));
    }

    public final String zzai() {
        return this.zzf.get();
    }

    public final String zzaj() {
        zzlw zzlwVarZzac = this.zzu.zzs().zzac();
        if (zzlwVarZzac != null) {
            return zzlwVarZzac.zzb;
        }
        return null;
    }

    public final String zzak() {
        zzlw zzlwVarZzac = this.zzu.zzs().zzac();
        if (zzlwVarZzac != null) {
            return zzlwVarZzac.zza;
        }
        return null;
    }

    public final String zzal() throws IllegalStateException {
        if (this.zzu.zzw() != null) {
            return this.zzu.zzw();
        }
        try {
            return new zzhw(zza(), this.zzu.zzz()).zza("google_app_id");
        } catch (IllegalStateException e14) {
            this.zzu.zzj().zzg().zza("getGoogleAppId failed with exception", e14);
            return null;
        }
    }

    public final String zzam() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzl().zza(atomicReference, 15000L, "String test flag value", new zzks(this, atomicReference));
    }

    @TargetApi(30)
    public final PriorityQueue<zzog> zzan() {
        if (this.zzl == null) {
            this.zzl = new PriorityQueue<>(Comparator.comparing(new Function() { // from class: com.google.android.gms.measurement.internal.zzjx
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(((zzog) obj).zzb);
                }
            }, new Comparator() { // from class: com.google.android.gms.measurement.internal.zzjw
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.zzl;
    }

    public final void zzao() {
        zzv();
        zzw();
        zzme zzmeVarZzq = zzq();
        zzmeVarZzq.zzv();
        zzmeVarZzq.zzw();
        if (zzmeVarZzq.zzap() && zzmeVarZzq.zzs().zzg() < 242600) {
            return;
        }
        zzq().zzae();
    }

    public final void zzap() {
        zzv();
        zzw();
        if (this.zzu.zzah()) {
            Boolean boolZze = zze().zze("google_analytics_deferred_deep_link_enabled");
            if (boolZze != null && boolZze.booleanValue()) {
                zzj().zzc().zza("Deferred Deep Link feature enabled.");
                zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzke
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        this.zza.zzat();
                    }
                });
            }
            zzq().zzaf();
            this.zzq = false;
            String strZzx = zzk().zzx();
            if (TextUtils.isEmpty(strZzx)) {
                return;
            }
            zzf().zzad();
            if (strZzx.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strZzx);
            zzc("auto", "_ou", bundle);
        }
    }

    public final void zzaq() {
        zzv();
        zzbb zzbbVar = this.zzk;
        if (zzbbVar != null) {
            zzbbVar.zza();
        }
    }

    public final void zzar() {
        if (!(zza().getApplicationContext() instanceof Application) || this.zzb == null) {
            return;
        }
        ((Application) zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zzb);
    }

    public final void zzas() throws IllegalStateException {
        if (com.google.android.gms.internal.measurement.zzoy.zza() && zze().zza(zzbn.zzcq)) {
            if (zzl().zzm()) {
                zzj().zzg().zza("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (zzaf.zza()) {
                zzj().zzg().zza("Cannot get trigger URIs from main thread");
                return;
            }
            zzw();
            zzj().zzq().zza("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            zzl().zza(atomicReference, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjy
                @Override // java.lang.Runnable
                public final void run() {
                    zzju.zza(this.zza, atomicReference);
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                zzj().zzg().zza("Timed out waiting for get trigger URIs");
            } else {
                zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkb
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        zzju.zza(this.zza, list);
                    }
                });
            }
        }
    }

    public final void zzat() throws IllegalStateException {
        zzv();
        if (zzk().zzo.zza()) {
            zzj().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jZza = zzk().zzp.zza();
        zzk().zzp.zza(1 + jZza);
        if (jZza >= 5) {
            zzj().zzr().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            zzk().zzo.zza(true);
        } else {
            if (this.zzr == null) {
                this.zzr = new zzku(this, this.zzu);
            }
            this.zzr.zza(0L);
        }
    }

    public final void zzau() {
        zzv();
        zzj().zzc().zza("Handle tcf update.");
        zzoe zzoeVarZza = zzoe.zza(zzk().zzc());
        zzj().zzq().zza("Tcf preferences read", zzoeVarZza);
        if (zzk().zza(zzoeVarZza)) {
            Bundle bundleZza = zzoeVarZza.zza();
            zzj().zzq().zza("Consent generated from Tcf", bundleZza);
            if (bundleZza != Bundle.EMPTY) {
                zza(bundleZza, -30, zzb().currentTimeMillis());
            }
            Bundle bundle = new Bundle();
            bundle.putString("_tcfd", zzoeVarZza.zzb());
            zzc("auto", "_tcf", bundle);
        }
    }

    @TargetApi(30)
    public final void zzav() throws IllegalStateException {
        zzog zzogVarPoll;
        AbstractC62077a abstractC62077aZzp;
        zzv();
        this.zzm = false;
        if (zzan().isEmpty() || this.zzh || (zzogVarPoll = zzan().poll()) == null || (abstractC62077aZzp = zzs().zzp()) == null) {
            return;
        }
        this.zzh = true;
        zzj().zzq().zza("Registering trigger URI", zzogVarPoll.zza);
        InterfaceFutureC19207o<Unit> interfaceFutureC19207oMo193462c = abstractC62077aZzp.mo193462c(Uri.parse(zzogVarPoll.zza));
        if (interfaceFutureC19207oMo193462c != null) {
            C19202j.m52270a(interfaceFutureC19207oMo193462c, new zzkk(this, zzogVarPoll), new zzkl(this));
        } else {
            this.zzh = false;
            zzan().add(zzogVarPoll);
        }
    }

    public final void zzaw() {
        zzv();
        zzj().zzc().zza("Register tcfPrefChangeListener.");
        if (this.zzs == null) {
            this.zzt = new zzkr(this, this.zzu);
            this.zzs = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.zzkh
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) throws IllegalStateException {
                    zzju.zza(this.zza, sharedPreferences, str);
                }
            };
        }
        zzk().zzc().registerOnSharedPreferenceChangeListener(this.zzs);
    }

    public final boolean zzax() {
        return this.zzm;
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

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgg zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgj zzh() {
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

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzju zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzls zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlz zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzme zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zznx zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zza zzc() {
        return super.zzc();
    }

    public final void zzd(long j14) throws IllegalStateException {
        zzl().zzb(new zzko(this, j14));
    }

    public static /* synthetic */ void zzc(zzju zzjuVar, Bundle bundle) throws IllegalStateException {
        zzjuVar.zzv();
        zzjuVar.zzw();
        Preconditions.checkNotNull(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        Preconditions.checkNotEmpty(string);
        Preconditions.checkNotEmpty(string2);
        Preconditions.checkNotNull(bundle.get("value"));
        if (!zzjuVar.zzu.zzae()) {
            zzjuVar.zzj().zzq().zza("Conditional property not set since app measurement is disabled");
            return;
        }
        zzpm zzpmVar = new zzpm(string, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP), bundle.get("value"), string2);
        try {
            zzbl zzblVarZza = zzjuVar.zzs().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS), string2, 0L, true, true);
            zzjuVar.zzq().zza(new zzag(bundle.getString("app_id"), string2, zzpmVar, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), false, bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), zzjuVar.zzs().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS), string2, 0L, true, true), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), zzblVarZza, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzjuVar.zzs().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    public static int zza(String str) {
        Preconditions.checkNotEmpty(str);
        return 25;
    }

    public static /* synthetic */ void zzb(zzju zzjuVar, Bundle bundle) throws IllegalStateException {
        zzjuVar.zzv();
        zzjuVar.zzw();
        Preconditions.checkNotNull(bundle);
        String strCheckNotEmpty = Preconditions.checkNotEmpty(bundle.getString("name"));
        if (!zzjuVar.zzu.zzae()) {
            zzjuVar.zzj().zzq().zza("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            zzjuVar.zzq().zza(new zzag(bundle.getString("app_id"), "", new zzpm(strCheckNotEmpty, 0L, null, ""), bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), bundle.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT), null, bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE), zzjuVar.zzs().zza(bundle.getString("app_id"), bundle.getString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME), bundle.getBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS), "", bundle.getLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public static /* synthetic */ int zza(zzju zzjuVar, Throwable th4) {
        String message = th4.getMessage();
        zzjuVar.zzm = false;
        if (message == null) {
            return 2;
        }
        if (!(th4 instanceof IllegalStateException) && !message.contains("garbage collected") && !th4.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th4 instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (message.contains("Background")) {
            zzjuVar.zzm = true;
        }
        return 1;
    }

    public final ArrayList<Bundle> zza(String str, String str2) throws IllegalStateException {
        if (zzl().zzm()) {
            zzj().zzg().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        if (zzaf.zza()) {
            zzj().zzg().zza("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzu.zzl().zza(atomicReference, 5000L, "get conditional user properties", new zzky(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list == null) {
            zzj().zzg().zza("Timed out waiting for get conditional user properties", null);
            return new ArrayList<>();
        }
        return zzpn.zzb((List<zzag>) list);
    }

    public static /* synthetic */ void zzb(zzju zzjuVar, int i14) {
        if (zzjuVar.zzj == null) {
            zzjuVar.zzj = new zzkn(zzjuVar, zzjuVar.zzu);
        }
        zzjuVar.zzj.zza(i14 * 1000);
    }

    public final void zzb(String str, String str2, Bundle bundle) throws IllegalStateException {
        zza(str, str2, bundle, true, true, zzb().currentTimeMillis());
    }

    public final void zzb(long j14) throws IllegalStateException {
        zzv();
        zzw();
        zzj().zzc().zza("Resetting analytics data (FE)");
        zznx zznxVarZzr = zzr();
        zznxVarZzr.zzv();
        zznxVarZzr.zzb.zza();
        zzg().zzaj();
        boolean zZzae = this.zzu.zzae();
        zzha zzhaVarZzk = zzk();
        zzhaVarZzk.zzc.zza(j14);
        if (!TextUtils.isEmpty(zzhaVarZzk.zzk().zzq.zza())) {
            zzhaVarZzk.zzq.zza(null);
        }
        zzhaVarZzk.zzk.zza(0L);
        zzhaVarZzk.zzl.zza(0L);
        if (!zzhaVarZzk.zze().zzy()) {
            zzhaVarZzk.zzb(!zZzae);
        }
        zzhaVarZzk.zzr.zza(null);
        zzhaVarZzk.zzs.zza(0L);
        zzhaVarZzk.zzt.zza(null);
        zzq().zzai();
        zzr().zza.zza();
        this.zzq = !zZzae;
    }

    public final List<zzpm> zza(boolean z14) throws IllegalStateException {
        zzw();
        zzj().zzq().zza("Getting user properties (FE)");
        if (zzl().zzm()) {
            zzj().zzg().zza("Cannot get all user properties from analytics worker thread");
            return Collections.EMPTY_LIST;
        }
        if (zzaf.zza()) {
            zzj().zzg().zza("Cannot get all user properties from main thread");
            return Collections.EMPTY_LIST;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzu.zzl().zza(atomicReference, 5000L, "get user properties", new zzkv(this, atomicReference, z14));
        List<zzpm> list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        zzj().zzg().zza("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z14));
        return Collections.EMPTY_LIST;
    }

    public final void zzc(String str, String str2, Bundle bundle) {
        zzv();
        zza(str, str2, zzb().currentTimeMillis(), bundle);
    }

    public final void zzc(long j14) {
        zzv();
        if (this.zzk == null) {
            this.zzk = new zzkj(this, this.zzu);
        }
        this.zzk.zza(j14);
    }

    public final void zzc(Bundle bundle, long j14) throws IllegalStateException {
        zza(bundle, -20, j14);
    }

    public final void zzc(boolean z14) throws IllegalStateException {
        zzw();
        zzl().zzb(new zzkm(this, z14));
    }

    public final Map<String, Object> zza(String str, String str2, boolean z14) throws IllegalStateException {
        if (zzl().zzm()) {
            zzj().zzg().zza("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (zzaf.zza()) {
            zzj().zzg().zza("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzu.zzl().zza(atomicReference, 5000L, "get user properties", new zzlb(this, atomicReference, null, str, str2, z14));
        List<zzpm> list = (List) atomicReference.get();
        if (list == null) {
            zzj().zzg().zza("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z14));
            return Collections.EMPTY_MAP;
        }
        C1737a c1737a = new C1737a(list.size());
        for (zzpm zzpmVar : list) {
            Object objZza = zzpmVar.zza();
            if (objZza != null) {
                c1737a.put(zzpmVar.zza, objZza);
            }
        }
        return c1737a;
    }

    private final void zzb(String str, String str2, long j14, Bundle bundle, boolean z14, boolean z15, boolean z16, String str3) throws IllegalStateException {
        zzl().zzb(new zzkq(this, str, str2, j14, zzpn.zza(bundle), z14, z15, z16, str3));
    }

    public final void zzb(boolean z14) {
        if (zza().getApplicationContext() instanceof Application) {
            Application application = (Application) zza().getApplicationContext();
            if (this.zzb == null) {
                this.zzb = new zzlk(this);
            }
            if (z14) {
                application.unregisterActivityLifecycleCallbacks(this.zzb);
                application.registerActivityLifecycleCallbacks(this.zzb);
                zzj().zzq().zza("Registered activity lifecycle callback");
            }
        }
    }

    public final void zzb(String str) {
        this.zzf.set(str);
    }

    public final void zzb(final Bundle bundle, final long j14) throws IllegalStateException {
        zzl().zzc(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkf
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                zzju.zza(this.zza, bundle, j14);
            }
        });
    }

    public final void zzb(Bundle bundle) throws IllegalStateException {
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzka
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                zzju.zza(this.zza, bundle2);
            }
        });
    }

    public static /* synthetic */ void zza(zzju zzjuVar, AtomicReference atomicReference) {
        Bundle bundleZza = zzjuVar.zzk().zzi.zza();
        zzme zzmeVarZzq = zzjuVar.zzq();
        if (bundleZza == null) {
            bundleZza = new Bundle();
        }
        zzmeVarZzq.zza((AtomicReference<List<zzog>>) atomicReference, bundleZza);
    }

    public final void zzb(zzjt zzjtVar) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(zzjtVar);
        if (this.zzd.remove(zzjtVar)) {
            return;
        }
        zzj().zzr().zza("OnEventListener had not been registered");
    }

    public static /* synthetic */ void zza(zzju zzjuVar, List list) throws IllegalStateException {
        zzjuVar.zzv();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray<Long> sparseArrayZzm = zzjuVar.zzk().zzm();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzog zzogVar = (zzog) it.next();
                if (!sparseArrayZzm.contains(zzogVar.zzc) || sparseArrayZzm.get(zzogVar.zzc).longValue() < zzogVar.zzb) {
                    zzjuVar.zzan().add(zzogVar);
                }
            }
            zzjuVar.zzav();
        }
    }

    public static /* synthetic */ void zza(zzju zzjuVar, Bundle bundle, long j14) throws IllegalStateException {
        if (TextUtils.isEmpty(zzjuVar.zzg().zzah())) {
            zzjuVar.zza(bundle, 0, j14);
        } else {
            zzjuVar.zzj().zzw().zza("Using developer consent only; google app id found");
        }
    }

    public static /* synthetic */ void zza(zzju zzjuVar, Bundle bundle) throws IllegalStateException {
        Bundle bundle2;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            bundle2 = new Bundle(zzjuVar.zzk().zzt.zza());
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    zzjuVar.zzs();
                    if (zzpn.zza(obj)) {
                        zzjuVar.zzs();
                        zzpn.zza(zzjuVar.zzv, 27, (String) null, (String) null, 0);
                    }
                    zzjuVar.zzj().zzw().zza("Invalid default event parameter type. Name, value", str, obj);
                } else if (zzpn.zzf(str)) {
                    zzjuVar.zzj().zzw().zza("Invalid default event parameter name. Name", str);
                } else if (obj == null) {
                    bundle2.remove(str);
                } else if (zzjuVar.zzs().zza("param", str, zzjuVar.zze().zza((String) null, false), obj)) {
                    zzjuVar.zzs().zza(bundle2, str, obj);
                }
            }
            zzjuVar.zzs();
            if (zzpn.zza(bundle2, zzjuVar.zze().zzc())) {
                zzjuVar.zzs();
                zzpn.zza(zzjuVar.zzv, 26, (String) null, (String) null, 0);
                zzjuVar.zzj().zzw().zza("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        zzjuVar.zzk().zzt.zza(bundle2);
        if (!bundle.isEmpty() || zzjuVar.zze().zza(zzbn.zzcy)) {
            zzjuVar.zzq().zza(bundle2);
        }
    }

    public static /* synthetic */ void zza(zzju zzjuVar, AtomicReference atomicReference, zzon zzonVar, String str, int i14, Throwable th4, byte[] bArr, Map map) throws IllegalStateException {
        int iZza;
        zzjuVar.zzv();
        boolean z14 = (i14 == 200 || i14 == 204 || i14 == 304) && th4 == null;
        if (z14) {
            zzjuVar.zzj().zzq().zza("[sgtm] Upload succeeded for row_id", Long.valueOf(zzonVar.zza));
        } else {
            zzjuVar.zzj().zzr().zza("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(zzonVar.zza), Integer.valueOf(i14), th4);
        }
        zzme zzmeVarZzq = zzjuVar.zzq();
        long j14 = zzonVar.zza;
        if (z14) {
            iZza = zzlv.SUCCESS.zza();
        } else {
            iZza = zzlv.FAILURE.zza();
        }
        zzmeVarZzq.zza(new zzae(j14, iZza, zzonVar.zze));
        zzjuVar.zzj().zzq().zza("[sgtm] Updated status for row_id", Long.valueOf(zzonVar.zza), z14 ? ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS : "FAILURE");
        synchronized (atomicReference) {
            atomicReference.set(Boolean.valueOf(z14));
            atomicReference.notifyAll();
        }
    }

    public static /* synthetic */ void zza(zzju zzjuVar, SharedPreferences sharedPreferences, String str) throws IllegalStateException {
        if (OTIABTCFKeys.IABTCF_TCSTRING.equals(str)) {
            zzjuVar.zzj().zzq().zza("IABTCF_TCString change picked up in listener.");
            ((zzbb) Preconditions.checkNotNull(zzjuVar.zzt)).zza(500L);
        }
    }

    public static /* synthetic */ void zza(zzju zzjuVar, String str) {
        if (zzjuVar.zzg().zzb(str)) {
            zzjuVar.zzg().zzaj();
        }
    }

    public static /* synthetic */ void zza(zzju zzjuVar, zzjj zzjjVar, long j14, boolean z14, boolean z15) throws IllegalStateException {
        zzjuVar.zzv();
        zzjuVar.zzw();
        zzjj zzjjVarZzp = zzjuVar.zzk().zzp();
        if (j14 <= zzjuVar.zzp && zzjj.zza(zzjjVarZzp.zza(), zzjjVar.zza())) {
            zzjuVar.zzj().zzp().zza("Dropped out-of-date consent setting, proposed settings", zzjjVar);
            return;
        }
        if (zzjuVar.zzk().zza(zzjjVar)) {
            zzjuVar.zzj().zzq().zza("Setting storage consent(FE)", zzjjVar);
            zzjuVar.zzp = j14;
            if (zzjuVar.zzq().zzao()) {
                zzjuVar.zzq().zzb(z14);
            } else {
                zzjuVar.zzq().zza(z14);
            }
            if (z15) {
                zzjuVar.zzq().zza(new AtomicReference<>());
                return;
            }
            return;
        }
        zzjuVar.zzj().zzp().zza("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzjjVar.zza()));
    }

    public final void zza(String str, String str2, Bundle bundle) throws IllegalStateException {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str2);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        zzl().zzb(new zzkz(this, bundle2));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zzl().zzb(new zzla(this, zzdqVar));
    }

    public final void zza(String str, String str2, Bundle bundle, boolean z14, boolean z15, long j14) throws IllegalStateException {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            zzp().zza(bundle2, j14);
        } else {
            zzb(str3, str2, j14, bundle2, z15, !z15 || this.zzc == null || zzpn.zzf(str2), z14, null);
        }
    }

    public final void zza(String str, String str2, Bundle bundle, String str3) throws IllegalStateException {
        zzu();
        zzb(str, str2, zzb().currentTimeMillis(), bundle, false, true, true, str3);
    }

    public final void zza(String str, String str2, Bundle bundle, long j14) throws IllegalStateException {
        zza(str, str2, bundle, true, false, j14);
    }

    public final void zza(String str, String str2, long j14, Bundle bundle) throws IllegalStateException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        zzv();
        zza(str, str2, j14, bundle, true, this.zzc == null || zzpn.zzf(str2), true, (String) null);
    }

    public final void zza(String str, String str2, long j14, Bundle bundle, boolean z14, boolean z15, boolean z16, String str3) throws IllegalStateException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        boolean z17;
        long j15;
        boolean zZza;
        long j16;
        String str4;
        int length;
        Class<?> cls;
        String str5 = str;
        Preconditions.checkNotEmpty(str5);
        Preconditions.checkNotNull(bundle);
        zzv();
        zzw();
        if (!this.zzu.zzae()) {
            zzj().zzc().zza("Event not sent since app measurement is disabled");
            return;
        }
        List<String> listZzai = zzg().zzai();
        if (listZzai != null && !listZzai.contains(str2)) {
            zzj().zzc().zza("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.zze) {
            this.zze = true;
            try {
                if (!this.zzu.zzai()) {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, zza().getClassLoader());
                } else {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                }
                try {
                    cls.getDeclaredMethod("initialize", Context.class).invoke(null, zza());
                } catch (Exception e14) {
                    zzj().zzr().zza("Failed to invoke Tag Manager's initialize() method", e14);
                }
            } catch (ClassNotFoundException unused) {
                zzj().zzp().zza("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            zza("auto", "_lgclid", bundle.getString("gclid"), zzb().currentTimeMillis());
        }
        zzju zzjuVar = this;
        if (z14 && zzpn.zzh(str2)) {
            zzjuVar.zzs().zza(bundle, zzjuVar.zzk().zzt.zza());
        }
        if (!z16 && !"_iap".equals(str2)) {
            zzpn zzpnVarZzv = zzjuVar.zzu.zzv();
            int i14 = 2;
            if (zzpnVarZzv.zzc("event", str2)) {
                if (!zzpnVarZzv.zza("event", zzjp.zza, zzjp.zzb, str2)) {
                    i14 = 13;
                } else if (zzpnVarZzv.zza("event", 40, str2)) {
                    i14 = 0;
                }
            }
            if (i14 != 0) {
                zzjuVar.zzj().zzm().zza("Invalid public event name. Event will not be logged (FE)", zzjuVar.zzi().zza(str2));
                zzjuVar.zzu.zzv();
                String strZza = zzpn.zza(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                zzjuVar.zzu.zzv();
                zzpn.zza(zzjuVar.zzv, i14, "_ev", strZza, length);
                return;
            }
        }
        zzlw zzlwVarZza = zzjuVar.zzp().zza(false);
        if (zzlwVarZza != null && !bundle.containsKey("_sc")) {
            zzlwVarZza.zzd = true;
        }
        zzpn.zza(zzlwVarZza, bundle, z14 && !z16);
        boolean zEquals = "am".equals(str5);
        boolean zZzf = zzpn.zzf(str2);
        if (z14 && zzjuVar.zzc != null && !zZzf && !zEquals) {
            zzjuVar.zzj().zzc().zza("Passing event to registered event handler (FE)", zzjuVar.zzi().zza(str2), zzjuVar.zzi().zza(bundle));
            Preconditions.checkNotNull(zzjuVar.zzc);
            zzjuVar.zzc.interceptEvent(str5, str2, bundle, j14);
            return;
        }
        long j17 = j14;
        if (zzjuVar.zzu.zzah()) {
            int iZza = zzjuVar.zzs().zza(str2);
            if (iZza != 0) {
                zzjuVar.zzj().zzm().zza("Invalid event name. Event will not be logged (FE)", zzjuVar.zzi().zza(str2));
                zzjuVar.zzs();
                String strZza2 = zzpn.zza(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                zzjuVar.zzu.zzv();
                zzpn.zza(zzjuVar.zzv, str3, iZza, "_ev", strZza2, length);
                return;
            }
            Bundle bundleZza = zzjuVar.zzs().zza(str3, str2, bundle, CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"}), z16);
            Preconditions.checkNotNull(bundleZza);
            if (zzjuVar.zzp().zza(false) == null || !"_ae".equals(str2)) {
                z17 = zEquals;
                j15 = 0;
            } else {
                zzod zzodVar = zzjuVar.zzr().zzb;
                j15 = 0;
                long jElapsedRealtime = zzodVar.zzb.zzb().elapsedRealtime();
                z17 = zEquals;
                long j18 = jElapsedRealtime - zzodVar.zza;
                zzodVar.zza = jElapsedRealtime;
                if (j18 > 0) {
                    zzjuVar.zzs().zza(bundleZza, j18);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                zzpn zzpnVarZzs = zzjuVar.zzs();
                String string = bundleZza.getString("_ffr");
                if (Strings.isEmptyOrWhitespace(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (Objects.equals(string, zzpnVarZzs.zzk().zzq.zza())) {
                    zzpnVarZzs.zzj().zzc().zza("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                zzpnVarZzs.zzk().zzq.zza(string);
            } else if ("_ae".equals(str2)) {
                String strZza3 = zzjuVar.zzs().zzk().zzq.zza();
                if (!TextUtils.isEmpty(strZza3)) {
                    bundleZza.putString("_ffr", strZza3);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleZza);
            if (zzjuVar.zze().zza(zzbn.zzcv)) {
                zZza = zzjuVar.zzr().zzac();
            } else {
                zZza = zzjuVar.zzk().zzn.zza();
            }
            if (zzjuVar.zzk().zzk.zza() <= j15 || !zzjuVar.zzk().zza(j17) || !zZza) {
                j16 = j15;
                str4 = "_ae";
            } else {
                zzjuVar.zzj().zzq().zza("Current session is expired, remove the session number, ID, and engagement time");
                j16 = j15;
                str4 = "_ae";
                zza("auto", "_sid", (Object) null, zzjuVar.zzb().currentTimeMillis());
                zza("auto", "_sno", (Object) null, zzb().currentTimeMillis());
                zza("auto", "_se", (Object) null, zzb().currentTimeMillis());
                zzjuVar = this;
                zzjuVar.zzk().zzl.zza(j16);
            }
            if (bundleZza.getLong("extend_session", j16) == 1) {
                zzjuVar.zzj().zzq().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                zzjuVar.zzu.zzu().zza.zza(j17, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleZza.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i15 = 0;
            while (i15 < size) {
                Object obj = arrayList2.get(i15);
                i15++;
                String str6 = (String) obj;
                if (str6 != null) {
                    zzjuVar.zzs();
                    Bundle[] bundleArrZzb = zzpn.zzb(bundleZza.get(str6));
                    if (bundleArrZzb != null) {
                        bundleZza.putParcelableArray(str6, bundleArrZzb);
                    }
                }
            }
            int i16 = 0;
            while (i16 < arrayList.size()) {
                Bundle bundleZza2 = (Bundle) arrayList.get(i16);
                String str7 = i16 != 0 ? "_ep" : str2;
                bundleZza2.putString("_o", str5);
                if (z15) {
                    bundleZza2 = zzjuVar.zzs().zza(bundleZza2, (String) null);
                }
                String str8 = str5;
                Bundle bundle2 = bundleZza2;
                zzjuVar.zzq().zza(new zzbl(str7, new zzbg(bundleZza2), str8, j17), str3);
                if (!z17) {
                    Iterator<zzjt> it = zzjuVar.zzd.iterator();
                    while (it.hasNext()) {
                        it.next().onEvent(str, str2, new Bundle(bundle2), j14);
                    }
                }
                i16++;
                str5 = str;
                j17 = j14;
            }
            if (zzjuVar.zzp().zza(false) == null || !str4.equals(str2)) {
                return;
            }
            zzjuVar.zzr().zza(true, true, zzjuVar.zzb().elapsedRealtime());
        }
    }

    public final void zza(zzjt zzjtVar) throws IllegalStateException {
        zzw();
        Preconditions.checkNotNull(zzjtVar);
        if (this.zzd.add(zzjtVar)) {
            return;
        }
        zzj().zzr().zza("OnEventListener already registered");
    }

    public final void zza(long j14) throws IllegalStateException {
        zzb((String) null);
        zzl().zzb(new zzkx(this, j14));
    }

    public final void zza(Runnable runnable) throws IllegalStateException {
        if (zze().zza(zzbn.zzcl)) {
            zzw();
            if (zzl().zzm()) {
                zzj().zzg().zza("Cannot retrieve and upload batches from analytics worker thread");
                return;
            }
            if (zzl().zzg()) {
                zzj().zzg().zza("Cannot retrieve and upload batches from analytics network thread");
                return;
            }
            if (zzaf.zza()) {
                zzj().zzg().zza("Cannot retrieve and upload batches from main thread");
                return;
            }
            zzj().zzq().zza("[sgtm] Started client-side batch upload work.");
            boolean z14 = false;
            int size = 0;
            int i14 = 0;
            while (!z14) {
                zzj().zzq().zza("[sgtm] Getting upload batches from service (FE)");
                final AtomicReference atomicReference = new AtomicReference();
                zzl().zza(atomicReference, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzq().zza((AtomicReference<zzor>) atomicReference, zzop.zza(zzlu.SGTM_CLIENT));
                    }
                });
                zzor zzorVar = (zzor) atomicReference.get();
                if (zzorVar != null && !zzorVar.zza.isEmpty()) {
                    zzj().zzq().zza("[sgtm] Retrieved upload batches. count", Integer.valueOf(zzorVar.zza.size()));
                    size += zzorVar.zza.size();
                    Iterator<zzon> it = zzorVar.zza.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (!zza(it.next())) {
                            z14 = true;
                            break;
                        }
                        i14++;
                    }
                } else {
                    break;
                }
            }
            zzj().zzq().zza("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i14));
            runnable.run();
        }
    }

    private final void zza(String str, String str2, long j14, Object obj) throws IllegalStateException {
        zzl().zzb(new zzkt(this, str, str2, obj, j14));
    }

    public final void zza(Bundle bundle) throws IllegalStateException {
        zza(bundle, zzb().currentTimeMillis());
    }

    public final void zza(Bundle bundle, long j14) throws IllegalStateException {
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzj().zzr().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.checkNotNull(bundle2);
        zzjk.zza(bundle2, "app_id", String.class, null);
        zzjk.zza(bundle2, "origin", String.class, null);
        zzjk.zza(bundle2, "name", String.class, null);
        zzjk.zza(bundle2, "value", Object.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        zzjk.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString("name"));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get("value"));
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j14);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (zzs().zzb(string) != 0) {
            zzj().zzg().zza("Invalid conditional user property name", zzi().zzc(string));
            return;
        }
        if (zzs().zza(string, obj) != 0) {
            zzj().zzg().zza("Invalid conditional user property value", zzi().zzc(string), obj);
            return;
        }
        Object objZzc = zzs().zzc(string, obj);
        if (objZzc == null) {
            zzj().zzg().zza("Unable to normalize conditional user property value", zzi().zzc(string), obj);
            return;
        }
        zzjk.zza(bundle2, objZzc);
        long j15 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME)) && (j15 > QualtricsSurveyExpression.TIME_BETWEEN_SURVEYS || j15 < 1)) {
            zzj().zzg().zza("Invalid conditional user property timeout", zzi().zzc(string), Long.valueOf(j15));
            return;
        }
        long j16 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        if (j16 <= QualtricsSurveyExpression.TIME_BETWEEN_SURVEYS && j16 >= 1) {
            zzl().zzb(new zzkw(this, bundle2));
        } else {
            zzj().zzg().zza("Invalid conditional user property time to live", zzi().zzc(string), Long.valueOf(j16));
        }
    }

    private final void zza(Bundle bundle, int i14, long j14) throws IllegalStateException {
        String str;
        zzw();
        String strZza = zzjj.zza(bundle);
        if (strZza != null) {
            zzj().zzw().zza("Ignoring invalid consent setting", strZza);
            zzj().zzw().zza("Valid consent values are 'granted', 'denied'");
        }
        boolean zZzm = zzl().zzm();
        zzjj zzjjVarZza = zzjj.zza(bundle, i14);
        if (zzjjVarZza.zzi()) {
            zza(zzjjVarZza, zZzm);
        }
        zzbd zzbdVarZza = zzbd.zza(bundle, i14);
        if (zzbdVarZza.zzg()) {
            zza(zzbdVarZza, zZzm);
        }
        Boolean boolZza = zzbd.zza(bundle);
        if (boolZza != null) {
            if (i14 == -30) {
                str = "tcf";
            } else {
                str = "app";
            }
            String str2 = str;
            if (zZzm) {
                zza(str2, "allow_personalized_ads", boolZza.toString(), j14);
            } else {
                zza(str2, "allow_personalized_ads", (Object) boolZza.toString(), false, j14);
            }
        }
    }

    public final void zza(zzbd zzbdVar, boolean z14) {
        zzlg zzlgVar = new zzlg(this, zzbdVar);
        if (z14) {
            zzv();
            zzlgVar.run();
        } else {
            zzl().zzb(zzlgVar);
        }
    }

    public final void zza(zzjq zzjqVar) {
        zzjq zzjqVar2;
        zzv();
        zzw();
        if (zzjqVar != null && zzjqVar != (zzjqVar2 = this.zzc)) {
            Preconditions.checkState(zzjqVar2 == null, "EventInterceptor already set.");
        }
        this.zzc = zzjqVar;
    }

    public final void zza(Boolean bool) throws IllegalStateException {
        zzw();
        zzl().zzb(new zzlh(this, bool));
    }

    public final void zza(zzjj zzjjVar) {
        zzv();
        boolean z14 = (zzjjVar.zzh() && zzjjVar.zzg()) || zzq().zzan();
        if (z14 != this.zzu.zzaf()) {
            this.zzu.zzb(z14);
            Boolean boolZzr = zzk().zzr();
            if (!z14 || boolZzr == null || boolZzr.booleanValue()) {
                zza(Boolean.valueOf(z14), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Boolean bool, boolean z14) throws IllegalStateException {
        zzv();
        zzw();
        zzj().zzc().zza("Setting app measurement enabled (FE)", bool);
        zzk().zza(bool);
        if (z14) {
            zzk().zzb(bool);
        }
        if (this.zzu.zzaf() || !(bool == null || bool.booleanValue())) {
            zzay();
        }
    }

    public final void zza(Intent intent) throws IllegalStateException {
        Uri data = intent.getData();
        if (data == null) {
            zzj().zzp().zza("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter != null && queryParameter.equals("1")) {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            zzj().zzp().zza("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            zze().zzh(queryParameter2);
            return;
        }
        zzj().zzp().zza("Preview Mode was not enabled.");
        zze().zzh(null);
    }

    public final void zza(zzjj zzjjVar, boolean z14) {
        boolean z15;
        boolean zZzc;
        boolean z16;
        zzjj zzjjVar2;
        zzw();
        int iZza = zzjjVar.zza();
        if (iZza != -10) {
            zzjm zzjmVarZzc = zzjjVar.zzc();
            zzjm zzjmVar = zzjm.UNINITIALIZED;
            if (zzjmVarZzc == zzjmVar && zzjjVar.zzd() == zzjmVar) {
                zzj().zzw().zza("Ignoring empty consent settings");
                return;
            }
        }
        synchronized (this.zzg) {
            try {
                z15 = false;
                if (zzjj.zza(iZza, this.zzn.zza())) {
                    zZzc = zzjjVar.zzc(this.zzn);
                    if (zzjjVar.zzh() && !this.zzn.zzh()) {
                        z15 = true;
                    }
                    zzjjVar = zzjjVar.zzb(this.zzn);
                    this.zzn = zzjjVar;
                    z16 = z15;
                    z15 = true;
                } else {
                    zZzc = false;
                    z16 = false;
                }
                zzjjVar2 = zzjjVar;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (!z15) {
            zzj().zzp().zza("Ignoring lower-priority consent settings, proposed settings", zzjjVar2);
            return;
        }
        long andIncrement = this.zzo.getAndIncrement();
        if (zZzc) {
            zzb((String) null);
            zzlj zzljVar = new zzlj(this, zzjjVar2, andIncrement, z16);
            if (z14) {
                zzv();
                zzljVar.run();
                return;
            } else {
                zzl().zzc(zzljVar);
                return;
            }
        }
        zzli zzliVar = new zzli(this, zzjjVar2, andIncrement, z16);
        if (z14) {
            zzv();
            zzliVar.run();
        } else if (iZza != 30 && iZza != -10) {
            zzl().zzb(zzliVar);
        } else {
            zzl().zzc(zzliVar);
        }
    }

    public final void zza(final String str, long j14) throws IllegalStateException {
        if (str != null && TextUtils.isEmpty(str)) {
            this.zzu.zzj().zzr().zza("User ID must be non-empty or null");
        } else {
            zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjz
                @Override // java.lang.Runnable
                public final void run() {
                    zzju.zza(this.zza, str);
                }
            });
            zza((String) null, "_id", (Object) str, true, j14);
        }
    }

    public final void zza(String str, String str2, Object obj, boolean z14) {
        zza(str, str2, obj, z14, zzb().currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.String r7, java.lang.String r8, java.lang.Object r9, boolean r10, long r11) throws java.lang.IllegalStateException {
        /*
            r6 = this;
            if (r7 != 0) goto L4
            java.lang.String r7 = "app"
        L4:
            r1 = r7
            r7 = 0
            r0 = 24
            if (r10 == 0) goto L13
            com.google.android.gms.measurement.internal.zzpn r10 = r6.zzs()
            int r10 = r10.zzb(r8)
            goto L35
        L13:
            com.google.android.gms.measurement.internal.zzpn r10 = r6.zzs()
            java.lang.String r2 = "user property"
            boolean r3 = r10.zzc(r2, r8)
            r4 = 6
            if (r3 != 0) goto L22
        L20:
            r10 = r4
            goto L35
        L22:
            java.lang.String[] r3 = com.google.android.gms.measurement.internal.zzjr.zza
            boolean r3 = r10.zza(r2, r3, r8)
            if (r3 != 0) goto L2d
            r10 = 15
            goto L35
        L2d:
            boolean r10 = r10.zza(r2, r0, r8)
            if (r10 != 0) goto L34
            goto L20
        L34:
            r10 = r7
        L35:
            java.lang.String r2 = "_ev"
            r3 = 1
            if (r10 == 0) goto L52
            r6.zzs()
            java.lang.String r9 = com.google.android.gms.measurement.internal.zzpn.zza(r8, r0, r3)
            if (r8 == 0) goto L47
            int r7 = r8.length()
        L47:
            com.google.android.gms.measurement.internal.zzic r8 = r6.zzu
            r8.zzv()
            com.google.android.gms.measurement.internal.zzpp r6 = r6.zzv
            com.google.android.gms.measurement.internal.zzpn.zza(r6, r10, r2, r9, r7)
            return
        L52:
            if (r9 == 0) goto L91
            com.google.android.gms.measurement.internal.zzpn r10 = r6.zzs()
            int r10 = r10.zza(r8, r9)
            if (r10 == 0) goto L80
            r6.zzs()
            java.lang.String r8 = com.google.android.gms.measurement.internal.zzpn.zza(r8, r0, r3)
            boolean r11 = r9 instanceof java.lang.String
            if (r11 != 0) goto L6d
            boolean r11 = r9 instanceof java.lang.CharSequence
            if (r11 == 0) goto L75
        L6d:
            java.lang.String r7 = java.lang.String.valueOf(r9)
            int r7 = r7.length()
        L75:
            com.google.android.gms.measurement.internal.zzic r9 = r6.zzu
            r9.zzv()
            com.google.android.gms.measurement.internal.zzpp r6 = r6.zzv
            com.google.android.gms.measurement.internal.zzpn.zza(r6, r10, r2, r8, r7)
            return
        L80:
            com.google.android.gms.measurement.internal.zzpn r7 = r6.zzs()
            java.lang.Object r5 = r7.zzc(r8, r9)
            if (r5 == 0) goto L90
            r0 = r6
            r2 = r8
            r3 = r11
            r0.zza(r1, r2, r3, r5)
        L90:
            return
        L91:
            r0 = r6
            r2 = r8
            r3 = r11
            r5 = 0
            r0.zza(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzju.zza(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.String r10, java.lang.String r11, java.lang.Object r12, long r13) throws java.lang.IllegalStateException {
        /*
            r9 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r10)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r11)
            r9.zzv()
            r9.zzw()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L6e
            boolean r0 = r12 instanceof java.lang.String
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L51
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L51
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            java.lang.String r12 = "false"
            boolean r11 = r12.equals(r11)
            r2 = 1
            if (r11 == 0) goto L35
            r4 = r2
            goto L37
        L35:
            r4 = 0
        L37:
            java.lang.Long r11 = java.lang.Long.valueOf(r4)
            com.google.android.gms.measurement.internal.zzha r0 = r9.zzk()
            com.google.android.gms.measurement.internal.zzhh r0 = r0.zzh
            long r4 = r11.longValue()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L4b
            java.lang.String r12 = "true"
        L4b:
            r0.zza(r12)
            r12 = r11
        L4f:
            r11 = r1
            goto L5f
        L51:
            if (r12 != 0) goto L5f
            com.google.android.gms.measurement.internal.zzha r11 = r9.zzk()
            com.google.android.gms.measurement.internal.zzhh r11 = r11.zzh
            java.lang.String r0 = "unset"
            r11.zza(r0)
            goto L4f
        L5f:
            com.google.android.gms.measurement.internal.zzgo r0 = r9.zzj()
            com.google.android.gms.measurement.internal.zzgq r0 = r0.zzq()
            java.lang.String r1 = "Setting user property(FE)"
            java.lang.String r2 = "non_personalized_ads(_npa)"
            r0.zza(r1, r2, r12)
        L6e:
            r4 = r11
            r7 = r12
            com.google.android.gms.measurement.internal.zzic r11 = r9.zzu
            boolean r11 = r11.zzae()
            if (r11 != 0) goto L86
            com.google.android.gms.measurement.internal.zzgo r9 = r9.zzj()
            com.google.android.gms.measurement.internal.zzgq r9 = r9.zzq()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.zza(r10)
            return
        L86:
            com.google.android.gms.measurement.internal.zzic r11 = r9.zzu
            boolean r11 = r11.zzah()
            if (r11 != 0) goto L8f
            return
        L8f:
            com.google.android.gms.measurement.internal.zzpm r3 = new com.google.android.gms.measurement.internal.zzpm
            r8 = r10
            r5 = r13
            r3.<init>(r4, r5, r7, r8)
            com.google.android.gms.measurement.internal.zzme r9 = r9.zzq()
            r9.zza(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzju.zza(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    private final boolean zza(final zzon zzonVar) throws IllegalStateException, MalformedURLException {
        try {
            URL url = new URI(zzonVar.zzc).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strZzag = zzg().zzag();
            zzj().zzq().zza("[sgtm] Uploading data from app. row_id, url, uncompressed size", Long.valueOf(zzonVar.zza), zzonVar.zzc, Integer.valueOf(zzonVar.zzb.length));
            if (!TextUtils.isEmpty(zzonVar.zzf)) {
                zzj().zzq().zza("[sgtm] Uploading data from app. row_id", Long.valueOf(zzonVar.zza), zzonVar.zzf);
            }
            HashMap map = new HashMap();
            for (String str : zzonVar.zzd.keySet()) {
                String string = zzonVar.zzd.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            zzlp zzlpVarZzn = zzn();
            byte[] bArr = zzonVar.zzb;
            zzlo zzloVar = new zzlo() { // from class: com.google.android.gms.measurement.internal.zzkc
                @Override // com.google.android.gms.measurement.internal.zzlo
                public final void zza(String str2, int i14, Throwable th4, byte[] bArr2, Map map2) throws IllegalStateException {
                    zzju.zza(this.zza, atomicReference, zzonVar, str2, i14, th4, bArr2, map2);
                }
            };
            zzlpVarZzn.zzad();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(bArr);
            Preconditions.checkNotNull(zzloVar);
            zzlpVarZzn.zzl().zza(new zzlr(zzlpVarZzn, strZzag, url, bArr, map, zzloVar));
            try {
                zzpn zzpnVarZzs = zzs();
                long jCurrentTimeMillis = zzpnVarZzs.zzb().currentTimeMillis() + 60000;
                synchronized (atomicReference) {
                    for (long jCurrentTimeMillis2 = 60000; atomicReference.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - zzpnVarZzs.zzb().currentTimeMillis()) {
                        try {
                            atomicReference.wait(jCurrentTimeMillis2);
                        } finally {
                        }
                    }
                }
            } catch (InterruptedException unused) {
                zzj().zzr().zza("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == Boolean.TRUE;
        } catch (MalformedURLException | URISyntaxException e14) {
            zzj().zzg().zza("[sgtm] Bad upload url for row_id", zzonVar.zzc, Long.valueOf(zzonVar.zza), e14);
            return false;
        }
    }
}
