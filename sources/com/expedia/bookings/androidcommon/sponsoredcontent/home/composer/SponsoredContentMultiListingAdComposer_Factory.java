package com.expedia.bookings.androidcommon.sponsoredcontent.home.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SponsoredContentMultiListingAdComposer_Factory implements InterfaceC86007c<SponsoredContentMultiListingAdComposer> {

    public static final class InstanceHolder {
        private static final SponsoredContentMultiListingAdComposer_Factory INSTANCE = new SponsoredContentMultiListingAdComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static SponsoredContentMultiListingAdComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SponsoredContentMultiListingAdComposer newInstance() {
        return new SponsoredContentMultiListingAdComposer();
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredContentMultiListingAdComposer get() {
        return newInstance();
    }
}
