package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.collections.PackagesCollectionCarouselAnalyticsActionHandlerImpl;
import com.expedia.bookings.tracking.PackagesCollectionCarouselAnalyticsActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvidesPackagesCollectionCarouselAnalyticsActionHandlerFactory */
/* loaded from: classes4.dex */
public final class C10782x59bd7dcd implements InterfaceC86007c<PackagesCollectionCarouselAnalyticsActionHandler> {
    private final InterfaceC83974a<PackagesCollectionCarouselAnalyticsActionHandlerImpl> implProvider;

    public C10782x59bd7dcd(InterfaceC83974a<PackagesCollectionCarouselAnalyticsActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10782x59bd7dcd create(InterfaceC83974a<PackagesCollectionCarouselAnalyticsActionHandlerImpl> interfaceC83974a) {
        return new C10782x59bd7dcd(interfaceC83974a);
    }

    public static PackagesCollectionCarouselAnalyticsActionHandler providesPackagesCollectionCarouselAnalyticsActionHandler(PackagesCollectionCarouselAnalyticsActionHandlerImpl packagesCollectionCarouselAnalyticsActionHandlerImpl) {
        return (PackagesCollectionCarouselAnalyticsActionHandler) C86010f.m270122e(AppModule.INSTANCE.providesPackagesCollectionCarouselAnalyticsActionHandler(packagesCollectionCarouselAnalyticsActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCollectionCarouselAnalyticsActionHandler get() {
        return providesPackagesCollectionCarouselAnalyticsActionHandler(this.implProvider.get());
    }
}
