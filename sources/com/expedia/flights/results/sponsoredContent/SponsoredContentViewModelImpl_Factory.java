package com.expedia.flights.results.sponsoredContent;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.sponsoredContent.domain.FlightsBRLResultsUseCase;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.shared.tracking.PageNameProvider;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SponsoredContentViewModelImpl_Factory implements InterfaceC86007c<SponsoredContentViewModelImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<FlightsBRLResultsUseCase> flightsBRLResultsUseCaseProvider;
    private final InterfaceC83974a<InterstitialAdTracking> interstitialAdTrackingProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<PageNameProvider> pageNameProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<FlightsResultsTrackingProvider> resultsTrackingProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;
    private final InterfaceC83974a<SponsoredContentContextMapper> sponsoredContentContextMapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SponsoredContentViewModelImpl_Factory(InterfaceC83974a<SponsoredContentContextMapper> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a3, InterfaceC83974a<PageNameProvider> interfaceC83974a4, InterfaceC83974a<RemoteLogger> interfaceC83974a5, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a6, InterfaceC83974a<FlightsBRLResultsUseCase> interfaceC83974a7, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a10) {
        this.sponsoredContentContextMapperProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a3;
        this.pageNameProvider = interfaceC83974a4;
        this.remoteLoggerProvider = interfaceC83974a5;
        this.interstitialAdTrackingProvider = interfaceC83974a6;
        this.flightsBRLResultsUseCaseProvider = interfaceC83974a7;
        this.resultsTrackingProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
        this.rumTrackableProvider = interfaceC83974a10;
    }

    public static SponsoredContentViewModelImpl_Factory create(InterfaceC83974a<SponsoredContentContextMapper> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a3, InterfaceC83974a<PageNameProvider> interfaceC83974a4, InterfaceC83974a<RemoteLogger> interfaceC83974a5, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a6, InterfaceC83974a<FlightsBRLResultsUseCase> interfaceC83974a7, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a10) {
        return new SponsoredContentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static SponsoredContentViewModelImpl newInstance(SponsoredContentContextMapper sponsoredContentContextMapper, BuildConfigProvider buildConfigProvider, MesoEventCollectorDataSource mesoEventCollectorDataSource, PageNameProvider pageNameProvider, RemoteLogger remoteLogger, InterstitialAdTracking interstitialAdTracking, FlightsBRLResultsUseCase flightsBRLResultsUseCase, FlightsResultsTrackingProvider flightsResultsTrackingProvider, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0) {
        return new SponsoredContentViewModelImpl(sponsoredContentContextMapper, buildConfigProvider, mesoEventCollectorDataSource, pageNameProvider, remoteLogger, interstitialAdTracking, flightsBRLResultsUseCase, flightsResultsTrackingProvider, tnLEvaluator, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredContentViewModelImpl get() {
        return newInstance(this.sponsoredContentContextMapperProvider.get(), this.buildConfigProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.pageNameProvider.get(), this.remoteLoggerProvider.get(), this.interstitialAdTrackingProvider.get(), this.flightsBRLResultsUseCaseProvider.get(), this.resultsTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackableProvider.get());
    }
}
