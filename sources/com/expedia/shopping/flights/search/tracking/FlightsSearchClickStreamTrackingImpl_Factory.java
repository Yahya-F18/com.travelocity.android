package com.expedia.shopping.flights.search.tracking;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightsSearchClickStreamTrackingImpl_Factory implements InterfaceC86007c<FlightsSearchClickStreamTrackingImpl> {
    private final InterfaceC83974a<Tracker> clickStreamTrackerProvider;

    public FlightsSearchClickStreamTrackingImpl_Factory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickStreamTrackerProvider = interfaceC83974a;
    }

    public static FlightsSearchClickStreamTrackingImpl_Factory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new FlightsSearchClickStreamTrackingImpl_Factory(interfaceC83974a);
    }

    public static FlightsSearchClickStreamTrackingImpl newInstance(Tracker tracker) {
        return new FlightsSearchClickStreamTrackingImpl(tracker);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSearchClickStreamTrackingImpl get() {
        return newInstance(this.clickStreamTrackerProvider.get());
    }
}
