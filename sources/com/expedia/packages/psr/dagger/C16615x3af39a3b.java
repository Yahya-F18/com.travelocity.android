package com.expedia.packages.psr.dagger;

import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideHotelTravelerSelectorFactoryFactory */
/* loaded from: classes6.dex */
public final class C16615x3af39a3b implements InterfaceC86007c<TravelerSelectorFactory> {
    private final InterfaceC83974a<TravelerSelectorFactoryImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16615x3af39a3b(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16615x3af39a3b create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        return new C16615x3af39a3b(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static TravelerSelectorFactory provideHotelTravelerSelectorFactory(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, TravelerSelectorFactoryImpl travelerSelectorFactoryImpl) {
        return (TravelerSelectorFactory) C86010f.m270122e(packagesSearchResultsFragmentModule.provideHotelTravelerSelectorFactory(travelerSelectorFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorFactory get() {
        return provideHotelTravelerSelectorFactory(this.module, this.implProvider.get());
    }
}
