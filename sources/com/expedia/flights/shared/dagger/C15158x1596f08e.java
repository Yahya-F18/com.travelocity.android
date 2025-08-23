package com.expedia.flights.shared.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideFlightsCustomerNotificationNetworkDataSourceFactory */
/* loaded from: classes5.dex */
public final class C15158x1596f08e implements InterfaceC86007c<FlightsCustomerNotificationsNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C15158x1596f08e(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.module = flightsLibSharedModule;
        this.clientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
    }

    public static C15158x1596f08e create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new C15158x1596f08e(flightsLibSharedModule, interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsCustomerNotificationsNetworkDataSource provideFlightsCustomerNotificationNetworkDataSource(FlightsLibSharedModule flightsLibSharedModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return (FlightsCustomerNotificationsNetworkDataSource) C86010f.m270122e(flightsLibSharedModule.provideFlightsCustomerNotificationNetworkDataSource(c43325c, rx3ApolloSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCustomerNotificationsNetworkDataSource get() {
        return provideFlightsCustomerNotificationNetworkDataSource(this.module, this.clientProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
