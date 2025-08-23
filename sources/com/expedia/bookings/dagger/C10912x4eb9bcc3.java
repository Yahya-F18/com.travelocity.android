package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModel;
import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideCarItinPricingSummaryViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10912x4eb9bcc3 implements InterfaceC86007c<CarItinPricingSummaryViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<CarItinPricingSummaryViewModelImpl> vmProvider;

    public C10912x4eb9bcc3(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingSummaryViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.vmProvider = interfaceC83974a;
    }

    public static C10912x4eb9bcc3 create(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingSummaryViewModelImpl> interfaceC83974a) {
        return new C10912x4eb9bcc3(itinScreenModule, interfaceC83974a);
    }

    public static CarItinPricingSummaryViewModel provideCarItinPricingSummaryViewModel$project_travelocityRelease(ItinScreenModule itinScreenModule, CarItinPricingSummaryViewModelImpl carItinPricingSummaryViewModelImpl) {
        return (CarItinPricingSummaryViewModel) C86010f.m270122e(itinScreenModule.provideCarItinPricingSummaryViewModel$project_travelocityRelease(carItinPricingSummaryViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingSummaryViewModel get() {
        return provideCarItinPricingSummaryViewModel$project_travelocityRelease(this.module, this.vmProvider.get());
    }
}
