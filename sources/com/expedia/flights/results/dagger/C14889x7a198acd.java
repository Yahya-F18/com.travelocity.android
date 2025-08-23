package com.expedia.flights.results.dagger;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.sponsoredContent.SponsoredContentContextMapper;
import com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel;
import com.expedia.flights.results.sponsoredContent.domain.FlightsBRLResultsUseCase;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.shared.tracking.PageNameProvider;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.results.dagger.FlightsResultModule_ProvideSponsoredContentViewModel$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14889x7a198acd implements InterfaceC86007c<SponsoredContentViewModel> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<FlightsBRLResultsUseCase> flightsBRLResultsUseCaseProvider;
    private final InterfaceC83974a<FlightsResultsTrackingProvider> flightsResultsTrackingProvider;
    private final InterfaceC83974a<InterstitialAdTracking> interstitialAdTrackingProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final FlightsResultModule module;
    private final InterfaceC83974a<PageNameProvider> pageNameProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;
    private final InterfaceC83974a<SponsoredContentContextMapper> sponsoredContentContextMapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C14889x7a198acd(FlightsResultModule flightsResultModule, InterfaceC83974a<SponsoredContentContextMapper> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a3, InterfaceC83974a<PageNameProvider> interfaceC83974a4, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a5, InterfaceC83974a<RemoteLogger> interfaceC83974a6, InterfaceC83974a<FlightsBRLResultsUseCase> interfaceC83974a7, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a10) {
        this.module = flightsResultModule;
        this.sponsoredContentContextMapperProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a3;
        this.pageNameProvider = interfaceC83974a4;
        this.interstitialAdTrackingProvider = interfaceC83974a5;
        this.remoteLoggerProvider = interfaceC83974a6;
        this.flightsBRLResultsUseCaseProvider = interfaceC83974a7;
        this.flightsResultsTrackingProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
        this.rumTrackableProvider = interfaceC83974a10;
    }

    public static C14889x7a198acd create(FlightsResultModule flightsResultModule, InterfaceC83974a<SponsoredContentContextMapper> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a3, InterfaceC83974a<PageNameProvider> interfaceC83974a4, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a5, InterfaceC83974a<RemoteLogger> interfaceC83974a6, InterfaceC83974a<FlightsBRLResultsUseCase> interfaceC83974a7, InterfaceC83974a<FlightsResultsTrackingProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a10) {
        return new C14889x7a198acd(flightsResultModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static SponsoredContentViewModel provideSponsoredContentViewModel$flights_release(FlightsResultModule flightsResultModule, SponsoredContentContextMapper sponsoredContentContextMapper, BuildConfigProvider buildConfigProvider, MesoEventCollectorDataSource mesoEventCollectorDataSource, PageNameProvider pageNameProvider, InterstitialAdTracking interstitialAdTracking, RemoteLogger remoteLogger, FlightsBRLResultsUseCase flightsBRLResultsUseCase, FlightsResultsTrackingProvider flightsResultsTrackingProvider, TnLEvaluator tnLEvaluator, InterfaceC72640c0 interfaceC72640c0) {
        return (SponsoredContentViewModel) C86010f.m270122e(flightsResultModule.provideSponsoredContentViewModel$flights_release(sponsoredContentContextMapper, buildConfigProvider, mesoEventCollectorDataSource, pageNameProvider, interstitialAdTracking, remoteLogger, flightsBRLResultsUseCase, flightsResultsTrackingProvider, tnLEvaluator, interfaceC72640c0));
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredContentViewModel get() {
        return provideSponsoredContentViewModel$flights_release(this.module, this.sponsoredContentContextMapperProvider.get(), this.buildConfigProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.pageNameProvider.get(), this.interstitialAdTrackingProvider.get(), this.remoteLoggerProvider.get(), this.flightsBRLResultsUseCaseProvider.get(), this.flightsResultsTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.rumTrackableProvider.get());
    }
}
