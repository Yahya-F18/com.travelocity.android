package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelper;
import com.expedia.bookings.storefront.lxactivityrecommendations.LxActivityRecommendationsBucketingHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideLxActivityRecommendationsBucketingHelperFactory implements InterfaceC86007c<LxActivityRecommendationsBucketingHelper> {
    private final InterfaceC83974a<LxActivityRecommendationsBucketingHelperImpl> implProvider;

    public AppModule_ProvideLxActivityRecommendationsBucketingHelperFactory(InterfaceC83974a<LxActivityRecommendationsBucketingHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideLxActivityRecommendationsBucketingHelperFactory create(InterfaceC83974a<LxActivityRecommendationsBucketingHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideLxActivityRecommendationsBucketingHelperFactory(interfaceC83974a);
    }

    public static LxActivityRecommendationsBucketingHelper provideLxActivityRecommendationsBucketingHelper(LxActivityRecommendationsBucketingHelperImpl lxActivityRecommendationsBucketingHelperImpl) {
        return (LxActivityRecommendationsBucketingHelper) C86010f.m270122e(AppModule.INSTANCE.provideLxActivityRecommendationsBucketingHelper(lxActivityRecommendationsBucketingHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LxActivityRecommendationsBucketingHelper get() {
        return provideLxActivityRecommendationsBucketingHelper(this.implProvider.get());
    }
}
