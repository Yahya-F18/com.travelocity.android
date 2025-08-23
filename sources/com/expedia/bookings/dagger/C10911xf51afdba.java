package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.car.pricingRewards.CarItinPricingRewardsToolbarViewModel;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideCarItinPricingRewardsToolbarViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10911xf51afdba implements InterfaceC86007c<ItinToolbarViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<CarItinPricingRewardsToolbarViewModel> vmProvider;

    public C10911xf51afdba(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingRewardsToolbarViewModel> interfaceC83974a) {
        this.module = itinScreenModule;
        this.vmProvider = interfaceC83974a;
    }

    public static C10911xf51afdba create(ItinScreenModule itinScreenModule, InterfaceC83974a<CarItinPricingRewardsToolbarViewModel> interfaceC83974a) {
        return new C10911xf51afdba(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideCarItinPricingRewardsToolbarViewModel$project_travelocityRelease */
    public static ItinToolbarViewModel m40766x1339d8c7(ItinScreenModule itinScreenModule, CarItinPricingRewardsToolbarViewModel carItinPricingRewardsToolbarViewModel) {
        return (ItinToolbarViewModel) C86010f.m270122e(itinScreenModule.m40750x1339d8c7(carItinPricingRewardsToolbarViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public ItinToolbarViewModel get() {
        return m40766x1339d8c7(this.module, this.vmProvider.get());
    }
}
