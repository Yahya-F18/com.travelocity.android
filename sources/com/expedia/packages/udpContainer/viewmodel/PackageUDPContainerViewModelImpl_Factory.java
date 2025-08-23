package com.expedia.packages.udpContainer.viewmodel;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.network.addProduct.PackagesAddProductRepository;
import com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.udp.performance.PackagesUDPKeyComponents;
import tj0.InterfaceC72640c0;
import tz2.InterfaceC74591w;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageUDPContainerViewModelImpl_Factory implements InterfaceC86007c<PackageUDPContainerViewModelImpl> {
    private final InterfaceC83974a<PackagesAddProductRepository> addProductRepositoryProvider;
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<InfoSiteWidgetManager> infoSiteWidgetManagerProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<InterfaceC74591w> packageUDPTrackingProvider;
    private final InterfaceC83974a<PackagesUDPKeyComponents> packagesUDPKeyComponentsProvider;
    private final InterfaceC83974a<PSRTelemetryLogger> psrTelemetryLoggerProvider;
    private final InterfaceC83974a<PackagesRemoveProductRepository> removeProductRepositoryProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<PSRMishopUIUpdateProductRepository> updateProductRepositoryProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public PackageUDPContainerViewModelImpl_Factory(InterfaceC83974a<InterfaceC74591w> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<CalendarRules> interfaceC83974a5, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a8, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a9, InterfaceC83974a<PSRMishopUIUpdateProductRepository> interfaceC83974a10, InterfaceC83974a<PackagesAddProductRepository> interfaceC83974a11, InterfaceC83974a<PackagesRemoveProductRepository> interfaceC83974a12, InterfaceC83974a<SignInLauncher> interfaceC83974a13, InterfaceC83974a<PackagesUDPKeyComponents> interfaceC83974a14, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a15) {
        this.packageUDPTrackingProvider = interfaceC83974a;
        this.sharedViewModelProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.calendarRulesProvider = interfaceC83974a5;
        this.infoSiteWidgetManagerProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
        this.navigationSourceProvider = interfaceC83974a8;
        this.psrTelemetryLoggerProvider = interfaceC83974a9;
        this.updateProductRepositoryProvider = interfaceC83974a10;
        this.addProductRepositoryProvider = interfaceC83974a11;
        this.removeProductRepositoryProvider = interfaceC83974a12;
        this.signInLauncherProvider = interfaceC83974a13;
        this.packagesUDPKeyComponentsProvider = interfaceC83974a14;
        this.userLoginStateChangeListenerProvider = interfaceC83974a15;
    }

    public static PackageUDPContainerViewModelImpl_Factory create(InterfaceC83974a<InterfaceC74591w> interfaceC83974a, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<CalendarRules> interfaceC83974a5, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a8, InterfaceC83974a<PSRTelemetryLogger> interfaceC83974a9, InterfaceC83974a<PSRMishopUIUpdateProductRepository> interfaceC83974a10, InterfaceC83974a<PackagesAddProductRepository> interfaceC83974a11, InterfaceC83974a<PackagesRemoveProductRepository> interfaceC83974a12, InterfaceC83974a<SignInLauncher> interfaceC83974a13, InterfaceC83974a<PackagesUDPKeyComponents> interfaceC83974a14, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a15) {
        return new PackageUDPContainerViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static PackageUDPContainerViewModelImpl newInstance(InterfaceC74591w interfaceC74591w, PackagesSharedViewModel packagesSharedViewModel, StringSource stringSource, InterfaceC72640c0 interfaceC72640c0, CalendarRules calendarRules, InfoSiteWidgetManager infoSiteWidgetManager, TnLEvaluator tnLEvaluator, PackagesNavigationSource packagesNavigationSource, PSRTelemetryLogger pSRTelemetryLogger, PSRMishopUIUpdateProductRepository pSRMishopUIUpdateProductRepository, PackagesAddProductRepository packagesAddProductRepository, PackagesRemoveProductRepository packagesRemoveProductRepository, SignInLauncher signInLauncher, PackagesUDPKeyComponents packagesUDPKeyComponents, UserLoginStateChangeListener userLoginStateChangeListener) {
        return new PackageUDPContainerViewModelImpl(interfaceC74591w, packagesSharedViewModel, stringSource, interfaceC72640c0, calendarRules, infoSiteWidgetManager, tnLEvaluator, packagesNavigationSource, pSRTelemetryLogger, pSRMishopUIUpdateProductRepository, packagesAddProductRepository, packagesRemoveProductRepository, signInLauncher, packagesUDPKeyComponents, userLoginStateChangeListener);
    }

    @Override // xt3.InterfaceC83974a
    public PackageUDPContainerViewModelImpl get() {
        return newInstance(this.packageUDPTrackingProvider.get(), this.sharedViewModelProvider.get(), this.stringSourceProvider.get(), this.rumTrackerProvider.get(), this.calendarRulesProvider.get(), this.infoSiteWidgetManagerProvider.get(), this.tnLEvaluatorProvider.get(), this.navigationSourceProvider.get(), this.psrTelemetryLoggerProvider.get(), this.updateProductRepositoryProvider.get(), this.addProductRepositoryProvider.get(), this.removeProductRepositoryProvider.get(), this.signInLauncherProvider.get(), this.packagesUDPKeyComponentsProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
