package com.expedia.packages.hotels.details;

import com.expedia.hotels.infosite.details.map.BaseHotelMapViewModel;
import com.expedia.hotels.infosite.details.map.HotelMapViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideHotelMapViewModelFactory */
/* loaded from: classes6.dex */
public final class C16497x3dd0fa44 implements InterfaceC86007c<BaseHotelMapViewModel> {
    private final InterfaceC83974a<HotelMapViewModel> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16497x3dd0fa44(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<HotelMapViewModel> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16497x3dd0fa44 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<HotelMapViewModel> interfaceC83974a) {
        return new C16497x3dd0fa44(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static BaseHotelMapViewModel provideHotelMapViewModel(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, HotelMapViewModel hotelMapViewModel) {
        return (BaseHotelMapViewModel) C86010f.m270122e(packagesHotelDetailFragmentModule.provideHotelMapViewModel(hotelMapViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public BaseHotelMapViewModel get() {
        return provideHotelMapViewModel(this.module, this.implProvider.get());
    }
}
