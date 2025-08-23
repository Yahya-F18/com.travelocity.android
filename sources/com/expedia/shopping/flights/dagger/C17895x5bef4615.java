package com.expedia.shopping.flights.dagger;

import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsNetworkDataSource;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsCustomerNotificationsRepository$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17895x5bef4615 implements InterfaceC86007c<FlightsCustomerNotificationsRepository> {
    private final InterfaceC83974a<FlightsCustomerNotificationsNetworkDataSource> networkDataSourceProvider;

    public C17895x5bef4615(InterfaceC83974a<FlightsCustomerNotificationsNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C17895x5bef4615 create(InterfaceC83974a<FlightsCustomerNotificationsNetworkDataSource> interfaceC83974a) {
        return new C17895x5bef4615(interfaceC83974a);
    }

    /* renamed from: provideFlightsCustomerNotificationsRepository$project_travelocityRelease */
    public static FlightsCustomerNotificationsRepository m45291xe443bf1f(FlightsCustomerNotificationsNetworkDataSource flightsCustomerNotificationsNetworkDataSource) {
        return (FlightsCustomerNotificationsRepository) C86010f.m270122e(FlightModule.INSTANCE.m45283xe443bf1f(flightsCustomerNotificationsNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCustomerNotificationsRepository get() {
        return m45291xe443bf1f(this.networkDataSourceProvider.get());
    }
}
