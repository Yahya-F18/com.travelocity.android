package com.expedia.bookings.itin.confirmation.flight;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinConfirmationPricingRewardsLinkViewModelImpl_Factory implements InterfaceC86007c<FlightItinConfirmationPricingRewardsLinkViewModelImpl> {
    private final InterfaceC83974a<ItinFlight> flightProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> itinConfirmationTrackingProvider;
    private final InterfaceC83974a<ItinPricingRewardsRouter> itinPricingRewardsRouterProvider;
    private final InterfaceC83974a<Itin> itinProvider;
    private final InterfaceC83974a<SystemEvent> rewardsLinkAvailabilityEventProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateSourceProvider;

    public FlightItinConfirmationPricingRewardsLinkViewModelImpl_Factory(InterfaceC83974a<Itin> interfaceC83974a, InterfaceC83974a<ItinFlight> interfaceC83974a2, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ItinPricingRewardsRouter> interfaceC83974a5, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a6, InterfaceC83974a<SystemEvent> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        this.itinProvider = interfaceC83974a;
        this.flightProvider = interfaceC83974a2;
        this.userStateSourceProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.itinPricingRewardsRouterProvider = interfaceC83974a5;
        this.itinConfirmationTrackingProvider = interfaceC83974a6;
        this.rewardsLinkAvailabilityEventProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
    }

    public static FlightItinConfirmationPricingRewardsLinkViewModelImpl_Factory create(InterfaceC83974a<Itin> interfaceC83974a, InterfaceC83974a<ItinFlight> interfaceC83974a2, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ItinPricingRewardsRouter> interfaceC83974a5, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a6, InterfaceC83974a<SystemEvent> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        return new FlightItinConfirmationPricingRewardsLinkViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static FlightItinConfirmationPricingRewardsLinkViewModelImpl newInstance(Itin itin, ItinFlight itinFlight, IBaseUserStateManager iBaseUserStateManager, StringSource stringSource, ItinPricingRewardsRouter itinPricingRewardsRouter, ItinConfirmationTracking itinConfirmationTracking, SystemEvent systemEvent, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return new FlightItinConfirmationPricingRewardsLinkViewModelImpl(itin, itinFlight, iBaseUserStateManager, stringSource, itinPricingRewardsRouter, itinConfirmationTracking, systemEvent, systemEventLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinConfirmationPricingRewardsLinkViewModelImpl get() {
        return newInstance(this.itinProvider.get(), this.flightProvider.get(), this.userStateSourceProvider.get(), this.stringSourceProvider.get(), this.itinPricingRewardsRouterProvider.get(), this.itinConfirmationTrackingProvider.get(), this.rewardsLinkAvailabilityEventProvider.get(), this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
