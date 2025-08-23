package com.expedia.packages.error;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.packages.error.tracking.PackagesErrorTracking;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesErrorFragmentViewModel_Factory implements InterfaceC86007c<PackagesErrorFragmentViewModel> {
    private final InterfaceC83974a<PackagesErrorDetails> errorDetailsProvider;
    private final InterfaceC83974a<PackagesErrorTracking> errorTrackingImplProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<PackagesSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<PackageToolbarDataProvider> toolbarDataProvider;

    public PackagesErrorFragmentViewModel_Factory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a4, InterfaceC83974a<PackagesErrorTracking> interfaceC83974a5, InterfaceC83974a<PackageToolbarDataProvider> interfaceC83974a6) {
        this.sharedViewModelProvider = interfaceC83974a;
        this.namedDrawableFinderProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.errorDetailsProvider = interfaceC83974a4;
        this.errorTrackingImplProvider = interfaceC83974a5;
        this.toolbarDataProvider = interfaceC83974a6;
    }

    public static PackagesErrorFragmentViewModel_Factory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a4, InterfaceC83974a<PackagesErrorTracking> interfaceC83974a5, InterfaceC83974a<PackageToolbarDataProvider> interfaceC83974a6) {
        return new PackagesErrorFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static PackagesErrorFragmentViewModel newInstance(PackagesSharedViewModel packagesSharedViewModel, NamedDrawableFinder namedDrawableFinder, StringSource stringSource, PackagesErrorDetails packagesErrorDetails, PackagesErrorTracking packagesErrorTracking, PackageToolbarDataProvider packageToolbarDataProvider) {
        return new PackagesErrorFragmentViewModel(packagesSharedViewModel, namedDrawableFinder, stringSource, packagesErrorDetails, packagesErrorTracking, packageToolbarDataProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesErrorFragmentViewModel get() {
        return newInstance(this.sharedViewModelProvider.get(), this.namedDrawableFinderProvider.get(), this.stringSourceProvider.get(), this.errorDetailsProvider.get(), this.errorTrackingImplProvider.get(), this.toolbarDataProvider.get());
    }
}
