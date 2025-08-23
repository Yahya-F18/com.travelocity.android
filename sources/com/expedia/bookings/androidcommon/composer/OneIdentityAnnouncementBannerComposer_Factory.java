package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneIdentityAnnouncementBannerComposer_Factory implements InterfaceC86007c<OneIdentityAnnouncementBannerComposer> {

    public static final class InstanceHolder {
        private static final OneIdentityAnnouncementBannerComposer_Factory INSTANCE = new OneIdentityAnnouncementBannerComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static OneIdentityAnnouncementBannerComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OneIdentityAnnouncementBannerComposer newInstance() {
        return new OneIdentityAnnouncementBannerComposer();
    }

    @Override // xt3.InterfaceC83974a
    public OneIdentityAnnouncementBannerComposer get() {
        return newInstance();
    }
}
