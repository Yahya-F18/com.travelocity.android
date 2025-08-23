package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.coupon.ItinConfirmationCouponInfoViewModel;
import com.expedia.bookings.itin.confirmation.hotel.HotelItinConfirmationCouponInfoViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelCouponInfoViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10847x440dc7dd implements InterfaceC86007c<ItinConfirmationCouponInfoViewModel> {
    private final InterfaceC83974a<HotelItinConfirmationCouponInfoViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10847x440dc7dd(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<HotelItinConfirmationCouponInfoViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10847x440dc7dd create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<HotelItinConfirmationCouponInfoViewModelImpl> interfaceC83974a) {
        return new C10847x440dc7dd(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationCouponInfoViewModel provideHotelCouponInfoViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, HotelItinConfirmationCouponInfoViewModelImpl hotelItinConfirmationCouponInfoViewModelImpl) {
        return (ItinConfirmationCouponInfoViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideHotelCouponInfoViewModel$trips_release(hotelItinConfirmationCouponInfoViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationCouponInfoViewModel get() {
        return provideHotelCouponInfoViewModel$trips_release(this.module, this.implProvider.get());
    }
}
