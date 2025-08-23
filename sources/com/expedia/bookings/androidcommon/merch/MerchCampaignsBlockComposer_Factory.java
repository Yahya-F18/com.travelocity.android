package com.expedia.bookings.androidcommon.merch;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MerchCampaignsBlockComposer_Factory implements InterfaceC86007c<MerchCampaignsBlockComposer> {

    public static final class InstanceHolder {
        private static final MerchCampaignsBlockComposer_Factory INSTANCE = new MerchCampaignsBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static MerchCampaignsBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MerchCampaignsBlockComposer newInstance() {
        return new MerchCampaignsBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public MerchCampaignsBlockComposer get() {
        return newInstance();
    }
}
