package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModel;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleDescriptionViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinPricingBundleDescriptionViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10935xc61eb02f implements InterfaceC86007c<ItinPricingBundleDescriptionViewModel> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<ItinPricingBundleDescriptionViewModelImpl> viewModelProvider;

    public C10935xc61eb02f(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinPricingBundleDescriptionViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10935xc61eb02f create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinPricingBundleDescriptionViewModelImpl> interfaceC83974a) {
        return new C10935xc61eb02f(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideItinPricingBundleDescriptionViewModel$project_travelocityRelease */
    public static ItinPricingBundleDescriptionViewModel m40777xee14cff2(ItinScreenModule itinScreenModule, ItinPricingBundleDescriptionViewModelImpl itinPricingBundleDescriptionViewModelImpl) {
        return (ItinPricingBundleDescriptionViewModel) C86010f.m270122e(itinScreenModule.m40761xee14cff2(itinPricingBundleDescriptionViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingBundleDescriptionViewModel get() {
        return m40777xee14cff2(this.module, this.viewModelProvider.get());
    }
}
