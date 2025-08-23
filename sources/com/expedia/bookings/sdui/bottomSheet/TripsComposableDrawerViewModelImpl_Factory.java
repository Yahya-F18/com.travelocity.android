package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.sdui.factory.TripsDrawerFactory;
import xs3.C83961b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsComposableDrawerViewModelImpl_Factory implements InterfaceC86007c<TripsComposableDrawerViewModelImpl> {
    private final InterfaceC83974a<TripsDrawerActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<C83961b> compositeDisposableProvider;
    private final InterfaceC83974a<EGNetworkStatusProvider> networkStatusProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripsDrawerActionObserver> tripsDrawerActionObserverProvider;
    private final InterfaceC83974a<TripsDrawerFactory> tripsDrawerFactoryProvider;
    private final InterfaceC83974a<TripsSnackbarViewModelFactory> tripsSnackbarViewModelFactoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public TripsComposableDrawerViewModelImpl_Factory(InterfaceC83974a<TripsDrawerActionObserver> interfaceC83974a, InterfaceC83974a<TripsDrawerFactory> interfaceC83974a2, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<TripsDrawerActionHandler> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<C83961b> interfaceC83974a7, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a8, InterfaceC83974a<AnalyticsLogger> interfaceC83974a9) {
        this.tripsDrawerActionObserverProvider = interfaceC83974a;
        this.tripsDrawerFactoryProvider = interfaceC83974a2;
        this.networkStatusProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.actionHandlerProvider = interfaceC83974a5;
        this.userLoginStateChangeListenerProvider = interfaceC83974a6;
        this.compositeDisposableProvider = interfaceC83974a7;
        this.tripsSnackbarViewModelFactoryProvider = interfaceC83974a8;
        this.analyticsLoggerProvider = interfaceC83974a9;
    }

    public static TripsComposableDrawerViewModelImpl_Factory create(InterfaceC83974a<TripsDrawerActionObserver> interfaceC83974a, InterfaceC83974a<TripsDrawerFactory> interfaceC83974a2, InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<TripsDrawerActionHandler> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<C83961b> interfaceC83974a7, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a8, InterfaceC83974a<AnalyticsLogger> interfaceC83974a9) {
        return new TripsComposableDrawerViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static TripsComposableDrawerViewModelImpl newInstance(TripsDrawerActionObserver tripsDrawerActionObserver, TripsDrawerFactory tripsDrawerFactory, EGNetworkStatusProvider eGNetworkStatusProvider, StringSource stringSource, TripsDrawerActionHandler tripsDrawerActionHandler, UserLoginStateChangeListener userLoginStateChangeListener, C83961b c83961b, TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, AnalyticsLogger analyticsLogger) {
        return new TripsComposableDrawerViewModelImpl(tripsDrawerActionObserver, tripsDrawerFactory, eGNetworkStatusProvider, stringSource, tripsDrawerActionHandler, userLoginStateChangeListener, c83961b, tripsSnackbarViewModelFactory, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripsComposableDrawerViewModelImpl get() {
        return newInstance(this.tripsDrawerActionObserverProvider.get(), this.tripsDrawerFactoryProvider.get(), this.networkStatusProvider.get(), this.stringSourceProvider.get(), this.actionHandlerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.compositeDisposableProvider.get(), this.tripsSnackbarViewModelFactoryProvider.get(), this.analyticsLoggerProvider.get());
    }
}
