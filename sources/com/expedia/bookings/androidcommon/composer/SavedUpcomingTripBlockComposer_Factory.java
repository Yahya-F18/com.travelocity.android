package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SavedUpcomingTripBlockComposer_Factory implements InterfaceC86007c<SavedUpcomingTripBlockComposer> {

    public static final class InstanceHolder {
        private static final SavedUpcomingTripBlockComposer_Factory INSTANCE = new SavedUpcomingTripBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static SavedUpcomingTripBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SavedUpcomingTripBlockComposer newInstance() {
        return new SavedUpcomingTripBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public SavedUpcomingTripBlockComposer get() {
        return newInstance();
    }
}
