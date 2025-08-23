package com.expedia.bookings.launch.profilecompleteness;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoyaltyProfileCompletenessPayloadProvider_Factory implements InterfaceC86007c<LoyaltyProfileCompletenessPayloadProvider> {

    public static final class InstanceHolder {
        private static final LoyaltyProfileCompletenessPayloadProvider_Factory INSTANCE = new LoyaltyProfileCompletenessPayloadProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static LoyaltyProfileCompletenessPayloadProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoyaltyProfileCompletenessPayloadProvider newInstance() {
        return new LoyaltyProfileCompletenessPayloadProvider();
    }

    @Override // xt3.InterfaceC83974a
    public LoyaltyProfileCompletenessPayloadProvider get() {
        return newInstance();
    }
}
