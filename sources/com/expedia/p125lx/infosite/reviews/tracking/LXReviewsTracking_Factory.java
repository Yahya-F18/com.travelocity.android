package com.expedia.p125lx.infosite.reviews.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsTracking_Factory implements InterfaceC86007c<LXReviewsTracking> {

    public static final class InstanceHolder {
        private static final LXReviewsTracking_Factory INSTANCE = new LXReviewsTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static LXReviewsTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXReviewsTracking newInstance() {
        return new LXReviewsTracking();
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsTracking get() {
        return newInstance();
    }
}
