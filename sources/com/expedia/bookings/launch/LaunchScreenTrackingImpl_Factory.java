package com.expedia.bookings.launch;

import com.expedia.bookings.itin.tracking.TripTrackingUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchScreenTrackingImpl_Factory implements InterfaceC86007c<LaunchScreenTrackingImpl> {
    private final InterfaceC83974a<TripTrackingUtils> tripTrackingUtilsProvider;

    public LaunchScreenTrackingImpl_Factory(InterfaceC83974a<TripTrackingUtils> interfaceC83974a) {
        this.tripTrackingUtilsProvider = interfaceC83974a;
    }

    public static LaunchScreenTrackingImpl_Factory create(InterfaceC83974a<TripTrackingUtils> interfaceC83974a) {
        return new LaunchScreenTrackingImpl_Factory(interfaceC83974a);
    }

    public static LaunchScreenTrackingImpl newInstance(TripTrackingUtils tripTrackingUtils) {
        return new LaunchScreenTrackingImpl(tripTrackingUtils);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchScreenTrackingImpl get() {
        return newInstance(this.tripTrackingUtilsProvider.get());
    }
}
