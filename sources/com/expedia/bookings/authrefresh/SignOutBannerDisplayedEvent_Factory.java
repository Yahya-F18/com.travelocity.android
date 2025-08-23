package com.expedia.bookings.authrefresh;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SignOutBannerDisplayedEvent_Factory implements InterfaceC86007c<SignOutBannerDisplayedEvent> {

    public static final class InstanceHolder {
        private static final SignOutBannerDisplayedEvent_Factory INSTANCE = new SignOutBannerDisplayedEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static SignOutBannerDisplayedEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SignOutBannerDisplayedEvent newInstance() {
        return new SignOutBannerDisplayedEvent();
    }

    @Override // xt3.InterfaceC83974a
    public SignOutBannerDisplayedEvent get() {
        return newInstance();
    }
}
