package com.expedia.flights.shared.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostPurchasePagerIdentityImpl_Factory implements InterfaceC86007c<PostPurchasePagerIdentityImpl> {

    public static final class InstanceHolder {
        private static final PostPurchasePagerIdentityImpl_Factory INSTANCE = new PostPurchasePagerIdentityImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PostPurchasePagerIdentityImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PostPurchasePagerIdentityImpl newInstance() {
        return new PostPurchasePagerIdentityImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PostPurchasePagerIdentityImpl get() {
        return newInstance();
    }
}
