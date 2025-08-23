package com.expedia.hotels.search.sortAndFilter;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelFilterActivity_MembersInjector implements InterfaceC53110b<HotelFilterActivity> {
    private final InterfaceC83974a<FilterViewModel> viewModelProvider;

    public HotelFilterActivity_MembersInjector(InterfaceC83974a<FilterViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<HotelFilterActivity> create(InterfaceC83974a<FilterViewModel> interfaceC83974a) {
        return new HotelFilterActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModel(HotelFilterActivity hotelFilterActivity, FilterViewModel filterViewModel) {
        hotelFilterActivity.viewModel = filterViewModel;
    }

    public void injectMembers(HotelFilterActivity hotelFilterActivity) {
        injectViewModel(hotelFilterActivity, this.viewModelProvider.get());
    }
}
