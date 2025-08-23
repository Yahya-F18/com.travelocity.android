package com.expedia.bookings.tripplanning.directword;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningDirectWordDataItemFactory_Factory implements InterfaceC86007c<TripPlanningDirectWordDataItemFactory> {
    private final InterfaceC83974a<DirectWordLauncher> directWordLauncherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;

    public TripPlanningDirectWordDataItemFactory_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DirectWordLauncher> interfaceC83974a2, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.directWordLauncherProvider = interfaceC83974a2;
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a3;
    }

    public static TripPlanningDirectWordDataItemFactory_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DirectWordLauncher> interfaceC83974a2, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a3) {
        return new TripPlanningDirectWordDataItemFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripPlanningDirectWordDataItemFactory newInstance(StringSource stringSource, DirectWordLauncher directWordLauncher, TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        return new TripPlanningDirectWordDataItemFactory(stringSource, directWordLauncher, tripPlanningFoldersTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningDirectWordDataItemFactory get() {
        return newInstance(this.stringSourceProvider.get(), this.directWordLauncherProvider.get(), this.tripPlanningFoldersTrackingProvider.get());
    }
}
