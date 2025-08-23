package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TravelStoryCarouselComposer_Factory implements InterfaceC86007c<TravelStoryCarouselComposer> {
    private final InterfaceC83974a<TravelStoryTracking> travelStoryTrackingProvider;

    public TravelStoryCarouselComposer_Factory(InterfaceC83974a<TravelStoryTracking> interfaceC83974a) {
        this.travelStoryTrackingProvider = interfaceC83974a;
    }

    public static TravelStoryCarouselComposer_Factory create(InterfaceC83974a<TravelStoryTracking> interfaceC83974a) {
        return new TravelStoryCarouselComposer_Factory(interfaceC83974a);
    }

    public static TravelStoryCarouselComposer newInstance(TravelStoryTracking travelStoryTracking) {
        return new TravelStoryCarouselComposer(travelStoryTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TravelStoryCarouselComposer get() {
        return newInstance(this.travelStoryTrackingProvider.get());
    }
}
