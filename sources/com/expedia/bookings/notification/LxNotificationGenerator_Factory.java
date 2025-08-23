package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LxNotificationGenerator_Factory implements InterfaceC86007c<LxNotificationGenerator> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<TripsDeepLinkGenerator> deeplinkGeneratorProvider;
    private final InterfaceC83974a<NotificationBuilder> notificationBuilderProvider;
    private final InterfaceC83974a<INotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public LxNotificationGenerator_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<INotificationManager> interfaceC83974a2, InterfaceC83974a<TripsDeepLinkGenerator> interfaceC83974a3, InterfaceC83974a<NotificationBuilder> interfaceC83974a4, InterfaceC83974a<DateTimeSource> interfaceC83974a5) {
        this.stringProvider = interfaceC83974a;
        this.notificationManagerProvider = interfaceC83974a2;
        this.deeplinkGeneratorProvider = interfaceC83974a3;
        this.notificationBuilderProvider = interfaceC83974a4;
        this.dateTimeSourceProvider = interfaceC83974a5;
    }

    public static LxNotificationGenerator_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<INotificationManager> interfaceC83974a2, InterfaceC83974a<TripsDeepLinkGenerator> interfaceC83974a3, InterfaceC83974a<NotificationBuilder> interfaceC83974a4, InterfaceC83974a<DateTimeSource> interfaceC83974a5) {
        return new LxNotificationGenerator_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static LxNotificationGenerator newInstance(StringSource stringSource, INotificationManager iNotificationManager, TripsDeepLinkGenerator tripsDeepLinkGenerator, NotificationBuilder notificationBuilder, DateTimeSource dateTimeSource) {
        return new LxNotificationGenerator(stringSource, iNotificationManager, tripsDeepLinkGenerator, notificationBuilder, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public LxNotificationGenerator get() {
        return newInstance(this.stringProvider.get(), this.notificationManagerProvider.get(), this.deeplinkGeneratorProvider.get(), this.notificationBuilderProvider.get(), this.dateTimeSourceProvider.get());
    }
}
