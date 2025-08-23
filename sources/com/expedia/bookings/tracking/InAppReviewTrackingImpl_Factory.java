package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InAppReviewTrackingImpl_Factory implements InterfaceC86007c<InAppReviewTrackingImpl> {

    public static final class InstanceHolder {
        private static final InAppReviewTrackingImpl_Factory INSTANCE = new InAppReviewTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static InAppReviewTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InAppReviewTrackingImpl newInstance() {
        return new InAppReviewTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public InAppReviewTrackingImpl get() {
        return newInstance();
    }
}
