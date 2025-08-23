package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.tracking.helpers.TrackingProviders;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeTrackingImpl_Factory implements InterfaceC86007c<UISPrimeTrackingImpl> {
    private final InterfaceC83974a<AbacusResponse> abacusResponseProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<TrackingProviders> trackingBuilderProvider;
    private final InterfaceC83974a<UserDataProvider> userDataProvider;

    public UISPrimeTrackingImpl_Factory(InterfaceC83974a<TrackingProviders> interfaceC83974a, InterfaceC83974a<AbacusResponse> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<UserDataProvider> interfaceC83974a5) {
        this.trackingBuilderProvider = interfaceC83974a;
        this.abacusResponseProvider = interfaceC83974a2;
        this.deviceUserAgentIdProvider = interfaceC83974a3;
        this.nonFatalLoggerProvider = interfaceC83974a4;
        this.userDataProvider = interfaceC83974a5;
    }

    public static UISPrimeTrackingImpl_Factory create(InterfaceC83974a<TrackingProviders> interfaceC83974a, InterfaceC83974a<AbacusResponse> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<NonFatalLogger> interfaceC83974a4, InterfaceC83974a<UserDataProvider> interfaceC83974a5) {
        return new UISPrimeTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static UISPrimeTrackingImpl newInstance(TrackingProviders trackingProviders, AbacusResponse abacusResponse, DeviceUserAgentIdProvider deviceUserAgentIdProvider, NonFatalLogger nonFatalLogger, UserDataProvider userDataProvider) {
        return new UISPrimeTrackingImpl(trackingProviders, abacusResponse, deviceUserAgentIdProvider, nonFatalLogger, userDataProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeTrackingImpl get() {
        return newInstance(this.trackingBuilderProvider.get(), this.abacusResponseProvider.get(), this.deviceUserAgentIdProvider.get(), this.nonFatalLoggerProvider.get(), this.userDataProvider.get());
    }
}
