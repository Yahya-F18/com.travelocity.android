package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsInlineNotificationBannerFactoryImpl_Factory implements InterfaceC86007c<TripsInlineNotificationBannerFactoryImpl> {
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;

    public TripsInlineNotificationBannerFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2) {
        this.tripsActionHandlerProvider = interfaceC83974a;
        this.tripsActionFactoryProvider = interfaceC83974a2;
    }

    public static TripsInlineNotificationBannerFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2) {
        return new TripsInlineNotificationBannerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsInlineNotificationBannerFactoryImpl newInstance(TripsActionHandler tripsActionHandler, TripsActionFactory tripsActionFactory) {
        return new TripsInlineNotificationBannerFactoryImpl(tripsActionHandler, tripsActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsInlineNotificationBannerFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get(), this.tripsActionFactoryProvider.get());
    }
}
