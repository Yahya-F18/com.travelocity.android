package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsCarouselContainerFactoryImpl_Factory implements InterfaceC86007c<SDUITripsCarouselContainerFactoryImpl> {
    private final InterfaceC83974a<SDUITripsCarouselSubHeadingFactory> carouselSubHeadingFactoryProvider;
    private final InterfaceC83974a<SDUITripsImageTopCardFactory> imageTopCardFactoryProvider;
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;
    private final InterfaceC83974a<SDUITripsSlimCardFactory> slimCardFactoryProvider;

    public SDUITripsCarouselContainerFactoryImpl_Factory(InterfaceC83974a<SDUITripsImageTopCardFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsCarouselSubHeadingFactory> interfaceC83974a3, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a4) {
        this.imageTopCardFactoryProvider = interfaceC83974a;
        this.slimCardFactoryProvider = interfaceC83974a2;
        this.carouselSubHeadingFactoryProvider = interfaceC83974a3;
        this.impressionAnalyticsFactoryProvider = interfaceC83974a4;
    }

    public static SDUITripsCarouselContainerFactoryImpl_Factory create(InterfaceC83974a<SDUITripsImageTopCardFactory> interfaceC83974a, InterfaceC83974a<SDUITripsSlimCardFactory> interfaceC83974a2, InterfaceC83974a<SDUITripsCarouselSubHeadingFactory> interfaceC83974a3, InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a4) {
        return new SDUITripsCarouselContainerFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static SDUITripsCarouselContainerFactoryImpl newInstance(SDUITripsImageTopCardFactory sDUITripsImageTopCardFactory, SDUITripsSlimCardFactory sDUITripsSlimCardFactory, SDUITripsCarouselSubHeadingFactory sDUITripsCarouselSubHeadingFactory, SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory) {
        return new SDUITripsCarouselContainerFactoryImpl(sDUITripsImageTopCardFactory, sDUITripsSlimCardFactory, sDUITripsCarouselSubHeadingFactory, sDUIImpressionAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsCarouselContainerFactoryImpl get() {
        return newInstance(this.imageTopCardFactoryProvider.get(), this.slimCardFactoryProvider.get(), this.carouselSubHeadingFactoryProvider.get(), this.impressionAnalyticsFactoryProvider.get());
    }
}
