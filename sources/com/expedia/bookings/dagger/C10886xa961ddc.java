package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.p078lx.LXItinConfirmationPricingRewardsLinkViewModelImpl;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideLXItinConfirmationPricingRewardsLinkViewModelImpl$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10886xa961ddc implements InterfaceC86007c<ItinConfirmationPricingRewardsLinkViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<LXItinConfirmationPricingRewardsLinkViewModelImpl> viewModelProvider;

    public C10886xa961ddc(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LXItinConfirmationPricingRewardsLinkViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10886xa961ddc create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LXItinConfirmationPricingRewardsLinkViewModelImpl> interfaceC83974a) {
        return new C10886xa961ddc(itinConfirmationScreenModule, interfaceC83974a);
    }

    /* renamed from: provideLXItinConfirmationPricingRewardsLinkViewModelImpl$trips_release */
    public static ItinConfirmationPricingRewardsLinkViewModel m40744x251d674c(ItinConfirmationScreenModule itinConfirmationScreenModule, LXItinConfirmationPricingRewardsLinkViewModelImpl lXItinConfirmationPricingRewardsLinkViewModelImpl) {
        return (ItinConfirmationPricingRewardsLinkViewModel) C86010f.m270122e(itinConfirmationScreenModule.m40733x251d674c(lXItinConfirmationPricingRewardsLinkViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationPricingRewardsLinkViewModel get() {
        return m40744x251d674c(this.module, this.viewModelProvider.get());
    }
}
