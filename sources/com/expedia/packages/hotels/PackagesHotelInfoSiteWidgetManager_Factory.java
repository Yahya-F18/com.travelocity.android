package com.expedia.packages.hotels;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelInfoSiteWidgetManager_Factory implements InterfaceC86007c<PackagesHotelInfoSiteWidgetManager> {
    private final InterfaceC83974a<BrandNameSource> brandNameProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSearchVmProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesHotelInfoSiteWidgetManager_Factory(InterfaceC83974a<PackagesNavigationSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4, InterfaceC83974a<BrandNameSource> interfaceC83974a5, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a6) {
        this.navigationSourceProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.pkgSearchVmProvider = interfaceC83974a3;
        this.posInfoProvider = interfaceC83974a4;
        this.brandNameProvider = interfaceC83974a5;
        this.packagesErrorDetailsProvider = interfaceC83974a6;
    }

    public static PackagesHotelInfoSiteWidgetManager_Factory create(InterfaceC83974a<PackagesNavigationSource> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4, InterfaceC83974a<BrandNameSource> interfaceC83974a5, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a6) {
        return new PackagesHotelInfoSiteWidgetManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static PackagesHotelInfoSiteWidgetManager newInstance(PackagesNavigationSource packagesNavigationSource, TnLEvaluator tnLEvaluator, PackagesSharedViewModel packagesSharedViewModel, IPOSInfoProvider iPOSInfoProvider, BrandNameSource brandNameSource) {
        return new PackagesHotelInfoSiteWidgetManager(packagesNavigationSource, tnLEvaluator, packagesSharedViewModel, iPOSInfoProvider, brandNameSource);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesHotelInfoSiteWidgetManager get() {
        PackagesHotelInfoSiteWidgetManager packagesHotelInfoSiteWidgetManagerNewInstance = newInstance(this.navigationSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.pkgSearchVmProvider.get(), this.posInfoProvider.get(), this.brandNameProvider.get());
        PackagesHotelInfoSiteWidgetManager_MembersInjector.injectPackagesErrorDetails(packagesHotelInfoSiteWidgetManagerNewInstance, this.packagesErrorDetailsProvider.get());
        return packagesHotelInfoSiteWidgetManagerNewInstance;
    }
}
