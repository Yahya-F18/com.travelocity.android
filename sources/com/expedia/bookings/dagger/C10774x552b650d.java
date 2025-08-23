package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactory;
import com.expedia.bookings.storefront.categoricalrecommendations.CategoricalRecommendationsItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvideCategoricalRecommendationsBucketingHelperFactory */
/* loaded from: classes4.dex */
public final class C10774x552b650d implements InterfaceC86007c<CategoricalRecommendationsItemFactory> {
    private final InterfaceC83974a<CategoricalRecommendationsItemFactoryImpl> implProvider;

    public C10774x552b650d(InterfaceC83974a<CategoricalRecommendationsItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10774x552b650d create(InterfaceC83974a<CategoricalRecommendationsItemFactoryImpl> interfaceC83974a) {
        return new C10774x552b650d(interfaceC83974a);
    }

    public static CategoricalRecommendationsItemFactory provideCategoricalRecommendationsBucketingHelper(CategoricalRecommendationsItemFactoryImpl categoricalRecommendationsItemFactoryImpl) {
        return (CategoricalRecommendationsItemFactory) C86010f.m270122e(AppModule.INSTANCE.provideCategoricalRecommendationsBucketingHelper(categoricalRecommendationsItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CategoricalRecommendationsItemFactory get() {
        return provideCategoricalRecommendationsBucketingHelper(this.implProvider.get());
    }
}
