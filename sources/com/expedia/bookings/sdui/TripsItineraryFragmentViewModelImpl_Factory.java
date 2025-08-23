package com.expedia.bookings.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsItineraryFragmentViewModelImpl_Factory implements InterfaceC86007c<TripsItineraryFragmentViewModelImpl> {

    public static final class InstanceHolder {
        private static final TripsItineraryFragmentViewModelImpl_Factory INSTANCE = new TripsItineraryFragmentViewModelImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsItineraryFragmentViewModelImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsItineraryFragmentViewModelImpl newInstance() {
        return new TripsItineraryFragmentViewModelImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsItineraryFragmentViewModelImpl get() {
        return newInstance();
    }
}
