package com.expedia.flights.shared.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideNotificationManagerCompatFactory implements InterfaceC86007c<NotificationManagerCompatSource> {
    private final InterfaceC83974a<Context> contextProvider;
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvideNotificationManagerCompatFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.contextProvider = interfaceC83974a;
    }

    public static FlightsLibSharedModule_ProvideNotificationManagerCompatFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new FlightsLibSharedModule_ProvideNotificationManagerCompatFactory(flightsLibSharedModule, interfaceC83974a);
    }

    public static NotificationManagerCompatSource provideNotificationManagerCompat(FlightsLibSharedModule flightsLibSharedModule, Context context) {
        return (NotificationManagerCompatSource) C86010f.m270122e(flightsLibSharedModule.provideNotificationManagerCompat(context));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationManagerCompatSource get() {
        return provideNotificationManagerCompat(this.module, this.contextProvider.get());
    }
}
