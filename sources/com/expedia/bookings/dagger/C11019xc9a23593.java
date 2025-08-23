package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.hotels.search.sortAndFilter.sharedui.HotelSortAndFilterSharedUIViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideSortAndFilterSharedUIViewModelFactory */
/* loaded from: classes4.dex */
public final class C11019xc9a23593 implements InterfaceC86007c<SortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<HotelSortAndFilterSharedUIViewModel> viewModelProvider;

    public C11019xc9a23593(InterfaceC83974a<HotelSortAndFilterSharedUIViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static C11019xc9a23593 create(InterfaceC83974a<HotelSortAndFilterSharedUIViewModel> interfaceC83974a) {
        return new C11019xc9a23593(interfaceC83974a);
    }

    public static SortAndFilterSharedUIViewModel provideSortAndFilterSharedUIViewModel(HotelSortAndFilterSharedUIViewModel hotelSortAndFilterSharedUIViewModel) {
        return (SortAndFilterSharedUIViewModel) C86010f.m270122e(PackageModuleV2.INSTANCE.provideSortAndFilterSharedUIViewModel(hotelSortAndFilterSharedUIViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public SortAndFilterSharedUIViewModel get() {
        return provideSortAndFilterSharedUIViewModel(this.viewModelProvider.get());
    }
}
