package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnsCourierProvider_Factory implements InterfaceC86007c<TnsCourierProvider> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleProvider;

    public TnsCourierProvider_Factory(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3) {
        this.firebaseTokenKeeperProvider = interfaceC83974a;
        this.pointOfSaleProvider = interfaceC83974a2;
        this.duaidProvider = interfaceC83974a3;
    }

    public static TnsCourierProvider_Factory create(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3) {
        return new TnsCourierProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TnsCourierProvider newInstance(FirebaseTokenKeeper firebaseTokenKeeper, PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new TnsCourierProvider(firebaseTokenKeeper, pointOfSaleSource, deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TnsCourierProvider get() {
        return newInstance(this.firebaseTokenKeeperProvider.get(), this.pointOfSaleProvider.get(), this.duaidProvider.get());
    }
}
