package com.expedia.bookings.storefront.common;

import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RecommendationsPlacementIdProviderImpl_Factory implements InterfaceC86007c<RecommendationsPlacementIdProviderImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;

    public RecommendationsPlacementIdProviderImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        this.brandNameProvider = interfaceC83974a;
    }

    public static RecommendationsPlacementIdProviderImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        return new RecommendationsPlacementIdProviderImpl_Factory(interfaceC83974a);
    }

    public static RecommendationsPlacementIdProviderImpl newInstance(BrandNameProvider brandNameProvider) {
        return new RecommendationsPlacementIdProviderImpl(brandNameProvider);
    }

    @Override // xt3.InterfaceC83974a
    public RecommendationsPlacementIdProviderImpl get() {
        return newInstance(this.brandNameProvider.get());
    }
}
