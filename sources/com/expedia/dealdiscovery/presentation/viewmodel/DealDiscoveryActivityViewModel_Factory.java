package com.expedia.dealdiscovery.presentation.viewmodel;

import androidx.view.C4135s0;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.dealdiscovery.analytics.DealDiscoveryTrackingProvider;
import com.expedia.dealdiscovery.util.DealsSearchInputDataStore;
import com.expedia.dealdiscovery.util.DealsTrackingChangeNotifier;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Tracker;
import dx1.C23618c;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDiscoveryActivityViewModel_Factory implements InterfaceC86007c<DealDiscoveryActivityViewModel> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<DealsSearchInputDataStore> dealsSearchInputDataStoreProvider;
    private final InterfaceC83974a<DealsTrackingChangeNotifier> dealsTrackingChangeNotifierProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<C23618c.a> listingUiModelFactoryProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<DealDiscoveryTrackingProvider> trackingProvider;

    public DealDiscoveryActivityViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<Tracker> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<RemoteLogger> interfaceC83974a5, InterfaceC83974a<DealsTrackingChangeNotifier> interfaceC83974a6, InterfaceC83974a<DealsSearchInputDataStore> interfaceC83974a7, InterfaceC83974a<DealDiscoveryTrackingProvider> interfaceC83974a8, InterfaceC83974a<C23618c.a> interfaceC83974a9) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
        this.clickstreamTrackerProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
        this.remoteLoggerProvider = interfaceC83974a5;
        this.dealsTrackingChangeNotifierProvider = interfaceC83974a6;
        this.dealsSearchInputDataStoreProvider = interfaceC83974a7;
        this.trackingProvider = interfaceC83974a8;
        this.listingUiModelFactoryProvider = interfaceC83974a9;
    }

    public static DealDiscoveryActivityViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<Tracker> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<RemoteLogger> interfaceC83974a5, InterfaceC83974a<DealsTrackingChangeNotifier> interfaceC83974a6, InterfaceC83974a<DealsSearchInputDataStore> interfaceC83974a7, InterfaceC83974a<DealDiscoveryTrackingProvider> interfaceC83974a8, InterfaceC83974a<C23618c.a> interfaceC83974a9) {
        return new DealDiscoveryActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static DealDiscoveryActivityViewModel newInstance(C4135s0 c4135s0, C19427e c19427e, Tracker tracker, InterfaceC72640c0 interfaceC72640c0, RemoteLogger remoteLogger, DealsTrackingChangeNotifier dealsTrackingChangeNotifier, DealsSearchInputDataStore dealsSearchInputDataStore, DealDiscoveryTrackingProvider dealDiscoveryTrackingProvider, C23618c.a aVar) {
        return new DealDiscoveryActivityViewModel(c4135s0, c19427e, tracker, interfaceC72640c0, remoteLogger, dealsTrackingChangeNotifier, dealsSearchInputDataStore, dealDiscoveryTrackingProvider, aVar);
    }

    @Override // xt3.InterfaceC83974a
    public DealDiscoveryActivityViewModel get() {
        return newInstance(this.savedStateHandleProvider.get(), this.gsonProvider.get(), this.clickstreamTrackerProvider.get(), this.rumTrackerProvider.get(), this.remoteLoggerProvider.get(), this.dealsTrackingChangeNotifierProvider.get(), this.dealsSearchInputDataStoreProvider.get(), this.trackingProvider.get(), this.listingUiModelFactoryProvider.get());
    }
}
