package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.PinConfig;
import java.util.HashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public abstract class zzdo extends zzbx implements zzdl {
    public zzdo() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static zzdl asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof zzdl ? (zzdl) iInterfaceQueryLocalInterface : new zzdn(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        zzdq zzdsVar = null;
        zzdr zzdtVar = null;
        zzdq zzdsVar2 = null;
        zzdq zzdsVar3 = null;
        zzdq zzdsVar4 = null;
        zzdq zzdsVar5 = null;
        zzdw zzdyVar = null;
        zzdw zzdyVar2 = null;
        zzdw zzdyVar3 = null;
        zzdq zzdsVar6 = null;
        zzdq zzdsVar7 = null;
        zzdq zzdsVar8 = null;
        zzdq zzdsVar9 = null;
        zzdq zzdsVar10 = null;
        zzdq zzdsVar11 = null;
        zzdx zzeaVar = null;
        zzdq zzdsVar12 = null;
        zzdq zzdsVar13 = null;
        zzdq zzdsVar14 = null;
        zzdq zzdsVar15 = null;
        zzdq zzdsVar16 = null;
        switch (i14) {
            case 1:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzdz zzdzVar = (zzdz) zzbw.zza(parcel, zzdz.CREATOR);
                long j14 = parcel.readLong();
                zzbw.zzb(parcel);
                initialize(iObjectWrapperAsInterface, zzdzVar, j14);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                boolean zZzc = zzbw.zzc(parcel);
                boolean zZzc2 = zzbw.zzc(parcel);
                long j15 = parcel.readLong();
                zzbw.zzb(parcel);
                logEvent(string, string2, bundle, zZzc, zZzc2, j15);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar = iInterfaceQueryLocalInterface instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface : new zzds(strongBinder);
                }
                long j16 = parcel.readLong();
                zzbw.zzb(parcel);
                logEventAndBundle(string3, string4, bundle2, zzdsVar, j16);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                boolean zZzc3 = zzbw.zzc(parcel);
                long j17 = parcel.readLong();
                zzbw.zzb(parcel);
                setUserProperty(string5, string6, iObjectWrapperAsInterface2, zZzc3, j17);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zZzc4 = zzbw.zzc(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar16 = iInterfaceQueryLocalInterface2 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface2 : new zzds(strongBinder2);
                }
                zzbw.zzb(parcel);
                getUserProperties(string7, string8, zZzc4, zzdsVar16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar15 = iInterfaceQueryLocalInterface3 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface3 : new zzds(strongBinder3);
                }
                zzbw.zzb(parcel);
                getMaxUserProperties(string9, zzdsVar15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j18 = parcel.readLong();
                zzbw.zzb(parcel);
                setUserId(string10, j18);
                break;
            case 8:
                Bundle bundle3 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                long j19 = parcel.readLong();
                zzbw.zzb(parcel);
                setConditionalUserProperty(bundle3, j19);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzbw.zzb(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar14 = iInterfaceQueryLocalInterface4 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface4 : new zzds(strongBinder4);
                }
                zzbw.zzb(parcel);
                getConditionalUserProperties(string13, string14, zzdsVar14);
                break;
            case 11:
                boolean zZzc5 = zzbw.zzc(parcel);
                long j24 = parcel.readLong();
                zzbw.zzb(parcel);
                setMeasurementEnabled(zZzc5, j24);
                break;
            case 12:
                long j25 = parcel.readLong();
                zzbw.zzb(parcel);
                resetAnalyticsData(j25);
                break;
            case 13:
                long j26 = parcel.readLong();
                zzbw.zzb(parcel);
                setMinimumSessionDuration(j26);
                break;
            case 14:
                long j27 = parcel.readLong();
                zzbw.zzb(parcel);
                setSessionTimeoutDuration(j27);
                break;
            case 15:
                IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j28 = parcel.readLong();
                zzbw.zzb(parcel);
                setCurrentScreen(iObjectWrapperAsInterface3, string15, string16, j28);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar13 = iInterfaceQueryLocalInterface5 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface5 : new zzds(strongBinder5);
                }
                zzbw.zzb(parcel);
                getCurrentScreenName(zzdsVar13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar12 = iInterfaceQueryLocalInterface6 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface6 : new zzds(strongBinder6);
                }
                zzbw.zzb(parcel);
                getCurrentScreenClass(zzdsVar12);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    zzeaVar = iInterfaceQueryLocalInterface7 instanceof zzdx ? (zzdx) iInterfaceQueryLocalInterface7 : new zzea(strongBinder7);
                }
                zzbw.zzb(parcel);
                setInstanceIdProvider(zzeaVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar11 = iInterfaceQueryLocalInterface8 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface8 : new zzds(strongBinder8);
                }
                zzbw.zzb(parcel);
                getCachedAppInstanceId(zzdsVar11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar10 = iInterfaceQueryLocalInterface9 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface9 : new zzds(strongBinder9);
                }
                zzbw.zzb(parcel);
                getAppInstanceId(zzdsVar10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar9 = iInterfaceQueryLocalInterface10 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface10 : new zzds(strongBinder10);
                }
                zzbw.zzb(parcel);
                getGmpAppId(zzdsVar9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar8 = iInterfaceQueryLocalInterface11 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface11 : new zzds(strongBinder11);
                }
                zzbw.zzb(parcel);
                generateEventId(zzdsVar8);
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                String string17 = parcel.readString();
                long j29 = parcel.readLong();
                zzbw.zzb(parcel);
                beginAdUnitExposure(string17, j29);
                break;
            case 24:
                String string18 = parcel.readString();
                long j34 = parcel.readLong();
                zzbw.zzb(parcel);
                endAdUnitExposure(string18, j34);
                break;
            case 25:
                IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j35 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityStarted(iObjectWrapperAsInterface4, j35);
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j36 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityStopped(iObjectWrapperAsInterface5, j36);
                break;
            case 27:
                IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                long j37 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityCreated(iObjectWrapperAsInterface6, bundle5, j37);
                break;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j38 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityDestroyed(iObjectWrapperAsInterface7, j38);
                break;
            case 29:
                IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j39 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityPaused(iObjectWrapperAsInterface8, j39);
                break;
            case 30:
                IObjectWrapper iObjectWrapperAsInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j44 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityResumed(iObjectWrapperAsInterface9, j44);
                break;
            case 31:
                IObjectWrapper iObjectWrapperAsInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar7 = iInterfaceQueryLocalInterface12 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface12 : new zzds(strongBinder12);
                }
                long j45 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivitySaveInstanceState(iObjectWrapperAsInterface10, zzdsVar7, j45);
                break;
            case 32:
                Bundle bundle6 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar6 = iInterfaceQueryLocalInterface13 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface13 : new zzds(strongBinder13);
                }
                long j46 = parcel.readLong();
                zzbw.zzb(parcel);
                performAction(bundle6, zzdsVar6, j46);
                break;
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                int i16 = parcel.readInt();
                String string19 = parcel.readString();
                IObjectWrapper iObjectWrapperAsInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface13 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbw.zzb(parcel);
                logHealthData(i16, string19, iObjectWrapperAsInterface11, iObjectWrapperAsInterface12, iObjectWrapperAsInterface13);
                break;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzdyVar3 = iInterfaceQueryLocalInterface14 instanceof zzdw ? (zzdw) iInterfaceQueryLocalInterface14 : new zzdy(strongBinder14);
                }
                zzbw.zzb(parcel);
                setEventInterceptor(zzdyVar3);
                break;
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzdyVar2 = iInterfaceQueryLocalInterface15 instanceof zzdw ? (zzdw) iInterfaceQueryLocalInterface15 : new zzdy(strongBinder15);
                }
                zzbw.zzb(parcel);
                registerOnMeasurementEventListener(zzdyVar2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzdyVar = iInterfaceQueryLocalInterface16 instanceof zzdw ? (zzdw) iInterfaceQueryLocalInterface16 : new zzdy(strongBinder16);
                }
                zzbw.zzb(parcel);
                unregisterOnMeasurementEventListener(zzdyVar);
                break;
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                HashMap mapZza = zzbw.zza(parcel);
                zzbw.zzb(parcel);
                initForTests(mapZza);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar5 = iInterfaceQueryLocalInterface17 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface17 : new zzds(strongBinder17);
                }
                int i17 = parcel.readInt();
                zzbw.zzb(parcel);
                getTestFlag(zzdsVar5, i17);
                break;
            case 39:
                boolean zZzc6 = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                setDataCollectionEnabled(zZzc6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar4 = iInterfaceQueryLocalInterface18 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface18 : new zzds(strongBinder18);
                }
                zzbw.zzb(parcel);
                isDataCollectionEnabled(zzdsVar4);
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzbw.zzb(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j47 = parcel.readLong();
                zzbw.zzb(parcel);
                clearMeasurementEnabled(j47);
                break;
            case 44:
                Bundle bundle8 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                long j48 = parcel.readLong();
                zzbw.zzb(parcel);
                setConsent(bundle8, j48);
                break;
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                Bundle bundle9 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                long j49 = parcel.readLong();
                zzbw.zzb(parcel);
                setConsentThirdParty(bundle9, j49);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar3 = iInterfaceQueryLocalInterface19 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface19 : new zzds(strongBinder19);
                }
                zzbw.zzb(parcel);
                getSessionId(zzdsVar3);
                break;
            case 48:
                Intent intent = (Intent) zzbw.zza(parcel, Intent.CREATOR);
                zzbw.zzb(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                zzeb zzebVar = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j54 = parcel.readLong();
                zzbw.zzb(parcel);
                setCurrentScreenByScionActivityInfo(zzebVar, string20, string21, j54);
                break;
            case 51:
                zzeb zzebVar2 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                long j55 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityStartedByScionActivityInfo(zzebVar2, j55);
                break;
            case 52:
                zzeb zzebVar3 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                long j56 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityStoppedByScionActivityInfo(zzebVar3, j56);
                break;
            case 53:
                zzeb zzebVar4 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                Bundle bundle10 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                long j57 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityCreatedByScionActivityInfo(zzebVar4, bundle10, j57);
                break;
            case 54:
                zzeb zzebVar5 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                long j58 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityDestroyedByScionActivityInfo(zzebVar5, j58);
                break;
            case 55:
                zzeb zzebVar6 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                long j59 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityPausedByScionActivityInfo(zzebVar6, j59);
                break;
            case 56:
                zzeb zzebVar7 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                long j64 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivityResumedByScionActivityInfo(zzebVar7, j64);
                break;
            case 57:
                zzeb zzebVar8 = (zzeb) zzbw.zza(parcel, zzeb.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdsVar2 = iInterfaceQueryLocalInterface20 instanceof zzdq ? (zzdq) iInterfaceQueryLocalInterface20 : new zzds(strongBinder20);
                }
                long j65 = parcel.readLong();
                zzbw.zzb(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(zzebVar8, zzdsVar2, j65);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    zzdtVar = iInterfaceQueryLocalInterface21 instanceof zzdr ? (zzdr) iInterfaceQueryLocalInterface21 : new zzdt(strongBinder21);
                }
                zzbw.zzb(parcel);
                retrieveAndUploadBatches(zzdtVar);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
