package com.expedia.hotels.search.sortAndFilter.sharedui;

import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelSortAndFilterSharedUIViewModel_MembersInjector implements InterfaceC53110b<HotelSortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<TnLEvaluator> p0Provider;

    public HotelSortAndFilterSharedUIViewModel_MembersInjector(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<HotelSortAndFilterSharedUIViewModel> create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new HotelSortAndFilterSharedUIViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectSetTnlEvaluator(HotelSortAndFilterSharedUIViewModel hotelSortAndFilterSharedUIViewModel, TnLEvaluator tnLEvaluator) {
        hotelSortAndFilterSharedUIViewModel.setTnlEvaluator(tnLEvaluator);
    }

    public void injectMembers(HotelSortAndFilterSharedUIViewModel hotelSortAndFilterSharedUIViewModel) {
        injectSetTnlEvaluator(hotelSortAndFilterSharedUIViewModel, this.p0Provider.get());
    }
}
