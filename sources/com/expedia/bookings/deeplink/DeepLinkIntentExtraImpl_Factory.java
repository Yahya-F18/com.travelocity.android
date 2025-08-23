package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkIntentExtraImpl_Factory implements InterfaceC86007c<DeepLinkIntentExtraImpl> {

    public static final class InstanceHolder {
        private static final DeepLinkIntentExtraImpl_Factory INSTANCE = new DeepLinkIntentExtraImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static DeepLinkIntentExtraImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeepLinkIntentExtraImpl newInstance() {
        return new DeepLinkIntentExtraImpl();
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkIntentExtraImpl get() {
        return newInstance();
    }
}
