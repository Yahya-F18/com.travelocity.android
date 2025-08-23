package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.hotels.search.sortAndFilter.sharedui.HotelSortAndFilterSharedUIViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideSortAndFilterSharedUIViewModelFactory implements InterfaceC86007c<SortAndFilterSharedUIViewModel> {
    private final HotelModule module;
    private final InterfaceC83974a<HotelSortAndFilterSharedUIViewModel> viewModelProvider;

    public HotelModule_ProvideSortAndFilterSharedUIViewModelFactory(HotelModule hotelModule, InterfaceC83974a<HotelSortAndFilterSharedUIViewModel> interfaceC83974a) {
        this.module = hotelModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideSortAndFilterSharedUIViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<HotelSortAndFilterSharedUIViewModel> interfaceC83974a) {
        return new HotelModule_ProvideSortAndFilterSharedUIViewModelFactory(hotelModule, interfaceC83974a);
    }

    public static SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel(HotelModule hotelModule, HotelSortAndFilterSharedUIViewModel hotelSortAndFilterSharedUIViewModel) {
        return (SortAndFilterSharedUIViewModel) C86010f.m270122e(hotelModule.provideSortAndFilterSharedUIViewModel(hotelSortAndFilterSharedUIViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public SortAndFilterSharedUIViewModel get() {
        return provideSortAndFilterSharedUIViewModel(this.module, this.viewModelProvider.get());
    }
}
