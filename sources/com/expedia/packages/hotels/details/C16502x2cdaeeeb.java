package com.expedia.packages.hotels.details;

import com.expedia.hotels.search.suggestion.HotelMapSuggestionAdapterViewModel;
import com.expedia.hotels.searchresults.widget.HotelMapSuggestionAdapter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideMapSuggestionAdapterViewModelFactory */
/* loaded from: classes6.dex */
public final class C16502x2cdaeeeb implements InterfaceC86007c<HotelMapSuggestionAdapter> {
    private final PackagesHotelDetailFragmentModule module;
    private final InterfaceC83974a<HotelMapSuggestionAdapterViewModel> vmProvider;

    public C16502x2cdaeeeb(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<HotelMapSuggestionAdapterViewModel> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.vmProvider = interfaceC83974a;
    }

    public static C16502x2cdaeeeb create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<HotelMapSuggestionAdapterViewModel> interfaceC83974a) {
        return new C16502x2cdaeeeb(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static HotelMapSuggestionAdapter provideMapSuggestionAdapterViewModel(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, HotelMapSuggestionAdapterViewModel hotelMapSuggestionAdapterViewModel) {
        return (HotelMapSuggestionAdapter) C86010f.m270122e(packagesHotelDetailFragmentModule.provideMapSuggestionAdapterViewModel(hotelMapSuggestionAdapterViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public HotelMapSuggestionAdapter get() {
        return provideMapSuggestionAdapterViewModel(this.module, this.vmProvider.get());
    }
}
