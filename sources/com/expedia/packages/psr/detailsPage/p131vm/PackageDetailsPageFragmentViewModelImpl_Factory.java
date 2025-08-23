package com.expedia.packages.psr.detailsPage.p131vm;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager;
import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking;
import com.expedia.packages.psr.network.primers.PSRPrimersRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageDetailsPageFragmentViewModelImpl_Factory implements InterfaceC86007c<PackageDetailsPageFragmentViewModelImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<PackagesPrepareCheckoutRepository> checkoutRepositoryProvider;
    private final InterfaceC83974a<PackageDetailsPageSharedStateManager> detailStateManagerProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsProvider;
    private final InterfaceC83974a<FlightCardInterInteractionHandler> flightCardInterInteractionHandlerProvider;
    private final InterfaceC83974a<InfoSiteWidgetManager> infoSiteWidgetManagerProvider;
    private final InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> packagesMergeTraceIdInterceptorProvider;
    private final InterfaceC83974a<PackagesNavigationSource> packagesNavSourceProvider;
    private final InterfaceC83974a<PSRTelemetryLogger> packagesTelemetryLoggerProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<PSRPrimersRepository> primersRepositoryProvider;
    private final InterfaceC83974a<PSRMishopUIUpdateProductRepository> psrMishopUIUpdateProductRepositoryProvider;
    private final InterfaceC83974a<PSRSelectPackagesRepository> psrSelectPackagesRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<PackageDetailsPageTracking> trackingProvider;

    public PackageDetailsPageFragmentViewModelImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<PackageDetailsPageSharedStateManager> interfaceC83974a4, InterfaceC83974a<PSRPrimersRepository> interfaceC83974a5, InterfaceC83974a<PackageDetailsPageTracking> interfaceC83974a6, InterfaceC83974a<PSRSelectPackagesRepository> interfaceC83974a7, InterfaceC83974a<PSRMishopUIUpdateProductRepository> interfaceC83974a8, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a9, InterfaceC83974a<PageUsableData> interfaceC83974a10, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a11, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a12, InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> interfaceC83974a13, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a14, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a15, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a16, InterfaceC83974a<FlightCardInterInteractionHandler> interfaceC83974a17) {
        this.stringSourceProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.abTestEvaluatorProvider = interfaceC83974a3;
        this.detailStateManagerProvider = interfaceC83974a4;
        this.primersRepositoryProvider = interfaceC83974a5;
        this.trackingProvider = interfaceC83974a6;
        this.psrSelectPackagesRepositoryProvider = interfaceC83974a7;
        this.psrMishopUIUpdateProductRepositoryProvider = interfaceC83974a8;
        this.extensionsProvider = interfaceC83974a9;
        this.pageUsableDataProvider = interfaceC83974a10;
        this.packagesTelemetryLoggerProvider = interfaceC83974a11;
        this.infoSiteWidgetManagerProvider = interfaceC83974a12;
        this.packagesMergeTraceIdInterceptorProvider = interfaceC83974a13;
        this.pkgSharedViewModelProvider = interfaceC83974a14;
        this.packagesNavSourceProvider = interfaceC83974a15;
        this.checkoutRepositoryProvider = interfaceC83974a16;
        this.flightCardInterInteractionHandlerProvider = interfaceC83974a17;
    }

    public static PackageDetailsPageFragmentViewModelImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<PackageDetailsPageSharedStateManager> interfaceC83974a4, InterfaceC83974a<PSRPrimersRepository> interfaceC83974a5, InterfaceC83974a<PackageDetailsPageTracking> interfaceC83974a6, InterfaceC83974a<PSRSelectPackagesRepository> interfaceC83974a7, InterfaceC83974a<PSRMishopUIUpdateProductRepository> interfaceC83974a8, InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a9, InterfaceC83974a<PageUsableData> interfaceC83974a10, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a11, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a12, InterfaceC83974a<PackagesUISPrimeMergeTraceIdInterceptor> interfaceC83974a13, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a14, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a15, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a16, InterfaceC83974a<FlightCardInterInteractionHandler> interfaceC83974a17) {
        return new PackageDetailsPageFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17);
    }

    public static PackageDetailsPageFragmentViewModelImpl newInstance(StringSource stringSource, TnLEvaluator tnLEvaluator, ABTestEvaluator aBTestEvaluator, PackageDetailsPageSharedStateManager packageDetailsPageSharedStateManager, PSRPrimersRepository pSRPrimersRepository, PackageDetailsPageTracking packageDetailsPageTracking, PSRSelectPackagesRepository pSRSelectPackagesRepository, PSRMishopUIUpdateProductRepository pSRMishopUIUpdateProductRepository, Map<Component, Map<String, Object>> map, PageUsableData pageUsableData, PSRTelemetryLogger pSRTelemetryLogger, InfoSiteWidgetManager infoSiteWidgetManager, PackagesUISPrimeMergeTraceIdInterceptor packagesUISPrimeMergeTraceIdInterceptor, PackagesSharedViewModel packagesSharedViewModel, PackagesNavigationSource packagesNavigationSource, PackagesPrepareCheckoutRepository packagesPrepareCheckoutRepository, FlightCardInterInteractionHandler flightCardInterInteractionHandler) {
        return new PackageDetailsPageFragmentViewModelImpl(stringSource, tnLEvaluator, aBTestEvaluator, packageDetailsPageSharedStateManager, pSRPrimersRepository, packageDetailsPageTracking, pSRSelectPackagesRepository, pSRMishopUIUpdateProductRepository, map, pageUsableData, pSRTelemetryLogger, infoSiteWidgetManager, packagesUISPrimeMergeTraceIdInterceptor, packagesSharedViewModel, packagesNavigationSource, packagesPrepareCheckoutRepository, flightCardInterInteractionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public PackageDetailsPageFragmentViewModelImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.abTestEvaluatorProvider.get(), this.detailStateManagerProvider.get(), this.primersRepositoryProvider.get(), this.trackingProvider.get(), this.psrSelectPackagesRepositoryProvider.get(), this.psrMishopUIUpdateProductRepositoryProvider.get(), this.extensionsProvider.get(), this.pageUsableDataProvider.get(), this.packagesTelemetryLoggerProvider.get(), this.infoSiteWidgetManagerProvider.get(), this.packagesMergeTraceIdInterceptorProvider.get(), this.pkgSharedViewModelProvider.get(), this.packagesNavSourceProvider.get(), this.checkoutRepositoryProvider.get(), this.flightCardInterInteractionHandlerProvider.get());
    }
}
