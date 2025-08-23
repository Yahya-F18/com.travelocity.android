package com.expedia.packages.hotels.details;

import com.expedia.hotels.infosite.details.BaseHotelDetailViewModel;
import com.expedia.hotels.infosite.details.viewModel.HotelDetailViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideHotelDetailViewModelFactory */
/* loaded from: classes6.dex */
public final class C16496x68ebe835 implements InterfaceC86007c<BaseHotelDetailViewModel> {
    private final InterfaceC83974a<HotelDetailViewModel> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16496x68ebe835(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<HotelDetailViewModel> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16496x68ebe835 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<HotelDetailViewModel> interfaceC83974a) {
        return new C16496x68ebe835(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static BaseHotelDetailViewModel provideHotelDetailViewModel(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, HotelDetailViewModel hotelDetailViewModel) {
        return (BaseHotelDetailViewModel) C86010f.m270122e(packagesHotelDetailFragmentModule.provideHotelDetailViewModel(hotelDetailViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public BaseHotelDetailViewModel get() {
        return provideHotelDetailViewModel(this.module, this.implProvider.get());
    }
}
