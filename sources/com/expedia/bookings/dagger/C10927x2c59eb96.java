package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingRewardsActivityViewModel;
import com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingRewardsActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideHotelItinPricingRewardsActivityViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10927x2c59eb96 implements InterfaceC86007c<HotelItinPricingRewardsActivityViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<HotelItinPricingRewardsActivityViewModelImpl> viewModelProvider;

    public C10927x2c59eb96(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinPricingRewardsActivityViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10927x2c59eb96 create(ItinScreenModule itinScreenModule, InterfaceC83974a<HotelItinPricingRewardsActivityViewModelImpl> interfaceC83974a) {
        return new C10927x2c59eb96(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideHotelItinPricingRewardsActivityViewModel$project_travelocityRelease */
    public static HotelItinPricingRewardsActivityViewModel m40775x9847c7dd(ItinScreenModule itinScreenModule, HotelItinPricingRewardsActivityViewModelImpl hotelItinPricingRewardsActivityViewModelImpl) {
        return (HotelItinPricingRewardsActivityViewModel) C86010f.m270122e(itinScreenModule.m40759x9847c7dd(hotelItinPricingRewardsActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinPricingRewardsActivityViewModel get() {
        return m40775x9847c7dd(this.module, this.viewModelProvider.get());
    }
}
