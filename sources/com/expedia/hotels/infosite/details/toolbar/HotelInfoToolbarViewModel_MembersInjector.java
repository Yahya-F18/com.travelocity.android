package com.expedia.hotels.infosite.details.toolbar;

import mr3.InterfaceC53110b;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelInfoToolbarViewModel_MembersInjector implements InterfaceC53110b<HotelInfoToolbarViewModel> {
    private final InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> dataStoreProvider;

    public HotelInfoToolbarViewModel_MembersInjector(InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a) {
        this.dataStoreProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<HotelInfoToolbarViewModel> create(InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a) {
        return new HotelInfoToolbarViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectDataStore(HotelInfoToolbarViewModel hotelInfoToolbarViewModel, InterfaceC23924e<AbstractC31320d> interfaceC23924e) {
        hotelInfoToolbarViewModel.dataStore = interfaceC23924e;
    }

    public void injectMembers(HotelInfoToolbarViewModel hotelInfoToolbarViewModel) {
        injectDataStore(hotelInfoToolbarViewModel, this.dataStoreProvider.get());
    }
}
