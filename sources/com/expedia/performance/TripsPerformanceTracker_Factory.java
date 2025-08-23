package com.expedia.performance;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.offline.util.OfflineNetworkUtil;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsPerformanceTracker_Factory implements InterfaceC86007c<TripsPerformanceTracker> {
    private final InterfaceC83974a<OfflineNetworkUtil> offlineNetworkUtilProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsKeyComponents> tripsComponentsProvider;

    public TripsPerformanceTracker_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<TripsKeyComponents> interfaceC83974a2, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.rumTrackerProvider = interfaceC83974a;
        this.tripsComponentsProvider = interfaceC83974a2;
        this.offlineNetworkUtilProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static TripsPerformanceTracker_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a, InterfaceC83974a<TripsKeyComponents> interfaceC83974a2, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new TripsPerformanceTracker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsPerformanceTracker newInstance(InterfaceC72640c0 interfaceC72640c0, TripsKeyComponents tripsKeyComponents, OfflineNetworkUtil offlineNetworkUtil, TnLEvaluator tnLEvaluator) {
        return new TripsPerformanceTracker(interfaceC72640c0, tripsKeyComponents, offlineNetworkUtil, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsPerformanceTracker get() {
        return newInstance(this.rumTrackerProvider.get(), this.tripsComponentsProvider.get(), this.offlineNetworkUtilProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
