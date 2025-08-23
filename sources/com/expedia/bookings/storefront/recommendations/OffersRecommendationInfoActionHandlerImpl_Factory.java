package com.expedia.bookings.storefront.recommendations;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OffersRecommendationInfoActionHandlerImpl_Factory implements InterfaceC86007c<OffersRecommendationInfoActionHandlerImpl> {

    public static final class InstanceHolder {
        private static final OffersRecommendationInfoActionHandlerImpl_Factory INSTANCE = new OffersRecommendationInfoActionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static OffersRecommendationInfoActionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OffersRecommendationInfoActionHandlerImpl newInstance() {
        return new OffersRecommendationInfoActionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public OffersRecommendationInfoActionHandlerImpl get() {
        return newInstance();
    }
}
