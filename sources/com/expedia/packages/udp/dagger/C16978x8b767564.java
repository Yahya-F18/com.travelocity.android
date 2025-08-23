package com.expedia.packages.udp.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidgetViewModel;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesUDPBottomPriceSummaryWidgetViewModelFactory */
/* loaded from: classes6.dex */
public final class C16978x8b767564 implements InterfaceC86007c<PackagesUDPBottomPriceSummaryWidgetViewModel> {
    private final InterfaceC83974a<C78332b<BottomPriceSummaryData>> bottomPriceSummarySubjectProvider;
    private final InterfaceC83974a<PackagesPrepareCheckoutRepository> checkoutRepositoryProvider;
    private final InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> communicateCheckoutStateSubjectProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<PackagesUDPTracking> pkgUDPTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C16978x8b767564(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C78332b<BottomPriceSummaryData>> interfaceC83974a, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a2, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a3, InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> interfaceC83974a4, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a5, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        this.module = packagesUDPModule;
        this.bottomPriceSummarySubjectProvider = interfaceC83974a;
        this.checkoutRepositoryProvider = interfaceC83974a2;
        this.navigationSourceProvider = interfaceC83974a3;
        this.communicateCheckoutStateSubjectProvider = interfaceC83974a4;
        this.pkgUDPTrackingProvider = interfaceC83974a5;
        this.packagesErrorDetailsProvider = interfaceC83974a6;
        this.stringSourceProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
    }

    public static C16978x8b767564 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<C78332b<BottomPriceSummaryData>> interfaceC83974a, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a2, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a3, InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> interfaceC83974a4, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a5, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        return new C16978x8b767564(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static PackagesUDPBottomPriceSummaryWidgetViewModel providePackagesUDPBottomPriceSummaryWidgetViewModel(PackagesUDPModule packagesUDPModule, C78332b<BottomPriceSummaryData> c78332b, PackagesPrepareCheckoutRepository packagesPrepareCheckoutRepository, PackagesNavigationSource packagesNavigationSource, C78332b<EGResult<PrepareCheckoutData>> c78332b2, PackagesUDPTracking packagesUDPTracking, PackagesErrorDetails packagesErrorDetails, StringSource stringSource, TnLEvaluator tnLEvaluator) {
        return (PackagesUDPBottomPriceSummaryWidgetViewModel) C86010f.m270122e(packagesUDPModule.providePackagesUDPBottomPriceSummaryWidgetViewModel(c78332b, packagesPrepareCheckoutRepository, packagesNavigationSource, c78332b2, packagesUDPTracking, packagesErrorDetails, stringSource, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPBottomPriceSummaryWidgetViewModel get() {
        return providePackagesUDPBottomPriceSummaryWidgetViewModel(this.module, this.bottomPriceSummarySubjectProvider.get(), this.checkoutRepositoryProvider.get(), this.navigationSourceProvider.get(), this.communicateCheckoutStateSubjectProvider.get(), this.pkgUDPTrackingProvider.get(), this.packagesErrorDetailsProvider.get(), this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
