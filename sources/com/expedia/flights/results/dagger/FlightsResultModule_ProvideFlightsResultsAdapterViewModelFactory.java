package com.expedia.flights.results.dagger;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvideFlightsResultsAdapterViewModelFactory implements InterfaceC86007c<FlightsResultsAdapterManager> {
    private final InterfaceC83974a<CustomerNotificationTracking> customerNotificationTrackingProvider;
    private final InterfaceC83974a<FlightsResultsTrackingProvider> flightsResultsTrackingProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<FlightsPriceAlertTracking> priceAlertTrackingProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<C78331a<Boolean>> upsellSliceMonitorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public FlightsResultModule_ProvideFlightsResultsAdapterViewModelFactory(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<C78331a<Boolean>> interfaceC83974a7, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9) {
        this.module = flightsResultModule;
        this.flightsResultsTrackingProvider = interfaceC83974a;
        this.customerNotificationTrackingProvider = interfaceC83974a2;
        this.sharedViewModelProvider = interfaceC83974a3;
        this.priceAlertTrackingProvider = interfaceC83974a4;
        this.userStateProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
        this.upsellSliceMonitorProvider = interfaceC83974a7;
        this.pageIdentityProvider = interfaceC83974a8;
        this.userLoginStateChangeListenerProvider = interfaceC83974a9;
    }

    public static FlightsResultModule_ProvideFlightsResultsAdapterViewModelFactory create(FlightsResultModule flightsResultModule, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<C78331a<Boolean>> interfaceC83974a7, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9) {
        return new FlightsResultModule_ProvideFlightsResultsAdapterViewModelFactory(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static FlightsResultsAdapterManager provideFlightsResultsAdapterViewModel(FlightsResultModule flightsResultModule, FlightsResultsTrackingProvider flightsResultsTrackingProvider, CustomerNotificationTracking customerNotificationTracking, FlightsSharedViewModel flightsSharedViewModel, FlightsPriceAlertTracking flightsPriceAlertTracking, UserState userState, TnLEvaluator tnLEvaluator, C78331a<Boolean> c78331a, FlightsPageIdentityProvider flightsPageIdentityProvider, UserLoginStateChangeListener userLoginStateChangeListener) {
        return (FlightsResultsAdapterManager) C86010f.m270122e(flightsResultModule.provideFlightsResultsAdapterViewModel(flightsResultsTrackingProvider, customerNotificationTracking, flightsSharedViewModel, flightsPriceAlertTracking, userState, tnLEvaluator, c78331a, flightsPageIdentityProvider, userLoginStateChangeListener));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultsAdapterManager get() {
        return provideFlightsResultsAdapterViewModel(this.module, this.flightsResultsTrackingProvider.get(), this.customerNotificationTrackingProvider.get(), this.sharedViewModelProvider.get(), this.priceAlertTrackingProvider.get(), this.userStateProvider.get(), this.tnLEvaluatorProvider.get(), this.upsellSliceMonitorProvider.get(), this.pageIdentityProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
