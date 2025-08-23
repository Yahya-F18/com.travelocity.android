package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelItinConfirmationCouponInfoViewModelImpl_Factory implements InterfaceC86007c<HotelItinConfirmationCouponInfoViewModelImpl> {
    private final InterfaceC83974a<StringSource> stringsProvider;

    public HotelItinConfirmationCouponInfoViewModelImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringsProvider = interfaceC83974a;
    }

    public static HotelItinConfirmationCouponInfoViewModelImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new HotelItinConfirmationCouponInfoViewModelImpl_Factory(interfaceC83974a);
    }

    public static HotelItinConfirmationCouponInfoViewModelImpl newInstance(StringSource stringSource) {
        return new HotelItinConfirmationCouponInfoViewModelImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinConfirmationCouponInfoViewModelImpl get() {
        return newInstance(this.stringsProvider.get());
    }
}
