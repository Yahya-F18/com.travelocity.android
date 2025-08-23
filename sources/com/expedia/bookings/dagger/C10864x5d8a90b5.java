package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationPricingRewardsLinkAvailabilityEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationPricingRewardsLinkAvailabilityEvent$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10864x5d8a90b5 implements InterfaceC86007c<SystemEvent> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationPricingRewardsLinkAvailabilityEvent> systemEventRewardsProvider;

    public C10864x5d8a90b5(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationPricingRewardsLinkAvailabilityEvent> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.systemEventRewardsProvider = interfaceC83974a;
    }

    public static C10864x5d8a90b5 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationPricingRewardsLinkAvailabilityEvent> interfaceC83974a) {
        return new C10864x5d8a90b5(itinConfirmationScreenModule, interfaceC83974a);
    }

    /* renamed from: provideItinConfirmationPricingRewardsLinkAvailabilityEvent$trips_release */
    public static SystemEvent m40741x80f7f13(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationPricingRewardsLinkAvailabilityEvent itinConfirmationPricingRewardsLinkAvailabilityEvent) {
        return (SystemEvent) C86010f.m270122e(itinConfirmationScreenModule.m40730x80f7f13(itinConfirmationPricingRewardsLinkAvailabilityEvent));
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return m40741x80f7f13(this.module, this.systemEventRewardsProvider.get());
    }
}
