package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsSnackbarViewModelFactoryImpl_Factory implements InterfaceC86007c<TripsSnackbarViewModelFactoryImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> navEventProducerProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;

    public TripsSnackbarViewModelFactoryImpl_Factory(InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3) {
        this.navEventProducerProvider = interfaceC83974a;
        this.tripsActionFactoryProvider = interfaceC83974a2;
        this.analyticsLoggerProvider = interfaceC83974a3;
    }

    public static TripsSnackbarViewModelFactoryImpl_Factory create(InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3) {
        return new TripsSnackbarViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsSnackbarViewModelFactoryImpl newInstance(TripsNavigationEventProducer tripsNavigationEventProducer, TripsActionFactory tripsActionFactory, AnalyticsLogger analyticsLogger) {
        return new TripsSnackbarViewModelFactoryImpl(tripsNavigationEventProducer, tripsActionFactory, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripsSnackbarViewModelFactoryImpl get() {
        return newInstance(this.navEventProducerProvider.get(), this.tripsActionFactoryProvider.get(), this.analyticsLoggerProvider.get());
    }
}
