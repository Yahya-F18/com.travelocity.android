package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatSource;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideTrackPricesRequestUtil$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17910x7850adc0 implements InterfaceC86007c<TrackPricesUtil> {
    private final InterfaceC83974a<NotificationManagerCompatSource> notificationManagerCompatSourceProvider;

    public C17910x7850adc0(InterfaceC83974a<NotificationManagerCompatSource> interfaceC83974a) {
        this.notificationManagerCompatSourceProvider = interfaceC83974a;
    }

    public static C17910x7850adc0 create(InterfaceC83974a<NotificationManagerCompatSource> interfaceC83974a) {
        return new C17910x7850adc0(interfaceC83974a);
    }

    public static TrackPricesUtil provideTrackPricesRequestUtil$project_travelocityRelease(NotificationManagerCompatSource notificationManagerCompatSource) {
        return (TrackPricesUtil) C86010f.m270122e(FlightModule.INSTANCE.provideTrackPricesRequestUtil$project_travelocityRelease(notificationManagerCompatSource));
    }

    @Override // xt3.InterfaceC83974a
    public TrackPricesUtil get() {
        return provideTrackPricesRequestUtil$project_travelocityRelease(this.notificationManagerCompatSourceProvider.get());
    }
}
