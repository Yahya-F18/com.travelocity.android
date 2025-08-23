package com.expedia.dealdiscovery.presentation.viewmodel;

import androidx.view.C4135s0;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.dealdiscovery.analytics.DealDestinationTrackingProvider;
import com.expedia.dealdiscovery.util.DealsTrackingChangeListener;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Tracker;
import dx1.C23616b;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDestinationViewModel_Factory implements InterfaceC86007c<DealDestinationViewModel> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;
    private final InterfaceC83974a<DealsTrackingChangeListener> dealsTrackingChangeListenerProvider;
    private final InterfaceC83974a<C23616b.b> destinationViewModelFactoryProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<DealDestinationTrackingProvider> trackingProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public DealDestinationViewModel_Factory(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<Tracker> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3, InterfaceC83974a<RemoteLogger> interfaceC83974a4, InterfaceC83974a<C4135s0> interfaceC83974a5, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a6, InterfaceC83974a<DealsTrackingChangeListener> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a8, InterfaceC83974a<DealDestinationTrackingProvider> interfaceC83974a9, InterfaceC83974a<C23616b.b> interfaceC83974a10) {
        this.gsonProvider = interfaceC83974a;
        this.clickstreamTrackerProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
        this.remoteLoggerProvider = interfaceC83974a4;
        this.savedStateHandleProvider = interfaceC83974a5;
        this.userStateManagerProvider = interfaceC83974a6;
        this.dealsTrackingChangeListenerProvider = interfaceC83974a7;
        this.userLoginStateChangeListenerProvider = interfaceC83974a8;
        this.trackingProvider = interfaceC83974a9;
        this.destinationViewModelFactoryProvider = interfaceC83974a10;
    }

    public static DealDestinationViewModel_Factory create(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<Tracker> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3, InterfaceC83974a<RemoteLogger> interfaceC83974a4, InterfaceC83974a<C4135s0> interfaceC83974a5, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a6, InterfaceC83974a<DealsTrackingChangeListener> interfaceC83974a7, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a8, InterfaceC83974a<DealDestinationTrackingProvider> interfaceC83974a9, InterfaceC83974a<C23616b.b> interfaceC83974a10) {
        return new DealDestinationViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static DealDestinationViewModel newInstance(C19427e c19427e, Tracker tracker, InterfaceC72640c0 interfaceC72640c0, RemoteLogger remoteLogger, C4135s0 c4135s0, IBaseUserStateManager iBaseUserStateManager, DealsTrackingChangeListener dealsTrackingChangeListener, UserLoginStateChangeListener userLoginStateChangeListener, DealDestinationTrackingProvider dealDestinationTrackingProvider, C23616b.b bVar) {
        return new DealDestinationViewModel(c19427e, tracker, interfaceC72640c0, remoteLogger, c4135s0, iBaseUserStateManager, dealsTrackingChangeListener, userLoginStateChangeListener, dealDestinationTrackingProvider, bVar);
    }

    @Override // xt3.InterfaceC83974a
    public DealDestinationViewModel get() {
        return newInstance(this.gsonProvider.get(), this.clickstreamTrackerProvider.get(), this.rumTrackerProvider.get(), this.remoteLoggerProvider.get(), this.savedStateHandleProvider.get(), this.userStateManagerProvider.get(), this.dealsTrackingChangeListenerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.trackingProvider.get(), this.destinationViewModelFactoryProvider.get());
    }
}
