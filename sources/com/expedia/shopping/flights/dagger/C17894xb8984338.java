package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsNetworkDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightsCustomerNotificationNetworkDataSourceFactory */
/* loaded from: classes6.dex */
public final class C17894xb8984338 implements InterfaceC86007c<FlightsCustomerNotificationsNetworkDataSource> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public C17894xb8984338(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
    }

    public static C17894xb8984338 create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new C17894xb8984338(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsCustomerNotificationsNetworkDataSource provideFlightsCustomerNotificationNetworkDataSource(C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return (FlightsCustomerNotificationsNetworkDataSource) C86010f.m270122e(FlightModule.INSTANCE.provideFlightsCustomerNotificationNetworkDataSource(c43325c, rx3ApolloSource));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCustomerNotificationsNetworkDataSource get() {
        return provideFlightsCustomerNotificationNetworkDataSource(this.clientProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
