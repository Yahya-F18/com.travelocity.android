package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideCustomerNotificationTrackingFactory */
/* loaded from: classes5.dex */
public final class C14724xf4b872fd implements InterfaceC86007c<CustomerNotificationTracking> {
    private final InterfaceC83974a<CustomerNotificationTrackingImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public C14724xf4b872fd(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<CustomerNotificationTrackingImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14724xf4b872fd create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<CustomerNotificationTrackingImpl> interfaceC83974a) {
        return new C14724xf4b872fd(flightsRateDetailsModule, interfaceC83974a);
    }

    public static CustomerNotificationTracking provideCustomerNotificationTracking(FlightsRateDetailsModule flightsRateDetailsModule, CustomerNotificationTrackingImpl customerNotificationTrackingImpl) {
        return (CustomerNotificationTracking) C86010f.m270122e(flightsRateDetailsModule.provideCustomerNotificationTracking(customerNotificationTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CustomerNotificationTracking get() {
        return provideCustomerNotificationTracking(this.module, this.implProvider.get());
    }
}
