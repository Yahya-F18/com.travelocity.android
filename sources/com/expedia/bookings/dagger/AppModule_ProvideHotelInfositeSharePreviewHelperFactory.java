package com.expedia.bookings.dagger;

import com.expedia.bookings.hotel.HotelInfositeSharePreviewHelper;
import com.expedia.bookings.hotel.HotelInfositeSharePreviewHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelInfositeSharePreviewHelperFactory implements InterfaceC86007c<HotelInfositeSharePreviewHelper> {
    private final InterfaceC83974a<HotelInfositeSharePreviewHelperImpl> implProvider;

    public AppModule_ProvideHotelInfositeSharePreviewHelperFactory(InterfaceC83974a<HotelInfositeSharePreviewHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideHotelInfositeSharePreviewHelperFactory create(InterfaceC83974a<HotelInfositeSharePreviewHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideHotelInfositeSharePreviewHelperFactory(interfaceC83974a);
    }

    public static HotelInfositeSharePreviewHelper provideHotelInfositeSharePreviewHelper(HotelInfositeSharePreviewHelperImpl hotelInfositeSharePreviewHelperImpl) {
        return (HotelInfositeSharePreviewHelper) C86010f.m270122e(AppModule.INSTANCE.provideHotelInfositeSharePreviewHelper(hotelInfositeSharePreviewHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HotelInfositeSharePreviewHelper get() {
        return provideHotelInfositeSharePreviewHelper(this.implProvider.get());
    }
}
