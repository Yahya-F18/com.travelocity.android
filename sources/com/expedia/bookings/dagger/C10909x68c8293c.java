package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionalInfoViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideCarItinPricingAdditionalInfoViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10909x68c8293c implements InterfaceC86007c<CarItinPricingAdditionInfoViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<CarItinPricingAdditionalInfoViewModelImpl> viewModelProvider;

    public C10909x68c8293c(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingAdditionalInfoViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10909x68c8293c create(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingAdditionalInfoViewModelImpl> interfaceC83974a) {
        return new C10909x68c8293c(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideCarItinPricingAdditionalInfoViewModel$project_travelocityRelease */
    public static CarItinPricingAdditionInfoViewModel m40764x3f69bb85(ItinScreenModule itinScreenModule, CarItinPricingAdditionalInfoViewModelImpl carItinPricingAdditionalInfoViewModelImpl) {
        return (CarItinPricingAdditionInfoViewModel) C86010f.m270122e(itinScreenModule.m40748x3f69bb85(carItinPricingAdditionalInfoViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingAdditionInfoViewModel get() {
        return m40764x3f69bb85(this.module, this.viewModelProvider.get());
    }
}
