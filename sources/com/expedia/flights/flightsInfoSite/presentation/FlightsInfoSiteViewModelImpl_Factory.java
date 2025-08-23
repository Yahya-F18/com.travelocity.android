package com.expedia.flights.flightsInfoSite.presentation;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteUseCase;
import com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance;
import com.expedia.flights.flightsInfoSite.utils.FlightsInfoSitePrefetchManager;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSiteViewModelImpl_Factory implements InterfaceC86007c<FlightsInfoSiteViewModelImpl> {
    private final InterfaceC83974a<BexApiContextInputProvider> bexApiContextInputProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<FlightsInfoSiteChangeFlightsHelper> flightsInfoSiteChangeFlightsHelperProvider;
    private final InterfaceC83974a<FlightsInfoSiteMessagingCardUseCase> flightsInfoSiteMessagingCardUseCaseProvider;
    private final InterfaceC83974a<FlightsInfoSitePagePerformance> flightsInfoSitePagePerformanceProvider;
    private final InterfaceC83974a<FlightsInfoSiteUseCase> flightsInfoSiteStepperUseCaseProvider;
    private final InterfaceC83974a<FlightsMetaDeeplinkResolveUseCase> flightsMetaDeeplinkResolveUseCaseProvider;
    private final InterfaceC83974a<IHtmlCompat> htmlCompatProvider;
    private final InterfaceC83974a<FlightsInfoSitePrefetchManager> prefetchManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ToolbarDataProvider> toolbarDataProvider;

    public FlightsInfoSiteViewModelImpl_Factory(InterfaceC83974a<ToolbarDataProvider> interfaceC83974a, InterfaceC83974a<FlightsInfoSiteUseCase> interfaceC83974a2, InterfaceC83974a<FlightsInfoSiteMessagingCardUseCase> interfaceC83974a3, InterfaceC83974a<FlightsMetaDeeplinkResolveUseCase> interfaceC83974a4, InterfaceC83974a<IHtmlCompat> interfaceC83974a5, InterfaceC83974a<BrandNameSource> interfaceC83974a6, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<FlightsInfoSiteChangeFlightsHelper> interfaceC83974a9, InterfaceC83974a<FlightsInfoSitePrefetchManager> interfaceC83974a10, InterfaceC83974a<Tracker> interfaceC83974a11, InterfaceC83974a<FlightsInfoSitePagePerformance> interfaceC83974a12) {
        this.toolbarDataProvider = interfaceC83974a;
        this.flightsInfoSiteStepperUseCaseProvider = interfaceC83974a2;
        this.flightsInfoSiteMessagingCardUseCaseProvider = interfaceC83974a3;
        this.flightsMetaDeeplinkResolveUseCaseProvider = interfaceC83974a4;
        this.htmlCompatProvider = interfaceC83974a5;
        this.brandNameSourceProvider = interfaceC83974a6;
        this.bexApiContextInputProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.flightsInfoSiteChangeFlightsHelperProvider = interfaceC83974a9;
        this.prefetchManagerProvider = interfaceC83974a10;
        this.clickstreamTrackerProvider = interfaceC83974a11;
        this.flightsInfoSitePagePerformanceProvider = interfaceC83974a12;
    }

    public static FlightsInfoSiteViewModelImpl_Factory create(InterfaceC83974a<ToolbarDataProvider> interfaceC83974a, InterfaceC83974a<FlightsInfoSiteUseCase> interfaceC83974a2, InterfaceC83974a<FlightsInfoSiteMessagingCardUseCase> interfaceC83974a3, InterfaceC83974a<FlightsMetaDeeplinkResolveUseCase> interfaceC83974a4, InterfaceC83974a<IHtmlCompat> interfaceC83974a5, InterfaceC83974a<BrandNameSource> interfaceC83974a6, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<FlightsInfoSiteChangeFlightsHelper> interfaceC83974a9, InterfaceC83974a<FlightsInfoSitePrefetchManager> interfaceC83974a10, InterfaceC83974a<Tracker> interfaceC83974a11, InterfaceC83974a<FlightsInfoSitePagePerformance> interfaceC83974a12) {
        return new FlightsInfoSiteViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static FlightsInfoSiteViewModelImpl newInstance(ToolbarDataProvider toolbarDataProvider, FlightsInfoSiteUseCase flightsInfoSiteUseCase, FlightsInfoSiteMessagingCardUseCase flightsInfoSiteMessagingCardUseCase, FlightsMetaDeeplinkResolveUseCase flightsMetaDeeplinkResolveUseCase, IHtmlCompat iHtmlCompat, BrandNameSource brandNameSource, BexApiContextInputProvider bexApiContextInputProvider, TnLEvaluator tnLEvaluator, FlightsInfoSiteChangeFlightsHelper flightsInfoSiteChangeFlightsHelper, FlightsInfoSitePrefetchManager flightsInfoSitePrefetchManager, Tracker tracker, FlightsInfoSitePagePerformance flightsInfoSitePagePerformance) {
        return new FlightsInfoSiteViewModelImpl(toolbarDataProvider, flightsInfoSiteUseCase, flightsInfoSiteMessagingCardUseCase, flightsMetaDeeplinkResolveUseCase, iHtmlCompat, brandNameSource, bexApiContextInputProvider, tnLEvaluator, flightsInfoSiteChangeFlightsHelper, flightsInfoSitePrefetchManager, tracker, flightsInfoSitePagePerformance);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSiteViewModelImpl get() {
        return newInstance(this.toolbarDataProvider.get(), this.flightsInfoSiteStepperUseCaseProvider.get(), this.flightsInfoSiteMessagingCardUseCaseProvider.get(), this.flightsMetaDeeplinkResolveUseCaseProvider.get(), this.htmlCompatProvider.get(), this.brandNameSourceProvider.get(), this.bexApiContextInputProvider.get(), this.tnLEvaluatorProvider.get(), this.flightsInfoSiteChangeFlightsHelperProvider.get(), this.prefetchManagerProvider.get(), this.clickstreamTrackerProvider.get(), this.flightsInfoSitePagePerformanceProvider.get());
    }
}
