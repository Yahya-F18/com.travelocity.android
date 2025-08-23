package com.expedia.packages.cars.results.helpers;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsHelper_Factory implements InterfaceC86007c<PackagesCarResultsHelper> {
    private final InterfaceC83974a<PackagesSharedViewModel> sharedViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PackagesCarResultsHelper_Factory(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.sharedViewModelProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static PackagesCarResultsHelper_Factory create(InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new PackagesCarResultsHelper_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackagesCarResultsHelper newInstance(PackagesSharedViewModel packagesSharedViewModel, StringSource stringSource) {
        return new PackagesCarResultsHelper(packagesSharedViewModel, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCarResultsHelper get() {
        return newInstance(this.sharedViewModelProvider.get(), this.stringSourceProvider.get());
    }
}
