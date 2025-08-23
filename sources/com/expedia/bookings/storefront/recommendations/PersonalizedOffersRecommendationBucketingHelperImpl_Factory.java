package com.expedia.bookings.storefront.recommendations;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PersonalizedOffersRecommendationBucketingHelperImpl_Factory implements InterfaceC86007c<PersonalizedOffersRecommendationBucketingHelperImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PersonalizedOffersRecommendationBucketingHelperImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.brandNameProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static PersonalizedOffersRecommendationBucketingHelperImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new PersonalizedOffersRecommendationBucketingHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PersonalizedOffersRecommendationBucketingHelperImpl newInstance(BrandNameProvider brandNameProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a) {
        return new PersonalizedOffersRecommendationBucketingHelperImpl(brandNameProvider, interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public PersonalizedOffersRecommendationBucketingHelperImpl get() {
        return newInstance(this.brandNameProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider));
    }
}
