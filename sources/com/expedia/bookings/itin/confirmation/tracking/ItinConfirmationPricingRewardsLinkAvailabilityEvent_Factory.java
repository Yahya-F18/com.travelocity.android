package com.expedia.bookings.itin.confirmation.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationPricingRewardsLinkAvailabilityEvent_Factory implements InterfaceC86007c<ItinConfirmationPricingRewardsLinkAvailabilityEvent> {

    public static final class InstanceHolder {
        private static final ItinConfirmationPricingRewardsLinkAvailabilityEvent_Factory INSTANCE = new ItinConfirmationPricingRewardsLinkAvailabilityEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinConfirmationPricingRewardsLinkAvailabilityEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinConfirmationPricingRewardsLinkAvailabilityEvent newInstance() {
        return new ItinConfirmationPricingRewardsLinkAvailabilityEvent();
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationPricingRewardsLinkAvailabilityEvent get() {
        return newInstance();
    }
}
