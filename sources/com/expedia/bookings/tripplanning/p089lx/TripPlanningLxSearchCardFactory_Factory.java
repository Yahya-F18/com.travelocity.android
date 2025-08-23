package com.expedia.bookings.tripplanning.p089lx;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.p125lx.common.LXNavigator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningLxSearchCardFactory_Factory implements InterfaceC86007c<TripPlanningLxSearchCardFactory> {
    private final InterfaceC83974a<LXNavigator> lxNavigatorProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;

    public TripPlanningLxSearchCardFactory_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a2, InterfaceC83974a<LXNavigator> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a2;
        this.lxNavigatorProvider = interfaceC83974a3;
    }

    public static TripPlanningLxSearchCardFactory_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a2, InterfaceC83974a<LXNavigator> interfaceC83974a3) {
        return new TripPlanningLxSearchCardFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripPlanningLxSearchCardFactory newInstance(StringSource stringSource, TripPlanningFoldersTracking tripPlanningFoldersTracking, LXNavigator lXNavigator) {
        return new TripPlanningLxSearchCardFactory(stringSource, tripPlanningFoldersTracking, lXNavigator);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningLxSearchCardFactory get() {
        return newInstance(this.stringSourceProvider.get(), this.tripPlanningFoldersTrackingProvider.get(), this.lxNavigatorProvider.get());
    }
}
