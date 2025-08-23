package com.expedia.p125lx.infosite.reviews.filter;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LXReviewsFilterMapperImpl_Factory implements InterfaceC86007c<LXReviewsFilterMapperImpl> {

    public static final class InstanceHolder {
        private static final LXReviewsFilterMapperImpl_Factory INSTANCE = new LXReviewsFilterMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static LXReviewsFilterMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXReviewsFilterMapperImpl newInstance() {
        return new LXReviewsFilterMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public LXReviewsFilterMapperImpl get() {
        return newInstance();
    }
}
