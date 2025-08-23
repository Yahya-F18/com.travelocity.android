package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CrashlyticsUtils_Factory implements InterfaceC86007c<CrashlyticsUtils> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> crashlyticsLoggerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public CrashlyticsUtils_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a3, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a4) {
        this.duaidProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.firebaseTokenKeeperProvider = interfaceC83974a3;
        this.crashlyticsLoggerProvider = interfaceC83974a4;
    }

    public static CrashlyticsUtils_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a3, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a4) {
        return new CrashlyticsUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CrashlyticsUtils newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider, PointOfSaleSource pointOfSaleSource, FirebaseTokenKeeper firebaseTokenKeeper, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return new CrashlyticsUtils(deviceUserAgentIdProvider, pointOfSaleSource, firebaseTokenKeeper, firebaseCrashlyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CrashlyticsUtils get() {
        return newInstance(this.duaidProvider.get(), this.pointOfSaleSourceProvider.get(), this.firebaseTokenKeeperProvider.get(), this.crashlyticsLoggerProvider.get());
    }
}
