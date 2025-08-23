package com.expedia.bookings.androidcommon.sponsoredcontent.home.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SponsoredContentPartnerGalleryBlockComposer_Factory implements InterfaceC86007c<SponsoredContentPartnerGalleryBlockComposer> {

    public static final class InstanceHolder {
        private static final SponsoredContentPartnerGalleryBlockComposer_Factory INSTANCE = new SponsoredContentPartnerGalleryBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static SponsoredContentPartnerGalleryBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SponsoredContentPartnerGalleryBlockComposer newInstance() {
        return new SponsoredContentPartnerGalleryBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredContentPartnerGalleryBlockComposer get() {
        return newInstance();
    }
}
