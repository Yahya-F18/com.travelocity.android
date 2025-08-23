package com.expedia.bookings.dagger;

import com.expedia.bookings.tracking.CustomerNotificationTracking;
import com.expedia.bookings.tracking.TripsCustomerNotificationTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideCustomerNotificationTrackingFactory implements InterfaceC86007c<CustomerNotificationTracking> {
    private final TripModule module;
    private final InterfaceC83974a<TripsCustomerNotificationTracking> trackerProvider;

    public TripModule_ProvideCustomerNotificationTrackingFactory(TripModule tripModule, InterfaceC83974a<TripsCustomerNotificationTracking> interfaceC83974a) {
        this.module = tripModule;
        this.trackerProvider = interfaceC83974a;
    }

    public static TripModule_ProvideCustomerNotificationTrackingFactory create(TripModule tripModule, InterfaceC83974a<TripsCustomerNotificationTracking> interfaceC83974a) {
        return new TripModule_ProvideCustomerNotificationTrackingFactory(tripModule, interfaceC83974a);
    }

    public static CustomerNotificationTracking provideCustomerNotificationTracking(TripModule tripModule, TripsCustomerNotificationTracking tripsCustomerNotificationTracking) {
        return (CustomerNotificationTracking) C86010f.m270122e(tripModule.provideCustomerNotificationTracking(tripsCustomerNotificationTracking));
    }

    @Override // xt3.InterfaceC83974a
    public CustomerNotificationTracking get() {
        return provideCustomerNotificationTracking(this.module, this.trackerProvider.get());
    }
}
