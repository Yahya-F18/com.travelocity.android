package com.expedia.bookings.storefront.lxactivityrecommendations;

import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LxActivityRecommendationsBucketingHelperImpl_Factory implements InterfaceC86007c<LxActivityRecommendationsBucketingHelperImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<RecommendationsPlacementIdProvider> placementIdProvider;

    public LxActivityRecommendationsBucketingHelperImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<RecommendationsPlacementIdProvider> interfaceC83974a2) {
        this.brandNameProvider = interfaceC83974a;
        this.placementIdProvider = interfaceC83974a2;
    }

    public static LxActivityRecommendationsBucketingHelperImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<RecommendationsPlacementIdProvider> interfaceC83974a2) {
        return new LxActivityRecommendationsBucketingHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static LxActivityRecommendationsBucketingHelperImpl newInstance(BrandNameProvider brandNameProvider, RecommendationsPlacementIdProvider recommendationsPlacementIdProvider) {
        return new LxActivityRecommendationsBucketingHelperImpl(brandNameProvider, recommendationsPlacementIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LxActivityRecommendationsBucketingHelperImpl get() {
        return newInstance(this.brandNameProvider.get(), this.placementIdProvider.get());
    }
}
