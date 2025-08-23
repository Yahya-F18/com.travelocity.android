package com.expedia.bookings.data.sdui.trips;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsCarouselSubHeadingFactoryImpl_Factory implements InterfaceC86007c<SDUITripsCarouselSubHeadingFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUITripsCarouselSubHeadingFactoryImpl_Factory INSTANCE = new SDUITripsCarouselSubHeadingFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUITripsCarouselSubHeadingFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUITripsCarouselSubHeadingFactoryImpl newInstance() {
        return new SDUITripsCarouselSubHeadingFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsCarouselSubHeadingFactoryImpl get() {
        return newInstance();
    }
}
