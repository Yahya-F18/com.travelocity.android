package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.factory.SDUIEmptyStateUIFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsRecentSearchesFactoryImpl_Factory implements InterfaceC86007c<SDUITripsRecentSearchesFactoryImpl> {
    private final InterfaceC83974a<SDUITripsActionListFactory> actionListFactoryProvider;
    private final InterfaceC83974a<SDUIEmptyStateUIFactory> emptyStateUIFactoryProvider;

    public SDUITripsRecentSearchesFactoryImpl_Factory(InterfaceC83974a<SDUITripsActionListFactory> interfaceC83974a, InterfaceC83974a<SDUIEmptyStateUIFactory> interfaceC83974a2) {
        this.actionListFactoryProvider = interfaceC83974a;
        this.emptyStateUIFactoryProvider = interfaceC83974a2;
    }

    public static SDUITripsRecentSearchesFactoryImpl_Factory create(InterfaceC83974a<SDUITripsActionListFactory> interfaceC83974a, InterfaceC83974a<SDUIEmptyStateUIFactory> interfaceC83974a2) {
        return new SDUITripsRecentSearchesFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITripsRecentSearchesFactoryImpl newInstance(SDUITripsActionListFactory sDUITripsActionListFactory, SDUIEmptyStateUIFactory sDUIEmptyStateUIFactory) {
        return new SDUITripsRecentSearchesFactoryImpl(sDUITripsActionListFactory, sDUIEmptyStateUIFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsRecentSearchesFactoryImpl get() {
        return newInstance(this.actionListFactoryProvider.get(), this.emptyStateUIFactoryProvider.get());
    }
}
