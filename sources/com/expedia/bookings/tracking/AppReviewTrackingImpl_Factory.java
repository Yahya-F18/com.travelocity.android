package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AppReviewTrackingImpl_Factory implements InterfaceC86007c<AppReviewTrackingImpl> {

    public static final class InstanceHolder {
        private static final AppReviewTrackingImpl_Factory INSTANCE = new AppReviewTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static AppReviewTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppReviewTrackingImpl newInstance() {
        return new AppReviewTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public AppReviewTrackingImpl get() {
        return newInstance();
    }
}
