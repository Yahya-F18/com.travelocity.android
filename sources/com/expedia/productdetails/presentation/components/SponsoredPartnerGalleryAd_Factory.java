package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SponsoredPartnerGalleryAd_Factory implements InterfaceC86007c<SponsoredPartnerGalleryAd> {

    public static final class InstanceHolder {
        private static final SponsoredPartnerGalleryAd_Factory INSTANCE = new SponsoredPartnerGalleryAd_Factory();

        private InstanceHolder() {
        }
    }

    public static SponsoredPartnerGalleryAd_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SponsoredPartnerGalleryAd newInstance() {
        return new SponsoredPartnerGalleryAd();
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredPartnerGalleryAd get() {
        return newInstance();
    }
}
