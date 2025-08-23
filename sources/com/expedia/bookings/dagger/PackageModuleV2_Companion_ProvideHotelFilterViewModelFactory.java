package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.hotels.search.sortAndFilter.HotelUniversalSortAndFilterVM;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideHotelFilterViewModelFactory implements InterfaceC86007c<FilterViewModel> {
    private final InterfaceC83974a<HotelUniversalSortAndFilterVM> implProvider;

    public PackageModuleV2_Companion_ProvideHotelFilterViewModelFactory(InterfaceC83974a<HotelUniversalSortAndFilterVM> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvideHotelFilterViewModelFactory create(InterfaceC83974a<HotelUniversalSortAndFilterVM> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvideHotelFilterViewModelFactory(interfaceC83974a);
    }

    public static FilterViewModel provideHotelFilterViewModel(HotelUniversalSortAndFilterVM hotelUniversalSortAndFilterVM) {
        return (FilterViewModel) C86010f.m270122e(PackageModuleV2.INSTANCE.provideHotelFilterViewModel(hotelUniversalSortAndFilterVM));
    }

    @Override // xt3.InterfaceC83974a
    public FilterViewModel get() {
        return provideHotelFilterViewModel(this.implProvider.get());
    }
}
