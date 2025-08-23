package com.expedia.bookings.itin.confirmation.hotel.factory;

import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelItinConfirmationViewModelFactoryImpl_Factory implements InterfaceC86007c<HotelItinConfirmationViewModelFactoryImpl> {
    private final InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> pricingRewardsLinkViewModelFactoryProvider;
    private final InterfaceC83974a<Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel>> timingInfoHeaderViewModelFactoryProvider;
    private final InterfaceC83974a<Function1<ItinHotel, ItinConfirmationTimingInfoViewModel>> timingInfoViewModelFactoryProvider;

    public HotelItinConfirmationViewModelFactoryImpl_Factory(InterfaceC83974a<Function1<ItinHotel, ItinConfirmationTimingInfoViewModel>> interfaceC83974a, InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> interfaceC83974a2, InterfaceC83974a<Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel>> interfaceC83974a3) {
        this.timingInfoViewModelFactoryProvider = interfaceC83974a;
        this.pricingRewardsLinkViewModelFactoryProvider = interfaceC83974a2;
        this.timingInfoHeaderViewModelFactoryProvider = interfaceC83974a3;
    }

    public static HotelItinConfirmationViewModelFactoryImpl_Factory create(InterfaceC83974a<Function1<ItinHotel, ItinConfirmationTimingInfoViewModel>> interfaceC83974a, InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> interfaceC83974a2, InterfaceC83974a<Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel>> interfaceC83974a3) {
        return new HotelItinConfirmationViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelItinConfirmationViewModelFactoryImpl newInstance(Function1<ItinHotel, ItinConfirmationTimingInfoViewModel> function1, Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> function2, Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel> function12) {
        return new HotelItinConfirmationViewModelFactoryImpl(function1, function2, function12);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinConfirmationViewModelFactoryImpl get() {
        return newInstance(this.timingInfoViewModelFactoryProvider.get(), this.pricingRewardsLinkViewModelFactoryProvider.get(), this.timingInfoHeaderViewModelFactoryProvider.get());
    }
}
