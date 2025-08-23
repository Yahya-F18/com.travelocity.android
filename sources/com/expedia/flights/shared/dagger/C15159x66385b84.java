package com.expedia.flights.shared.dagger;

import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsNetworkDataSource;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsCustomerNotificationsRepositoryFactory */
/* loaded from: classes5.dex */
public final class C15159x66385b84 implements InterfaceC86007c<FlightsCustomerNotificationsRepository> {
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<FlightsCustomerNotificationsNetworkDataSource> networkDataSourceProvider;

    public C15159x66385b84(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightsCustomerNotificationsNetworkDataSource> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C15159x66385b84 create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<FlightsCustomerNotificationsNetworkDataSource> interfaceC83974a) {
        return new C15159x66385b84(flightsLibSharedModule, interfaceC83974a);
    }

    public static FlightsCustomerNotificationsRepository provideFlightsCustomerNotificationsRepository(FlightsLibSharedModule flightsLibSharedModule, FlightsCustomerNotificationsNetworkDataSource flightsCustomerNotificationsNetworkDataSource) {
        return (FlightsCustomerNotificationsRepository) C86010f.m270122e(flightsLibSharedModule.provideFlightsCustomerNotificationsRepository(flightsCustomerNotificationsNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCustomerNotificationsRepository get() {
        return provideFlightsCustomerNotificationsRepository(this.module, this.networkDataSourceProvider.get());
    }
}
