package com.expedia.packages.udp.priceSummary;

import e43.C23948c;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesPriceSummaryFragment_MembersInjector implements InterfaceC53110b<PackagesPriceSummaryFragment> {
    private final InterfaceC83974a<C23948c> priceTableItemViewFactoryProvider;
    private final InterfaceC83974a<PackagesPriceSummaryFragmentViewModel> viewModelProvider;

    public PackagesPriceSummaryFragment_MembersInjector(InterfaceC83974a<PackagesPriceSummaryFragmentViewModel> interfaceC83974a, InterfaceC83974a<C23948c> interfaceC83974a2) {
        this.viewModelProvider = interfaceC83974a;
        this.priceTableItemViewFactoryProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<PackagesPriceSummaryFragment> create(InterfaceC83974a<PackagesPriceSummaryFragmentViewModel> interfaceC83974a, InterfaceC83974a<C23948c> interfaceC83974a2) {
        return new PackagesPriceSummaryFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectPriceTableItemViewFactory(PackagesPriceSummaryFragment packagesPriceSummaryFragment, C23948c c23948c) {
        packagesPriceSummaryFragment.priceTableItemViewFactory = c23948c;
    }

    public static void injectViewModel(PackagesPriceSummaryFragment packagesPriceSummaryFragment, PackagesPriceSummaryFragmentViewModel packagesPriceSummaryFragmentViewModel) {
        packagesPriceSummaryFragment.viewModel = packagesPriceSummaryFragmentViewModel;
    }

    public void injectMembers(PackagesPriceSummaryFragment packagesPriceSummaryFragment) {
        injectViewModel(packagesPriceSummaryFragment, this.viewModelProvider.get());
        injectPriceTableItemViewFactory(packagesPriceSummaryFragment, this.priceTableItemViewFactoryProvider.get());
    }
}
