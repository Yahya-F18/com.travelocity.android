package com.expedia.flights.results.recyclerView;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultsAdapterManagerImpl_Factory implements InterfaceC86007c<FlightsResultsAdapterManagerImpl> {
    private final InterfaceC83974a<CustomerNotificationTracking> customerNotificationTrackingProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<FlightsPriceAlertTracking> priceAlertTrackingProvider;
    private final InterfaceC83974a<FlightsResultsTrackingProvider> resultsTrackingProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<C78331a<Boolean>> upsellSliceMonitorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public FlightsResultsAdapterManagerImpl_Factory(InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<C78331a<Boolean>> interfaceC83974a7, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9) {
        this.resultsTrackingProvider = interfaceC83974a;
        this.customerNotificationTrackingProvider = interfaceC83974a2;
        this.sharedViewModelProvider = interfaceC83974a3;
        this.priceAlertTrackingProvider = interfaceC83974a4;
        this.userStateProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
        this.upsellSliceMonitorProvider = interfaceC83974a7;
        this.pageIdentityProvider = interfaceC83974a8;
        this.userLoginStateChangeListenerProvider = interfaceC83974a9;
    }

    public static FlightsResultsAdapterManagerImpl_Factory create(InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a, InterfaceC83974a<CustomerNotificationTracking> interfaceC83974a2, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a3, InterfaceC83974a<FlightsPriceAlertTracking> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<C78331a<Boolean>> interfaceC83974a7, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a8, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a9) {
        return new FlightsResultsAdapterManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static FlightsResultsAdapterManagerImpl newInstance(FlightsResultsTrackingProvider flightsResultsTrackingProvider, CustomerNotificationTracking customerNotificationTracking, FlightsSharedViewModel flightsSharedViewModel, FlightsPriceAlertTracking flightsPriceAlertTracking, UserState userState, TnLEvaluator tnLEvaluator, C78331a<Boolean> c78331a, FlightsPageIdentityProvider flightsPageIdentityProvider, UserLoginStateChangeListener userLoginStateChangeListener) {
        return new FlightsResultsAdapterManagerImpl(flightsResultsTrackingProvider, customerNotificationTracking, flightsSharedViewModel, flightsPriceAlertTracking, userState, tnLEvaluator, c78331a, flightsPageIdentityProvider, userLoginStateChangeListener);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultsAdapterManagerImpl get() {
        return newInstance(this.resultsTrackingProvider.get(), this.customerNotificationTrackingProvider.get(), this.sharedViewModelProvider.get(), this.priceAlertTrackingProvider.get(), this.userStateProvider.get(), this.tnLEvaluatorProvider.get(), this.upsellSliceMonitorProvider.get(), this.pageIdentityProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
