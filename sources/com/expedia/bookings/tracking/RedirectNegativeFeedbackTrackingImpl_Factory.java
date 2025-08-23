package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RedirectNegativeFeedbackTrackingImpl_Factory implements InterfaceC86007c<RedirectNegativeFeedbackTrackingImpl> {

    public static final class InstanceHolder {
        private static final RedirectNegativeFeedbackTrackingImpl_Factory INSTANCE = new RedirectNegativeFeedbackTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static RedirectNegativeFeedbackTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RedirectNegativeFeedbackTrackingImpl newInstance() {
        return new RedirectNegativeFeedbackTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public RedirectNegativeFeedbackTrackingImpl get() {
        return newInstance();
    }
}
