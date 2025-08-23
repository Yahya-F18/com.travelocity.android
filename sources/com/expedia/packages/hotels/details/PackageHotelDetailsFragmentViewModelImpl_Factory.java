package com.expedia.packages.hotels.details;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.packages.hotels.details.sponsoredcontent.PackageHotelDetailsSponsoredContentMapper;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageHotelDetailsFragmentViewModelImpl_Factory implements InterfaceC86007c<PackageHotelDetailsFragmentViewModelImpl> {
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<C78332b<Boolean>> floatingLoaderProvider;
    private final InterfaceC83974a<InterstitialAdTracking> interstitialAdTrackingProvider;
    private final InterfaceC83974a<MesoEventCollectorDataSource> mesoEventCollectorDataSourceProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<PackageHotelDetailsSponsoredContentMapper> packageHotelDetailsSponsoredContentMapperProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackageHotelDetailsFragmentViewModelImpl_Factory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a2, InterfaceC83974a<CalendarRules> interfaceC83974a3, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<PackageHotelDetailsSponsoredContentMapper> interfaceC83974a6, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a7, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a8, InterfaceC83974a<RemoteLogger> interfaceC83974a9, InterfaceC83974a<NonFatalLogger> interfaceC83974a10) {
        this.pkgSharedViewModelProvider = interfaceC83974a;
        this.floatingLoaderProvider = interfaceC83974a2;
        this.calendarRulesProvider = interfaceC83974a3;
        this.navigationSourceProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.packageHotelDetailsSponsoredContentMapperProvider = interfaceC83974a6;
        this.interstitialAdTrackingProvider = interfaceC83974a7;
        this.mesoEventCollectorDataSourceProvider = interfaceC83974a8;
        this.remoteLoggerProvider = interfaceC83974a9;
        this.nonFatalLoggerProvider = interfaceC83974a10;
    }

    public static PackageHotelDetailsFragmentViewModelImpl_Factory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<C78332b<Boolean>> interfaceC83974a2, InterfaceC83974a<CalendarRules> interfaceC83974a3, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<PackageHotelDetailsSponsoredContentMapper> interfaceC83974a6, InterfaceC83974a<InterstitialAdTracking> interfaceC83974a7, InterfaceC83974a<MesoEventCollectorDataSource> interfaceC83974a8, InterfaceC83974a<RemoteLogger> interfaceC83974a9, InterfaceC83974a<NonFatalLogger> interfaceC83974a10) {
        return new PackageHotelDetailsFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static PackageHotelDetailsFragmentViewModelImpl newInstance(PackagesSharedViewModel packagesSharedViewModel, C78332b<Boolean> c78332b, CalendarRules calendarRules, PackagesNavigationSource packagesNavigationSource, TnLEvaluator tnLEvaluator, PackageHotelDetailsSponsoredContentMapper packageHotelDetailsSponsoredContentMapper, InterstitialAdTracking interstitialAdTracking, MesoEventCollectorDataSource mesoEventCollectorDataSource, RemoteLogger remoteLogger, NonFatalLogger nonFatalLogger) {
        return new PackageHotelDetailsFragmentViewModelImpl(packagesSharedViewModel, c78332b, calendarRules, packagesNavigationSource, tnLEvaluator, packageHotelDetailsSponsoredContentMapper, interstitialAdTracking, mesoEventCollectorDataSource, remoteLogger, nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public PackageHotelDetailsFragmentViewModelImpl get() {
        return newInstance(this.pkgSharedViewModelProvider.get(), this.floatingLoaderProvider.get(), this.calendarRulesProvider.get(), this.navigationSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.packageHotelDetailsSponsoredContentMapperProvider.get(), this.interstitialAdTrackingProvider.get(), this.mesoEventCollectorDataSourceProvider.get(), this.remoteLoggerProvider.get(), this.nonFatalLoggerProvider.get());
    }
}
