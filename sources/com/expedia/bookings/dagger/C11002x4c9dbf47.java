package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterSearchSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.search.suggestion.HotelNameSuggestionAdapterViewModel;
import com.expedia.hotels.utils.HotelSearchManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvideFilterSearchSuggestionViewModelFactory */
/* loaded from: classes4.dex */
public final class C11002x4c9dbf47 implements InterfaceC86007c<FilterSearchSuggestionViewModel> {
    private final InterfaceC83974a<HotelSearchManager> hotelSearchManagerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<HotelNameSuggestionAdapterViewModel> vmProvider;

    public C11002x4c9dbf47(InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<HotelSearchManager> interfaceC83974a3) {
        this.vmProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.hotelSearchManagerProvider = interfaceC83974a3;
    }

    public static C11002x4c9dbf47 create(InterfaceC83974a<HotelNameSuggestionAdapterViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<HotelSearchManager> interfaceC83974a3) {
        return new C11002x4c9dbf47(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FilterSearchSuggestionViewModel provideFilterSearchSuggestionViewModel(HotelNameSuggestionAdapterViewModel hotelNameSuggestionAdapterViewModel, StringSource stringSource, HotelSearchManager hotelSearchManager) {
        return (FilterSearchSuggestionViewModel) C86010f.m270122e(PackageModuleV2.INSTANCE.provideFilterSearchSuggestionViewModel(hotelNameSuggestionAdapterViewModel, stringSource, hotelSearchManager));
    }

    @Override // xt3.InterfaceC83974a
    public FilterSearchSuggestionViewModel get() {
        return provideFilterSearchSuggestionViewModel(this.vmProvider.get(), this.stringSourceProvider.get(), this.hotelSearchManagerProvider.get());
    }
}
