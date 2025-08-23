package com.expedia.packages.search.dagger;

import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchModule_ProvideHotelTravelerSelectorFactoryFactory implements InterfaceC86007c<TravelerSelectorFactory> {
    private final InterfaceC83974a<TravelerSelectorFactoryImpl> implProvider;
    private final PackagesSearchModule module;

    public PackagesSearchModule_ProvideHotelTravelerSelectorFactoryFactory(PackagesSearchModule packagesSearchModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        this.module = packagesSearchModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesSearchModule_ProvideHotelTravelerSelectorFactoryFactory create(PackagesSearchModule packagesSearchModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        return new PackagesSearchModule_ProvideHotelTravelerSelectorFactoryFactory(packagesSearchModule, interfaceC83974a);
    }

    public static TravelerSelectorFactory provideHotelTravelerSelectorFactory(PackagesSearchModule packagesSearchModule, TravelerSelectorFactoryImpl travelerSelectorFactoryImpl) {
        return (TravelerSelectorFactory) C86010f.m270122e(packagesSearchModule.provideHotelTravelerSelectorFactory(travelerSelectorFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorFactory get() {
        return provideHotelTravelerSelectorFactory(this.module, this.implProvider.get());
    }
}
