package com.expedia.packages.hotels.results;

import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactory;
import com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.results.PackagesHotelFragmentModule_ProvideHotelTravelerSelectorFactoryFactory */
/* loaded from: classes6.dex */
public final class C16525xd22bf175 implements InterfaceC86007c<TravelerSelectorFactory> {
    private final InterfaceC83974a<TravelerSelectorFactoryImpl> implProvider;
    private final PackagesHotelFragmentModule module;

    public C16525xd22bf175(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        this.module = packagesHotelFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16525xd22bf175 create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<TravelerSelectorFactoryImpl> interfaceC83974a) {
        return new C16525xd22bf175(packagesHotelFragmentModule, interfaceC83974a);
    }

    public static TravelerSelectorFactory provideHotelTravelerSelectorFactory(PackagesHotelFragmentModule packagesHotelFragmentModule, TravelerSelectorFactoryImpl travelerSelectorFactoryImpl) {
        return (TravelerSelectorFactory) C86010f.m270122e(packagesHotelFragmentModule.provideHotelTravelerSelectorFactory(travelerSelectorFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorFactory get() {
        return provideHotelTravelerSelectorFactory(this.module, this.implProvider.get());
    }
}
