package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.collections.CollectionsBucketingHelper;
import com.expedia.bookings.storefront.collections.CollectionsBucketingHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideCollectionsBucketingHelperFactory implements InterfaceC86007c<CollectionsBucketingHelper> {
    private final InterfaceC83974a<CollectionsBucketingHelperImpl> implProvider;

    public AppModule_ProvideCollectionsBucketingHelperFactory(InterfaceC83974a<CollectionsBucketingHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideCollectionsBucketingHelperFactory create(InterfaceC83974a<CollectionsBucketingHelperImpl> interfaceC83974a) {
        return new AppModule_ProvideCollectionsBucketingHelperFactory(interfaceC83974a);
    }

    public static CollectionsBucketingHelper provideCollectionsBucketingHelper(CollectionsBucketingHelperImpl collectionsBucketingHelperImpl) {
        return (CollectionsBucketingHelper) C86010f.m270122e(AppModule.INSTANCE.provideCollectionsBucketingHelper(collectionsBucketingHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CollectionsBucketingHelper get() {
        return provideCollectionsBucketingHelper(this.implProvider.get());
    }
}
