package com.expedia.packages.udp.priceSummary;

import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesPriceSummaryFragmentViewModelImpl_Factory implements InterfaceC86007c<PackagesPriceSummaryFragmentViewModelImpl> {
    private final InterfaceC83974a<AccessibilityState> accessibilityStateProvider;
    private final InterfaceC83974a<PackagesUDPTracking> pkgUDPTrackingProvider;
    private final InterfaceC83974a<PackagesPriceTableViewModelFactory> priceTableViewModelFactoryProvider;

    public PackagesPriceSummaryFragmentViewModelImpl_Factory(InterfaceC83974a<PackagesPriceTableViewModelFactory> interfaceC83974a, InterfaceC83974a<AccessibilityState> interfaceC83974a2, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a3) {
        this.priceTableViewModelFactoryProvider = interfaceC83974a;
        this.accessibilityStateProvider = interfaceC83974a2;
        this.pkgUDPTrackingProvider = interfaceC83974a3;
    }

    public static PackagesPriceSummaryFragmentViewModelImpl_Factory create(InterfaceC83974a<PackagesPriceTableViewModelFactory> interfaceC83974a, InterfaceC83974a<AccessibilityState> interfaceC83974a2, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a3) {
        return new PackagesPriceSummaryFragmentViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PackagesPriceSummaryFragmentViewModelImpl newInstance(PackagesPriceTableViewModelFactory packagesPriceTableViewModelFactory, AccessibilityState accessibilityState, PackagesUDPTracking packagesUDPTracking) {
        return new PackagesPriceSummaryFragmentViewModelImpl(packagesPriceTableViewModelFactory, accessibilityState, packagesUDPTracking);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPriceSummaryFragmentViewModelImpl get() {
        return newInstance(this.priceTableViewModelFactoryProvider.get(), this.accessibilityStateProvider.get(), this.pkgUDPTrackingProvider.get());
    }
}
