package com.expedia.bookings.sdui.multipane;

import com.expedia.analytics.tracking.GrowthTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsMultiPaneViewModelImpl_Factory implements InterfaceC86007c<TripsMultiPaneViewModelImpl> {
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;

    public TripsMultiPaneViewModelImpl_Factory(InterfaceC83974a<GrowthTracking> interfaceC83974a) {
        this.growthTrackingProvider = interfaceC83974a;
    }

    public static TripsMultiPaneViewModelImpl_Factory create(InterfaceC83974a<GrowthTracking> interfaceC83974a) {
        return new TripsMultiPaneViewModelImpl_Factory(interfaceC83974a);
    }

    public static TripsMultiPaneViewModelImpl newInstance(GrowthTracking growthTracking) {
        return new TripsMultiPaneViewModelImpl(growthTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripsMultiPaneViewModelImpl get() {
        return newInstance(this.growthTrackingProvider.get());
    }
}
