package com.expedia.trips.provider;

import android.app.Application;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.performance.TripsTemplatePerformanceTracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsTemplateLoadingStateProviderViewModel_Factory implements InterfaceC86007c<TripsTemplateLoadingStateProviderViewModel> {
    private final InterfaceC83974a<Application> applicationProvider;
    private final InterfaceC83974a<TripsTemplatePerformanceTracker> tripsTemplatePerformanceTrackerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public TripsTemplateLoadingStateProviderViewModel_Factory(InterfaceC83974a<Application> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<TripsTemplatePerformanceTracker> interfaceC83974a3) {
        this.applicationProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
        this.tripsTemplatePerformanceTrackerProvider = interfaceC83974a3;
    }

    public static TripsTemplateLoadingStateProviderViewModel_Factory create(InterfaceC83974a<Application> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<TripsTemplatePerformanceTracker> interfaceC83974a3) {
        return new TripsTemplateLoadingStateProviderViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTemplateLoadingStateProviderViewModel newInstance(Application application, UserLoginStateChangeListener userLoginStateChangeListener, TripsTemplatePerformanceTracker tripsTemplatePerformanceTracker) {
        return new TripsTemplateLoadingStateProviderViewModel(application, userLoginStateChangeListener, tripsTemplatePerformanceTracker);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTemplateLoadingStateProviderViewModel get() {
        return newInstance(this.applicationProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.tripsTemplatePerformanceTrackerProvider.get());
    }
}
