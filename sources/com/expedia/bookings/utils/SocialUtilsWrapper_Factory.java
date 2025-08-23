package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SocialUtilsWrapper_Factory implements InterfaceC86007c<SocialUtilsWrapper> {

    public static final class InstanceHolder {
        private static final SocialUtilsWrapper_Factory INSTANCE = new SocialUtilsWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static SocialUtilsWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SocialUtilsWrapper newInstance() {
        return new SocialUtilsWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public SocialUtilsWrapper get() {
        return newInstance();
    }
}
