package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.C11498x15aebcf9;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoDialogFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideFlightItinPricingRewardsAdditionalInfoDialogFragmentViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10918xad70608 implements InterfaceC86007c<ItinPricingRewardsAdditionalInfoDialogFragmentViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<C11498x15aebcf9> viewModelProvider;

    public C10918xad70608(ItinScreenModule itinScreenModule, InterfaceC83974a<C11498x15aebcf9> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10918xad70608 create(ItinScreenModule itinScreenModule, InterfaceC83974a<C11498x15aebcf9> interfaceC83974a) {
        return new C10918xad70608(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideFlightItinPricingRewardsAdditionalInfoDialogFragmentViewModel$project_travelocityRelease */
    public static ItinPricingRewardsAdditionalInfoDialogFragmentViewModel m40769x5f6cd739(ItinScreenModule itinScreenModule, C11498x15aebcf9 c11498x15aebcf9) {
        return (ItinPricingRewardsAdditionalInfoDialogFragmentViewModel) C86010f.m270122e(itinScreenModule.m40753x5f6cd739(c11498x15aebcf9));
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingRewardsAdditionalInfoDialogFragmentViewModel get() {
        return m40769x5f6cd739(this.module, this.viewModelProvider.get());
    }
}
