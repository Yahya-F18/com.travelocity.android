package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.recommendations.PersonalizedOffersRecommendationBucketingHelper;
import com.expedia.bookings.storefront.recommendations.PersonalizedOffersRecommendationBucketingHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvidePersonalizedOffersRecommendationBucketingHelperFactory */
/* loaded from: classes4.dex */
public final class C10777x558cf2d3 implements InterfaceC86007c<PersonalizedOffersRecommendationBucketingHelper> {
    private final InterfaceC83974a<PersonalizedOffersRecommendationBucketingHelperImpl> implProvider;

    public C10777x558cf2d3(InterfaceC83974a<PersonalizedOffersRecommendationBucketingHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10777x558cf2d3 create(InterfaceC83974a<PersonalizedOffersRecommendationBucketingHelperImpl> interfaceC83974a) {
        return new C10777x558cf2d3(interfaceC83974a);
    }

    public static PersonalizedOffersRecommendationBucketingHelper providePersonalizedOffersRecommendationBucketingHelper(PersonalizedOffersRecommendationBucketingHelperImpl personalizedOffersRecommendationBucketingHelperImpl) {
        return (PersonalizedOffersRecommendationBucketingHelper) C86010f.m270122e(AppModule.INSTANCE.providePersonalizedOffersRecommendationBucketingHelper(personalizedOffersRecommendationBucketingHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PersonalizedOffersRecommendationBucketingHelper get() {
        return providePersonalizedOffersRecommendationBucketingHelper(this.implProvider.get());
    }
}
