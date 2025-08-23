package com.expedia.packages.hotels.results;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelResultsFunctionalityBehaviourImpl_Factory implements InterfaceC86007c<PackagesHotelResultsFunctionalityBehaviourImpl> {
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;
    private final InterfaceC83974a<PackagesNavigationSource> packagesNavigationSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PackagesHotelResultsFunctionalityBehaviourImpl_Factory(InterfaceC83974a<PackagesErrorDetails> interfaceC83974a, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.packagesErrorDetailsProvider = interfaceC83974a;
        this.packagesNavigationSourceProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static PackagesHotelResultsFunctionalityBehaviourImpl_Factory create(InterfaceC83974a<PackagesErrorDetails> interfaceC83974a, InterfaceC83974a<PackagesNavigationSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new PackagesHotelResultsFunctionalityBehaviourImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PackagesHotelResultsFunctionalityBehaviourImpl newInstance(PackagesErrorDetails packagesErrorDetails, PackagesNavigationSource packagesNavigationSource, StringSource stringSource) {
        return new PackagesHotelResultsFunctionalityBehaviourImpl(packagesErrorDetails, packagesNavigationSource, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesHotelResultsFunctionalityBehaviourImpl get() {
        return newInstance(this.packagesErrorDetailsProvider.get(), this.packagesNavigationSourceProvider.get(), this.stringSourceProvider.get());
    }
}
