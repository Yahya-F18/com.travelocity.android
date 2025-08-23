package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProvider;
import com.expedia.bookings.storefront.common.RecommendationsPlacementIdProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideRecommendationsPlacementIdProviderFactory implements InterfaceC86007c<RecommendationsPlacementIdProvider> {
    private final InterfaceC83974a<RecommendationsPlacementIdProviderImpl> implProvider;

    public AppModule_ProvideRecommendationsPlacementIdProviderFactory(InterfaceC83974a<RecommendationsPlacementIdProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideRecommendationsPlacementIdProviderFactory create(InterfaceC83974a<RecommendationsPlacementIdProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideRecommendationsPlacementIdProviderFactory(interfaceC83974a);
    }

    public static RecommendationsPlacementIdProvider provideRecommendationsPlacementIdProvider(RecommendationsPlacementIdProviderImpl recommendationsPlacementIdProviderImpl) {
        return (RecommendationsPlacementIdProvider) C86010f.m270122e(AppModule.INSTANCE.provideRecommendationsPlacementIdProvider(recommendationsPlacementIdProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RecommendationsPlacementIdProvider get() {
        return provideRecommendationsPlacementIdProvider(this.implProvider.get());
    }
}
