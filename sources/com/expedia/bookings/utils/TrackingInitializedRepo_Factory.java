package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TrackingInitializedRepo_Factory implements InterfaceC86007c<TrackingInitializedRepo> {

    public static final class InstanceHolder {
        private static final TrackingInitializedRepo_Factory INSTANCE = new TrackingInitializedRepo_Factory();

        private InstanceHolder() {
        }
    }

    public static TrackingInitializedRepo_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TrackingInitializedRepo newInstance() {
        return new TrackingInitializedRepo();
    }

    @Override // xt3.InterfaceC83974a
    public TrackingInitializedRepo get() {
        return newInstance();
    }
}
