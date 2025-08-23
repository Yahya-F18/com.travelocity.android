package com.expedia.bookings.tripplanning.searchhistory;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.trip.TripLaunchTracking;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningFullBleedImageCardFactoryImpl_Factory implements InterfaceC86007c<TripPlanningFullBleedImageCardFactoryImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<TripPlanningRouter> routerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripLaunchTracking> tripLaunchTrackingProvider;

    public TripPlanningFullBleedImageCardFactoryImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TripPlanningRouter> interfaceC83974a3, InterfaceC83974a<TripLaunchTracking> interfaceC83974a4) {
        this.contextProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.routerProvider = interfaceC83974a3;
        this.tripLaunchTrackingProvider = interfaceC83974a4;
    }

    public static TripPlanningFullBleedImageCardFactoryImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TripPlanningRouter> interfaceC83974a3, InterfaceC83974a<TripLaunchTracking> interfaceC83974a4) {
        return new TripPlanningFullBleedImageCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripPlanningFullBleedImageCardFactoryImpl newInstance(Context context, StringSource stringSource, TripPlanningRouter tripPlanningRouter, TripLaunchTracking tripLaunchTracking) {
        return new TripPlanningFullBleedImageCardFactoryImpl(context, stringSource, tripPlanningRouter, tripLaunchTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFullBleedImageCardFactoryImpl get() {
        return newInstance(this.contextProvider.get(), this.stringSourceProvider.get(), this.routerProvider.get(), this.tripLaunchTrackingProvider.get());
    }
}
