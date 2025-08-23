package com.expedia.bookings.shoppingpath;

import com.expedia.search.utils.PreSearchFormHelper;
import com.expedia.search.utils.SearchFormHelper;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShoppingPathViewModel_Factory implements InterfaceC86007c<ShoppingPathViewModel> {
    private final InterfaceC83974a<HotelLaunchKeyComponents> hotelLaunchKeyComponentsProvider;
    private final InterfaceC83974a<PreSearchFormHelper> preSearchFormHelperProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;

    public ShoppingPathViewModel_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<HotelLaunchKeyComponents> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<PreSearchFormHelper> interfaceC83974a4) {
        this.rumTrackerProvider = interfaceC83974a;
        this.hotelLaunchKeyComponentsProvider = interfaceC83974a2;
        this.searchFormHelperProvider = interfaceC83974a3;
        this.preSearchFormHelperProvider = interfaceC83974a4;
    }

    public static ShoppingPathViewModel_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<HotelLaunchKeyComponents> interfaceC83974a2, InterfaceC83974a<SearchFormHelper> interfaceC83974a3, InterfaceC83974a<PreSearchFormHelper> interfaceC83974a4) {
        return new ShoppingPathViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ShoppingPathViewModel newInstance(InterfaceC72640c0 interfaceC72640c0, HotelLaunchKeyComponents hotelLaunchKeyComponents, SearchFormHelper searchFormHelper, PreSearchFormHelper preSearchFormHelper) {
        return new ShoppingPathViewModel(interfaceC72640c0, hotelLaunchKeyComponents, searchFormHelper, preSearchFormHelper);
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingPathViewModel get() {
        return newInstance(this.rumTrackerProvider.get(), this.hotelLaunchKeyComponentsProvider.get(), this.searchFormHelperProvider.get(), this.preSearchFormHelperProvider.get());
    }
}
