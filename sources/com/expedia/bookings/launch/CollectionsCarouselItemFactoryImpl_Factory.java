package com.expedia.bookings.launch;

import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CollectionsCarouselItemFactoryImpl_Factory implements InterfaceC86007c<CollectionsCarouselItemFactoryImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<CollectionsBucketingHelper> collectionsBucketingHelperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CollectionsCarouselItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<CollectionsBucketingHelper> interfaceC83974a2, InterfaceC83974a<BrandNameProvider> interfaceC83974a3) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.collectionsBucketingHelperProvider = interfaceC83974a2;
        this.brandNameProvider = interfaceC83974a3;
    }

    public static CollectionsCarouselItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<CollectionsBucketingHelper> interfaceC83974a2, InterfaceC83974a<BrandNameProvider> interfaceC83974a3) {
        return new CollectionsCarouselItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CollectionsCarouselItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator, CollectionsBucketingHelper collectionsBucketingHelper, BrandNameProvider brandNameProvider) {
        return new CollectionsCarouselItemFactoryImpl(tnLEvaluator, collectionsBucketingHelper, brandNameProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CollectionsCarouselItemFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.collectionsBucketingHelperProvider.get(), this.brandNameProvider.get());
    }
}
