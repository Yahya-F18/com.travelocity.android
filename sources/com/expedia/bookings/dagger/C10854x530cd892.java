package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.hotel.HotelProductTitleViewModelImpl;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelProductTitleViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10854x530cd892 implements InterfaceC86007c<ProductTitleViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<HotelProductTitleViewModelImpl> viewModelProvider;

    public C10854x530cd892(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<HotelProductTitleViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10854x530cd892 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<HotelProductTitleViewModelImpl> interfaceC83974a) {
        return new C10854x530cd892(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ProductTitleViewModel provideHotelProductTitleViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, HotelProductTitleViewModelImpl hotelProductTitleViewModelImpl) {
        return (ProductTitleViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideHotelProductTitleViewModel$trips_release(hotelProductTitleViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProductTitleViewModel get() {
        return provideHotelProductTitleViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
