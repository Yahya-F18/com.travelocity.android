package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelNotificationGenerator_Factory implements InterfaceC86007c<HotelNotificationGenerator> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<TripsDeepLinkGenerator> deeplinkGeneratorProvider;
    private final InterfaceC83974a<NonFatalLogger> loggerProvider;
    private final InterfaceC83974a<String> mediaUrlProvider;
    private final InterfaceC83974a<NotificationBuilder> notificationBuilderProvider;
    private final InterfaceC83974a<INotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<NotificationTimeUtils> timeUtilsProvider;

    public HotelNotificationGenerator_Factory(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<INotificationManager> interfaceC83974a3, InterfaceC83974a<NotificationTimeUtils> interfaceC83974a4, InterfaceC83974a<DateTimeSource> interfaceC83974a5, InterfaceC83974a<TripsDeepLinkGenerator> interfaceC83974a6, InterfaceC83974a<NotificationBuilder> interfaceC83974a7, InterfaceC83974a<String> interfaceC83974a8, InterfaceC83974a<NonFatalLogger> interfaceC83974a9) {
        this.abTestEvaluatorProvider = interfaceC83974a;
        this.stringProvider = interfaceC83974a2;
        this.notificationManagerProvider = interfaceC83974a3;
        this.timeUtilsProvider = interfaceC83974a4;
        this.dateTimeSourceProvider = interfaceC83974a5;
        this.deeplinkGeneratorProvider = interfaceC83974a6;
        this.notificationBuilderProvider = interfaceC83974a7;
        this.mediaUrlProvider = interfaceC83974a8;
        this.loggerProvider = interfaceC83974a9;
    }

    public static HotelNotificationGenerator_Factory create(InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<INotificationManager> interfaceC83974a3, InterfaceC83974a<NotificationTimeUtils> interfaceC83974a4, InterfaceC83974a<DateTimeSource> interfaceC83974a5, InterfaceC83974a<TripsDeepLinkGenerator> interfaceC83974a6, InterfaceC83974a<NotificationBuilder> interfaceC83974a7, InterfaceC83974a<String> interfaceC83974a8, InterfaceC83974a<NonFatalLogger> interfaceC83974a9) {
        return new HotelNotificationGenerator_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static HotelNotificationGenerator newInstance(ABTestEvaluator aBTestEvaluator, StringSource stringSource, INotificationManager iNotificationManager, NotificationTimeUtils notificationTimeUtils, DateTimeSource dateTimeSource, TripsDeepLinkGenerator tripsDeepLinkGenerator, NotificationBuilder notificationBuilder, String str, NonFatalLogger nonFatalLogger) {
        return new HotelNotificationGenerator(aBTestEvaluator, stringSource, iNotificationManager, notificationTimeUtils, dateTimeSource, tripsDeepLinkGenerator, notificationBuilder, str, nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public HotelNotificationGenerator get() {
        return newInstance(this.abTestEvaluatorProvider.get(), this.stringProvider.get(), this.notificationManagerProvider.get(), this.timeUtilsProvider.get(), this.dateTimeSourceProvider.get(), this.deeplinkGeneratorProvider.get(), this.notificationBuilderProvider.get(), this.mediaUrlProvider.get(), this.loggerProvider.get());
    }
}
