package com.expedia.performance;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.tnl.TnLEvaluator;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsTemplatePerformanceTracker_Factory implements InterfaceC86007c<TripsTemplatePerformanceTracker> {
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TripsTemplatePerformanceTracker_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.rumTrackerProvider = interfaceC83974a;
        this.networkUtilProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static TripsTemplatePerformanceTracker_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new TripsTemplatePerformanceTracker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTemplatePerformanceTracker newInstance(InterfaceC72640c0 interfaceC72640c0, NetworkUtil networkUtil, TnLEvaluator tnLEvaluator) {
        return new TripsTemplatePerformanceTracker(interfaceC72640c0, networkUtil, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTemplatePerformanceTracker get() {
        return newInstance(this.rumTrackerProvider.get(), this.networkUtilProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
