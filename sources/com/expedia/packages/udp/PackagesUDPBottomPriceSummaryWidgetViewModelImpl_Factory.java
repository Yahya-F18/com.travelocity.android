package com.expedia.packages.udp;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPBottomPriceSummaryWidgetViewModelImpl_Factory implements InterfaceC86007c<PackagesUDPBottomPriceSummaryWidgetViewModelImpl> {
    private final InterfaceC83974a<C78332b<BottomPriceSummaryData>> bottomPriceSummarySubjectProvider;
    private final InterfaceC83974a<PackagesPrepareCheckoutRepository> checkoutRepositoryProvider;
    private final InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> communicateCheckoutStateSubjectProvider;
    private final InterfaceC83974a<PackagesNavigationSource> navigationSourceProvider;
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<PackagesUDPTracking> pkgUDPTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesUDPBottomPriceSummaryWidgetViewModelImpl_Factory(InterfaceC83974a<C78332b<BottomPriceSummaryData>> interfaceC83974a, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a2, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a3, InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> interfaceC83974a4, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a5, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        this.bottomPriceSummarySubjectProvider = interfaceC83974a;
        this.checkoutRepositoryProvider = interfaceC83974a2;
        this.navigationSourceProvider = interfaceC83974a3;
        this.communicateCheckoutStateSubjectProvider = interfaceC83974a4;
        this.pkgUDPTrackingProvider = interfaceC83974a5;
        this.packagesErrorDetailsProvider = interfaceC83974a6;
        this.stringSourceProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
    }

    public static PackagesUDPBottomPriceSummaryWidgetViewModelImpl_Factory create(InterfaceC83974a<C78332b<BottomPriceSummaryData>> interfaceC83974a, InterfaceC83974a<PackagesPrepareCheckoutRepository> interfaceC83974a2, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a3, InterfaceC83974a<C78332b<EGResult<PrepareCheckoutData>>> interfaceC83974a4, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a5, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a6, InterfaceC83974a<StringSource> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        return new PackagesUDPBottomPriceSummaryWidgetViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static PackagesUDPBottomPriceSummaryWidgetViewModelImpl newInstance(C78332b<BottomPriceSummaryData> c78332b, PackagesPrepareCheckoutRepository packagesPrepareCheckoutRepository, PackagesNavigationSource packagesNavigationSource, C78332b<EGResult<PrepareCheckoutData>> c78332b2, PackagesUDPTracking packagesUDPTracking, PackagesErrorDetails packagesErrorDetails, StringSource stringSource, TnLEvaluator tnLEvaluator) {
        return new PackagesUDPBottomPriceSummaryWidgetViewModelImpl(c78332b, packagesPrepareCheckoutRepository, packagesNavigationSource, c78332b2, packagesUDPTracking, packagesErrorDetails, stringSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPBottomPriceSummaryWidgetViewModelImpl get() {
        return newInstance(this.bottomPriceSummarySubjectProvider.get(), this.checkoutRepositoryProvider.get(), this.navigationSourceProvider.get(), this.communicateCheckoutStateSubjectProvider.get(), this.pkgUDPTrackingProvider.get(), this.packagesErrorDetailsProvider.get(), this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
