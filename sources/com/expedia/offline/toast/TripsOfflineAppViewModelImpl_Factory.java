package com.expedia.offline.toast;

import com.expedia.bookings.androidcommon.tab.TabLayoutEventProducer;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.performance.TripsPerformanceTracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsOfflineAppViewModelImpl_Factory implements InterfaceC86007c<TripsOfflineAppViewModelImpl> {
    private final InterfaceC83974a<EGNetworkStatusProvider> networkStatusProvider;
    private final InterfaceC83974a<OfflineNetworkUtil> offlineNetworkUtilProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TabLayoutEventProducer> tabLayoutEventProducerProvider;
    private final InterfaceC83974a<TripsPerformanceTracker> tripsPerformanceTrackerProvider;

    public TripsOfflineAppViewModelImpl_Factory(InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TabLayoutEventProducer> interfaceC83974a3, InterfaceC83974a<TripsPerformanceTracker> interfaceC83974a4, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a5) {
        this.networkStatusProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.tabLayoutEventProducerProvider = interfaceC83974a3;
        this.tripsPerformanceTrackerProvider = interfaceC83974a4;
        this.offlineNetworkUtilProvider = interfaceC83974a5;
    }

    public static TripsOfflineAppViewModelImpl_Factory create(InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TabLayoutEventProducer> interfaceC83974a3, InterfaceC83974a<TripsPerformanceTracker> interfaceC83974a4, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a5) {
        return new TripsOfflineAppViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TripsOfflineAppViewModelImpl newInstance(EGNetworkStatusProvider eGNetworkStatusProvider, StringSource stringSource, TabLayoutEventProducer tabLayoutEventProducer, TripsPerformanceTracker tripsPerformanceTracker, OfflineNetworkUtil offlineNetworkUtil) {
        return new TripsOfflineAppViewModelImpl(eGNetworkStatusProvider, stringSource, tabLayoutEventProducer, tripsPerformanceTracker, offlineNetworkUtil);
    }

    @Override // xt3.InterfaceC83974a
    public TripsOfflineAppViewModelImpl get() {
        return newInstance(this.networkStatusProvider.get(), this.stringSourceProvider.get(), this.tabLayoutEventProducerProvider.get(), this.tripsPerformanceTrackerProvider.get(), this.offlineNetworkUtilProvider.get());
    }
}
