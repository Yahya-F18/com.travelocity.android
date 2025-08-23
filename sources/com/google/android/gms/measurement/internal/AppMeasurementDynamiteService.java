package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.2.0 */
@DynamiteApi
/* loaded from: classes10.dex */
public class AppMeasurementDynamiteService extends com.google.android.gms.internal.measurement.zzdo {
    zzic zza = null;
    private final Map<Integer, zzjt> zzb = new C1737a();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.2.0 */
    public class zza implements zzjq {
        private com.google.android.gms.internal.measurement.zzdw zza;

        public zza(com.google.android.gms.internal.measurement.zzdw zzdwVar) {
            this.zza = zzdwVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzjq
        public final void interceptEvent(String str, String str2, Bundle bundle, long j14) throws IllegalStateException {
            try {
                this.zza.zza(str, str2, bundle, j14);
            } catch (RemoteException e14) {
                zzic zzicVar = AppMeasurementDynamiteService.this.zza;
                if (zzicVar != null) {
                    zzicVar.zzj().zzr().zza("Event interceptor threw exception", e14);
                }
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@22.2.0 */
    public class zzb implements zzjt {
        private com.google.android.gms.internal.measurement.zzdw zza;

        public zzb(com.google.android.gms.internal.measurement.zzdw zzdwVar) {
            this.zza = zzdwVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzjt
        public final void onEvent(String str, String str2, Bundle bundle, long j14) throws IllegalStateException {
            try {
                this.zza.zza(str, str2, bundle, j14);
            } catch (RemoteException e14) {
                zzic zzicVar = AppMeasurementDynamiteService.this.zza;
                if (zzicVar != null) {
                    zzicVar.zzj().zzr().zza("Event listener threw exception", e14);
                }
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzdr zzdrVar) throws IllegalStateException {
        try {
            zzdrVar.mo49776a_();
        } catch (RemoteException e14) {
            ((zzic) Preconditions.checkNotNull(appMeasurementDynamiteService.zza)).zzj().zzr().zza("Failed to call IDynamiteUploadBatchesCallback", e14);
        }
    }

    private final void zza() {
        if (this.zza == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void beginAdUnitExposure(@NonNull String str, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zze().zza(str, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void clearMeasurementEnabled(long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza((Boolean) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void endAdUnitExposure(@NonNull String str, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zze().zzb(str, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void generateEventId(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        long jZzo = this.zza.zzv().zzo();
        zza();
        this.zza.zzv().zza(zzdqVar, jZzo);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getAppInstanceId(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().zzb(new zzi(this, zzdqVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getCachedAppInstanceId(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        zza(zzdqVar, this.zza.zzp().zzai());
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().zzb(new zzm(this, zzdqVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getCurrentScreenClass(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        zza(zzdqVar, this.zza.zzp().zzaj());
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getCurrentScreenName(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        zza(zzdqVar, this.zza.zzp().zzak());
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getGmpAppId(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        zza(zzdqVar, this.zza.zzp().zzal());
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getMaxUserProperties(String str, com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp();
        zzju.zza(str);
        zza();
        this.zza.zzv().zza(zzdqVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getSessionId(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(zzdqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getTestFlag(com.google.android.gms.internal.measurement.zzdq zzdqVar, int i14) throws IllegalStateException, RemoteException {
        zza();
        if (i14 == 0) {
            this.zza.zzv().zza(zzdqVar, this.zza.zzp().zzam());
            return;
        }
        if (i14 == 1) {
            this.zza.zzv().zza(zzdqVar, this.zza.zzp().zzah().longValue());
            return;
        }
        if (i14 != 2) {
            if (i14 == 3) {
                this.zza.zzv().zza(zzdqVar, this.zza.zzp().zzag().intValue());
                return;
            } else {
                if (i14 != 4) {
                    return;
                }
                this.zza.zzv().zza(zzdqVar, this.zza.zzp().zzae().booleanValue());
                return;
            }
        }
        zzpn zzpnVarZzv = this.zza.zzv();
        double dDoubleValue = this.zza.zzp().zzaf().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e14) {
            zzpnVarZzv.zzu.zzj().zzr().zza("Error returning double value to wrapper", e14);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getUserProperties(String str, String str2, boolean z14, com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().zzb(new zzk(this, zzdqVar, str, str2, z14));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void initForTests(@NonNull Map map) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void initialize(IObjectWrapper iObjectWrapper, com.google.android.gms.internal.measurement.zzdz zzdzVar, long j14) throws IllegalStateException, RemoteException {
        zzic zzicVar = this.zza;
        if (zzicVar == null) {
            this.zza = zzic.zza((Context) Preconditions.checkNotNull((Context) ObjectWrapper.unwrap(iObjectWrapper)), zzdzVar, Long.valueOf(j14));
        } else {
            zzicVar.zzj().zzr().zza("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void isDataCollectionEnabled(com.google.android.gms.internal.measurement.zzdq zzdqVar) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzl().zzb(new zzo(this, zzdqVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z14, boolean z15, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(str, str2, bundle, z14, z15, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.internal.measurement.zzdq zzdqVar, long j14) throws IllegalStateException, RemoteException {
        zza();
        Preconditions.checkNotEmpty(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.zza.zzl().zzb(new zzl(this, zzdqVar, new zzbl(str2, new zzbg(bundle), "app", j14), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void logHealthData(int i14, @NonNull String str, @NonNull IObjectWrapper iObjectWrapper, @NonNull IObjectWrapper iObjectWrapper2, @NonNull IObjectWrapper iObjectWrapper3) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzj().zza(i14, true, false, str, iObjectWrapper == null ? null : ObjectWrapper.unwrap(iObjectWrapper), iObjectWrapper2 == null ? null : ObjectWrapper.unwrap(iObjectWrapper2), iObjectWrapper3 != null ? ObjectWrapper.unwrap(iObjectWrapper3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityCreated(@NonNull IObjectWrapper iObjectWrapper, @NonNull Bundle bundle, long j14) throws RemoteException {
        zza();
        onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), bundle, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, Bundle bundle, long j14) {
        zza();
        zzll zzllVarZzad = this.zza.zzp().zzad();
        if (zzllVarZzad != null) {
            this.zza.zzp().zzar();
            zzllVarZzad.zza(zzebVar, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityDestroyed(@NonNull IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        zza();
        onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, long j14) throws RemoteException {
        zza();
        zzll zzllVarZzad = this.zza.zzp().zzad();
        if (zzllVarZzad != null) {
            this.zza.zzp().zzar();
            zzllVarZzad.zza(zzebVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityPaused(@NonNull IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        zza();
        onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, long j14) throws RemoteException {
        zza();
        zzll zzllVarZzad = this.zza.zzp().zzad();
        if (zzllVarZzad != null) {
            this.zza.zzp().zzar();
            zzllVarZzad.zzb(zzebVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityResumed(@NonNull IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        zza();
        onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, long j14) throws RemoteException {
        zza();
        zzll zzllVarZzad = this.zza.zzp().zzad();
        if (zzllVarZzad != null) {
            this.zza.zzp().zzar();
            zzllVarZzad.zzc(zzebVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, com.google.android.gms.internal.measurement.zzdq zzdqVar, long j14) throws IllegalStateException, RemoteException {
        zza();
        onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), zzdqVar, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, com.google.android.gms.internal.measurement.zzdq zzdqVar, long j14) throws IllegalStateException, RemoteException {
        zza();
        zzll zzllVarZzad = this.zza.zzp().zzad();
        Bundle bundle = new Bundle();
        if (zzllVarZzad != null) {
            this.zza.zzp().zzar();
            zzllVarZzad.zzb(zzebVar, bundle);
        }
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e14) {
            this.zza.zzj().zzr().zza("Error returning bundle value to wrapper", e14);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStarted(@NonNull IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        zza();
        onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, long j14) throws RemoteException {
        zza();
        if (this.zza.zzp().zzad() != null) {
            this.zza.zzp().zzar();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStopped(@NonNull IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        zza();
        onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, long j14) throws RemoteException {
        zza();
        if (this.zza.zzp().zzad() != null) {
            this.zza.zzp().zzar();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void performAction(Bundle bundle, com.google.android.gms.internal.measurement.zzdq zzdqVar, long j14) throws RemoteException {
        zza();
        zzdqVar.zza(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.zzdw zzdwVar) throws IllegalStateException, RemoteException {
        zzjt zzbVar;
        zza();
        synchronized (this.zzb) {
            try {
                zzbVar = this.zzb.get(Integer.valueOf(zzdwVar.zza()));
                if (zzbVar == null) {
                    zzbVar = new zzb(zzdwVar);
                    this.zzb.put(Integer.valueOf(zzdwVar.zza()), zzbVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.zza.zzp().zza(zzbVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void resetAnalyticsData(long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void retrieveAndUploadBatches(final com.google.android.gms.internal.measurement.zzdr zzdrVar) throws IllegalStateException {
        zza();
        if (this.zza.zzf().zzf(null, zzbn.zzcl)) {
            this.zza.zzp().zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzj
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    AppMeasurementDynamiteService.$r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(this.zza, zzdrVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j14) throws IllegalStateException, RemoteException {
        zza();
        if (bundle == null) {
            this.zza.zzj().zzg().zza("Conditional user property must not be null");
        } else {
            this.zza.zzp().zza(bundle, j14);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setConsent(@NonNull Bundle bundle, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zzb(bundle, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setConsentThirdParty(@NonNull Bundle bundle, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zzc(bundle, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setCurrentScreen(@NonNull IObjectWrapper iObjectWrapper, @NonNull String str, @NonNull String str2, long j14) throws IllegalStateException, RemoteException {
        zza();
        setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb.zza((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(iObjectWrapper))), str, str2, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb zzebVar, String str, String str2, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzs().zza(zzebVar, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setDataCollectionEnabled(boolean z14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zzc(z14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setDefaultEventParameters(@NonNull Bundle bundle) throws IllegalStateException {
        zza();
        this.zza.zzp().zzb(bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setEventInterceptor(com.google.android.gms.internal.measurement.zzdw zzdwVar) throws IllegalStateException, RemoteException {
        zza();
        zza zzaVar = new zza(zzdwVar);
        if (this.zza.zzl().zzm()) {
            this.zza.zzp().zza(zzaVar);
        } else {
            this.zza.zzl().zzb(new zzn(this, zzaVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.zzdx zzdxVar) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setMeasurementEnabled(boolean z14, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(Boolean.valueOf(z14));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setMinimumSessionDuration(long j14) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setSessionTimeoutDuration(long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zzd(j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setSgtmDebugInfo(@NonNull Intent intent) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(intent);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setUserId(@NonNull String str, long j14) throws IllegalStateException, RemoteException {
        zza();
        this.zza.zzp().zza(str, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull IObjectWrapper iObjectWrapper, boolean z14, long j14) throws IllegalStateException, SecurityException, RemoteException {
        zza();
        this.zza.zzp().zza(str, str2, ObjectWrapper.unwrap(iObjectWrapper), z14, j14);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.zzdw zzdwVar) throws IllegalStateException, RemoteException {
        zzjt zzjtVarRemove;
        zza();
        synchronized (this.zzb) {
            zzjtVarRemove = this.zzb.remove(Integer.valueOf(zzdwVar.zza()));
        }
        if (zzjtVarRemove == null) {
            zzjtVarRemove = new zzb(zzdwVar);
        }
        this.zza.zzp().zzb(zzjtVarRemove);
    }

    private final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, String str) throws IllegalStateException {
        zza();
        this.zza.zzv().zza(zzdqVar, str);
    }
}
