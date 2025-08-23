package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsCarouselItemFactoryImpl_Factory implements InterfaceC86007c<TripsCarouselItemFactoryImpl> {
    private final InterfaceC83974a<TripsImageTopCardFactory> imageTopCardFactoryProvider;
    private final InterfaceC83974a<IFetchResources> resourceFetcherProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;
    private final InterfaceC83974a<ScreenDimensionSource> screenDimensionSourceProvider;
    private final InterfaceC83974a<TripsSlimCardFactory> slimCardFactoryProvider;

    public TripsCarouselItemFactoryImpl_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<ResourceFinder> interfaceC83974a2, InterfaceC83974a<TripsImageTopCardFactory> interfaceC83974a3, InterfaceC83974a<TripsSlimCardFactory> interfaceC83974a4, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a5) {
        this.resourceFetcherProvider = interfaceC83974a;
        this.resourceFinderProvider = interfaceC83974a2;
        this.imageTopCardFactoryProvider = interfaceC83974a3;
        this.slimCardFactoryProvider = interfaceC83974a4;
        this.screenDimensionSourceProvider = interfaceC83974a5;
    }

    public static TripsCarouselItemFactoryImpl_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a, InterfaceC83974a<ResourceFinder> interfaceC83974a2, InterfaceC83974a<TripsImageTopCardFactory> interfaceC83974a3, InterfaceC83974a<TripsSlimCardFactory> interfaceC83974a4, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a5) {
        return new TripsCarouselItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TripsCarouselItemFactoryImpl newInstance(IFetchResources iFetchResources, ResourceFinder resourceFinder, TripsImageTopCardFactory tripsImageTopCardFactory, TripsSlimCardFactory tripsSlimCardFactory, ScreenDimensionSource screenDimensionSource) {
        return new TripsCarouselItemFactoryImpl(iFetchResources, resourceFinder, tripsImageTopCardFactory, tripsSlimCardFactory, screenDimensionSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsCarouselItemFactoryImpl get() {
        return newInstance(this.resourceFetcherProvider.get(), this.resourceFinderProvider.get(), this.imageTopCardFactoryProvider.get(), this.slimCardFactoryProvider.get(), this.screenDimensionSourceProvider.get());
    }
}
