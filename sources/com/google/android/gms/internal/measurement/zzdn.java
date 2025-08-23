package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzdn extends zzbu implements zzdl {
    public zzdn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void beginAdUnitExposure(String str, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeLong(j14);
        zzb(23, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, bundle);
        zzb(9, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void clearMeasurementEnabled(long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeLong(j14);
        zzb(43, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void endAdUnitExposure(String str, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeLong(j14);
        zzb(24, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void generateEventId(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(22, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getAppInstanceId(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(20, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getCachedAppInstanceId(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(19, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getConditionalUserProperties(String str, String str2, zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(10, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getCurrentScreenClass(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(17, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getCurrentScreenName(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(16, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getGmpAppId(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(21, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getMaxUserProperties(String str, zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(6, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getSessionId(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(46, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getTestFlag(zzdq zzdqVar, int i14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        parcelM49775b_.writeInt(i14);
        zzb(38, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void getUserProperties(String str, String str2, boolean z14, zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, z14);
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(5, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void initForTests(Map map) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeMap(map);
        zzb(37, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void initialize(IObjectWrapper iObjectWrapper, zzdz zzdzVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        zzbw.zza(parcelM49775b_, zzdzVar);
        parcelM49775b_.writeLong(j14);
        zzb(1, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void isDataCollectionEnabled(zzdq zzdqVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdqVar);
        zzb(40, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void logEvent(String str, String str2, Bundle bundle, boolean z14, boolean z15, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, bundle);
        zzbw.zza(parcelM49775b_, z14);
        zzbw.zza(parcelM49775b_, z15);
        parcelM49775b_.writeLong(j14);
        zzb(2, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void logEventAndBundle(String str, String str2, Bundle bundle, zzdq zzdqVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, bundle);
        zzbw.zza(parcelM49775b_, zzdqVar);
        parcelM49775b_.writeLong(j14);
        zzb(3, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void logHealthData(int i14, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeInt(i14);
        parcelM49775b_.writeString(str);
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        zzbw.zza(parcelM49775b_, iObjectWrapper2);
        zzbw.zza(parcelM49775b_, iObjectWrapper3);
        zzb(33, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        zzbw.zza(parcelM49775b_, bundle);
        parcelM49775b_.writeLong(j14);
        zzb(27, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityCreatedByScionActivityInfo(zzeb zzebVar, Bundle bundle, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        zzbw.zza(parcelM49775b_, bundle);
        parcelM49775b_.writeLong(j14);
        zzb(53, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        parcelM49775b_.writeLong(j14);
        zzb(28, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityDestroyedByScionActivityInfo(zzeb zzebVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        parcelM49775b_.writeLong(j14);
        zzb(54, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityPaused(IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        parcelM49775b_.writeLong(j14);
        zzb(29, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityPausedByScionActivityInfo(zzeb zzebVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        parcelM49775b_.writeLong(j14);
        zzb(55, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityResumed(IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        parcelM49775b_.writeLong(j14);
        zzb(30, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityResumedByScionActivityInfo(zzeb zzebVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        parcelM49775b_.writeLong(j14);
        zzb(56, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzdq zzdqVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        zzbw.zza(parcelM49775b_, zzdqVar);
        parcelM49775b_.writeLong(j14);
        zzb(31, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzeb zzebVar, zzdq zzdqVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        zzbw.zza(parcelM49775b_, zzdqVar);
        parcelM49775b_.writeLong(j14);
        zzb(57, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityStarted(IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        parcelM49775b_.writeLong(j14);
        zzb(25, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityStartedByScionActivityInfo(zzeb zzebVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        parcelM49775b_.writeLong(j14);
        zzb(51, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityStopped(IObjectWrapper iObjectWrapper, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        parcelM49775b_.writeLong(j14);
        zzb(26, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void onActivityStoppedByScionActivityInfo(zzeb zzebVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        parcelM49775b_.writeLong(j14);
        zzb(52, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void performAction(Bundle bundle, zzdq zzdqVar, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, bundle);
        zzbw.zza(parcelM49775b_, zzdqVar);
        parcelM49775b_.writeLong(j14);
        zzb(32, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void registerOnMeasurementEventListener(zzdw zzdwVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdwVar);
        zzb(35, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void resetAnalyticsData(long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeLong(j14);
        zzb(12, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void retrieveAndUploadBatches(zzdr zzdrVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdrVar);
        zzb(58, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setConditionalUserProperty(Bundle bundle, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, bundle);
        parcelM49775b_.writeLong(j14);
        zzb(8, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setConsent(Bundle bundle, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, bundle);
        parcelM49775b_.writeLong(j14);
        zzb(44, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setConsentThirdParty(Bundle bundle, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, bundle);
        parcelM49775b_.writeLong(j14);
        zzb(45, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        parcelM49775b_.writeLong(j14);
        zzb(15, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setCurrentScreenByScionActivityInfo(zzeb zzebVar, String str, String str2, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzebVar);
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        parcelM49775b_.writeLong(j14);
        zzb(50, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setDataCollectionEnabled(boolean z14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, z14);
        zzb(39, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setDefaultEventParameters(Bundle bundle) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, bundle);
        zzb(42, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setEventInterceptor(zzdw zzdwVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdwVar);
        zzb(34, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setInstanceIdProvider(zzdx zzdxVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdxVar);
        zzb(18, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setMeasurementEnabled(boolean z14, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, z14);
        parcelM49775b_.writeLong(j14);
        zzb(11, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setMinimumSessionDuration(long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeLong(j14);
        zzb(13, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setSessionTimeoutDuration(long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeLong(j14);
        zzb(14, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setSgtmDebugInfo(Intent intent) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, intent);
        zzb(48, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setUserId(String str, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeLong(j14);
        zzb(7, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z14, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, iObjectWrapper);
        zzbw.zza(parcelM49775b_, z14);
        parcelM49775b_.writeLong(j14);
        zzb(4, parcelM49775b_);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public final void unregisterOnMeasurementEventListener(zzdw zzdwVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        zzbw.zza(parcelM49775b_, zzdwVar);
        zzb(36, parcelM49775b_);
    }
}
