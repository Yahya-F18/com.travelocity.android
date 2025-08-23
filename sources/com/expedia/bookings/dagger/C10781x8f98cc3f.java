package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.collections.FlightsCollectionCarouselAnalyticsActionHandlerImpl;
import com.expedia.bookings.tracking.FlightsCollectionCarouselAnalyticsActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvidesFlightsCollectionCarouselAnalyticsActionHandlerFactory */
/* loaded from: classes4.dex */
public final class C10781x8f98cc3f implements InterfaceC86007c<FlightsCollectionCarouselAnalyticsActionHandler> {
    private final InterfaceC83974a<FlightsCollectionCarouselAnalyticsActionHandlerImpl> implProvider;

    public C10781x8f98cc3f(InterfaceC83974a<FlightsCollectionCarouselAnalyticsActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10781x8f98cc3f create(InterfaceC83974a<FlightsCollectionCarouselAnalyticsActionHandlerImpl> interfaceC83974a) {
        return new C10781x8f98cc3f(interfaceC83974a);
    }

    public static FlightsCollectionCarouselAnalyticsActionHandler providesFlightsCollectionCarouselAnalyticsActionHandler(FlightsCollectionCarouselAnalyticsActionHandlerImpl flightsCollectionCarouselAnalyticsActionHandlerImpl) {
        return (FlightsCollectionCarouselAnalyticsActionHandler) C86010f.m270122e(AppModule.INSTANCE.providesFlightsCollectionCarouselAnalyticsActionHandler(flightsCollectionCarouselAnalyticsActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCollectionCarouselAnalyticsActionHandler get() {
        return providesFlightsCollectionCarouselAnalyticsActionHandler(this.implProvider.get());
    }
}
