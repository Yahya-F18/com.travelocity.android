package com.expedia.bookings.launch.trip;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SavedUpComingTripsItemFactoryImpl_Factory implements InterfaceC86007c<SavedUpComingTripsItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final SavedUpComingTripsItemFactoryImpl_Factory INSTANCE = new SavedUpComingTripsItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SavedUpComingTripsItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SavedUpComingTripsItemFactoryImpl newInstance() {
        return new SavedUpComingTripsItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SavedUpComingTripsItemFactoryImpl get() {
        return newInstance();
    }
}
