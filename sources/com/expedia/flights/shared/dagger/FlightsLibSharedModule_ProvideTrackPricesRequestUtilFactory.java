package com.expedia.flights.shared.dagger;

import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatSource;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideTrackPricesRequestUtilFactory implements InterfaceC86007c<TrackPricesUtil> {
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<NotificationManagerCompatSource> notificationManagerCompatSourceProvider;

    public FlightsLibSharedModule_ProvideTrackPricesRequestUtilFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<NotificationManagerCompatSource> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.notificationManagerCompatSourceProvider = interfaceC83974a;
    }

    public static FlightsLibSharedModule_ProvideTrackPricesRequestUtilFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<NotificationManagerCompatSource> interfaceC83974a) {
        return new FlightsLibSharedModule_ProvideTrackPricesRequestUtilFactory(flightsLibSharedModule, interfaceC83974a);
    }

    public static TrackPricesUtil provideTrackPricesRequestUtil(FlightsLibSharedModule flightsLibSharedModule, NotificationManagerCompatSource notificationManagerCompatSource) {
        return (TrackPricesUtil) C86010f.m270122e(flightsLibSharedModule.provideTrackPricesRequestUtil(notificationManagerCompatSource));
    }

    @Override // xt3.InterfaceC83974a
    public TrackPricesUtil get() {
        return provideTrackPricesRequestUtil(this.module, this.notificationManagerCompatSourceProvider.get());
    }
}
