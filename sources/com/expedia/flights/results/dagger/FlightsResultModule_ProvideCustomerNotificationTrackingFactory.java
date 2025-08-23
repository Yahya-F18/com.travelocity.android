package com.expedia.flights.results.dagger;

import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideCustomerNotificationTrackingFactory implements InterfaceC86007c<CustomerNotificationTracking> {
    private final InterfaceC83974a<CustomerNotificationTrackingImpl> implProvider;
    private final FlightsResultModule module;

    public FlightsResultModule_ProvideCustomerNotificationTrackingFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<CustomerNotificationTrackingImpl> interfaceC83974a) {
        this.module = flightsResultModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightsResultModule_ProvideCustomerNotificationTrackingFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<CustomerNotificationTrackingImpl> interfaceC83974a) {
        return new FlightsResultModule_ProvideCustomerNotificationTrackingFactory(flightsResultModule, interfaceC83974a);
    }

    public static CustomerNotificationTracking provideCustomerNotificationTracking(FlightsResultModule flightsResultModule, CustomerNotificationTrackingImpl customerNotificationTrackingImpl) {
        return (CustomerNotificationTracking) C86010f.m270122e(flightsResultModule.provideCustomerNotificationTracking(customerNotificationTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CustomerNotificationTracking get() {
        return provideCustomerNotificationTracking(this.module, this.implProvider.get());
    }
}
