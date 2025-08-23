package com.expedia.flights.postAncillaryBooking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostPurchaseXPageIDInterceptor_Factory implements InterfaceC86007c<PostPurchaseXPageIDInterceptor> {

    public static final class InstanceHolder {
        private static final PostPurchaseXPageIDInterceptor_Factory INSTANCE = new PostPurchaseXPageIDInterceptor_Factory();

        private InstanceHolder() {
        }
    }

    public static PostPurchaseXPageIDInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PostPurchaseXPageIDInterceptor newInstance() {
        return new PostPurchaseXPageIDInterceptor();
    }

    @Override // xt3.InterfaceC83974a
    public PostPurchaseXPageIDInterceptor get() {
        return newInstance();
    }
}
