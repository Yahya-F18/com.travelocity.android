package com.expedia.bookings.itin.tripstore.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsHasher_Factory implements InterfaceC86007c<TripsHasher> {

    public static final class InstanceHolder {
        private static final TripsHasher_Factory INSTANCE = new TripsHasher_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsHasher_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsHasher newInstance() {
        return new TripsHasher();
    }

    @Override // xt3.InterfaceC83974a
    public TripsHasher get() {
        return newInstance();
    }
}
