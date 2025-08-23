package com.expedia.bookings.androidcommon.customer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TravelAdvisorBannerComposer_Factory implements InterfaceC86007c<TravelAdvisorBannerComposer> {

    public static final class InstanceHolder {
        private static final TravelAdvisorBannerComposer_Factory INSTANCE = new TravelAdvisorBannerComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static TravelAdvisorBannerComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TravelAdvisorBannerComposer newInstance() {
        return new TravelAdvisorBannerComposer();
    }

    @Override // xt3.InterfaceC83974a
    public TravelAdvisorBannerComposer get() {
        return newInstance();
    }
}
