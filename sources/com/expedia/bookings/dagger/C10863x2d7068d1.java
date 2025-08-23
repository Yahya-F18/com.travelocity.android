package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationPricingRewardsDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10863x2d7068d1 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10863x2d7068d1(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10863x2d7068d1 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10863x2d7068d1(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItinConfirmationPricingRewardsDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationPricingRewardsDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationPricingRewardsDelegate$trips_release(this.module);
    }
}
