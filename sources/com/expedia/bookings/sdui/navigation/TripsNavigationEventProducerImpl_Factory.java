package com.expedia.bookings.sdui.navigation;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsNavigationEventProducerImpl_Factory implements InterfaceC86007c<TripsNavigationEventProducerImpl> {

    public static final class InstanceHolder {
        private static final TripsNavigationEventProducerImpl_Factory INSTANCE = new TripsNavigationEventProducerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsNavigationEventProducerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsNavigationEventProducerImpl newInstance() {
        return new TripsNavigationEventProducerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsNavigationEventProducerImpl get() {
        return newInstance();
    }
}
