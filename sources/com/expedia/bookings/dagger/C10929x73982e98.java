package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryViewModel;
import com.expedia.bookings.itin.hotel.pricingRewards.IHotelItinPricingSummaryViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideIHotelItinPricingSummaryViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10929x73982e98 implements InterfaceC86007c<IHotelItinPricingSummaryViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<HotelItinPricingSummaryViewModel> viewModelProvider;

    public C10929x73982e98(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinPricingSummaryViewModel> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10929x73982e98 create(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinPricingSummaryViewModel> interfaceC83974a) {
        return new C10929x73982e98(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideIHotelItinPricingSummaryViewModel$project_travelocityRelease */
    public static IHotelItinPricingSummaryViewModel m40776xf98c2929(ItinScreenModule itinScreenModule, HotelItinPricingSummaryViewModel hotelItinPricingSummaryViewModel) {
        return (IHotelItinPricingSummaryViewModel) C86010f.m270122e(itinScreenModule.m40760xf98c2929(hotelItinPricingSummaryViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelItinPricingSummaryViewModel get() {
        return m40776xf98c2929(this.module, this.viewModelProvider.get());
    }
}
