package com.expedia.bookings.reviews.recycler.adapter.item.filter;

import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ReviewsFilterMapperImpl_Factory implements InterfaceC86007c<ReviewsFilterMapperImpl> {

    public static final class InstanceHolder {
        private static final ReviewsFilterMapperImpl_Factory INSTANCE = new ReviewsFilterMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ReviewsFilterMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReviewsFilterMapperImpl newInstance() {
        return new ReviewsFilterMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ReviewsFilterMapperImpl get() {
        return newInstance();
    }
}
