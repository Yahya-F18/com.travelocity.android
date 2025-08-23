package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.notification.CarNotificationsGenerator;
import com.expedia.bookings.notification.FlightNotificationGenerator;
import com.expedia.bookings.notification.HotelNotificationGenerator;
import com.expedia.bookings.notification.INotificationManager;
import com.expedia.bookings.notification.LocalNotificationGenerator;
import com.expedia.bookings.notification.LxNotificationGenerator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_LocalNotificationGenerator$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10978x1121419e implements InterfaceC86007c<LocalNotificationGenerator> {
    private final InterfaceC83974a<CarNotificationsGenerator> carNotificationsGeneratorProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<FlightNotificationGenerator> flightNotificationGeneratorProvider;
    private final InterfaceC83974a<HotelNotificationGenerator> hotelNotificationGeneratorProvider;
    private final InterfaceC83974a<INotificationManager> iNotificationManagerProvider;
    private final InterfaceC83974a<InMemoryItins> inMemoryItinsProvider;
    private final InterfaceC83974a<LxNotificationGenerator> lxNotificationGeneratorProvider;
    private final NotificationModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C10978x1121419e(NotificationModule notificationModule, InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<INotificationManager> interfaceC83974a2, InterfaceC83974a<InMemoryItins> interfaceC83974a3, InterfaceC83974a<LxNotificationGenerator> interfaceC83974a4, InterfaceC83974a<FlightNotificationGenerator> interfaceC83974a5, InterfaceC83974a<CarNotificationsGenerator> interfaceC83974a6, InterfaceC83974a<HotelNotificationGenerator> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8) {
        this.module = notificationModule;
        this.stringSourceProvider = interfaceC83974a;
        this.iNotificationManagerProvider = interfaceC83974a2;
        this.inMemoryItinsProvider = interfaceC83974a3;
        this.lxNotificationGeneratorProvider = interfaceC83974a4;
        this.flightNotificationGeneratorProvider = interfaceC83974a5;
        this.carNotificationsGeneratorProvider = interfaceC83974a6;
        this.hotelNotificationGeneratorProvider = interfaceC83974a7;
        this.featureSourceProvider = interfaceC83974a8;
    }

    public static C10978x1121419e create(NotificationModule notificationModule, InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<INotificationManager> interfaceC83974a2, InterfaceC83974a<InMemoryItins> interfaceC83974a3, InterfaceC83974a<LxNotificationGenerator> interfaceC83974a4, InterfaceC83974a<FlightNotificationGenerator> interfaceC83974a5, InterfaceC83974a<CarNotificationsGenerator> interfaceC83974a6, InterfaceC83974a<HotelNotificationGenerator> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8) {
        return new C10978x1121419e(notificationModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static LocalNotificationGenerator localNotificationGenerator$project_travelocityRelease(NotificationModule notificationModule, StringSource stringSource, INotificationManager iNotificationManager, InMemoryItins inMemoryItins, LxNotificationGenerator lxNotificationGenerator, FlightNotificationGenerator flightNotificationGenerator, CarNotificationsGenerator carNotificationsGenerator, HotelNotificationGenerator hotelNotificationGenerator, FeatureSource featureSource) {
        return (LocalNotificationGenerator) C86010f.m270122e(notificationModule.localNotificationGenerator$project_travelocityRelease(stringSource, iNotificationManager, inMemoryItins, lxNotificationGenerator, flightNotificationGenerator, carNotificationsGenerator, hotelNotificationGenerator, featureSource));
    }

    @Override // xt3.InterfaceC83974a
    public LocalNotificationGenerator get() {
        return localNotificationGenerator$project_travelocityRelease(this.module, this.stringSourceProvider.get(), this.iNotificationManagerProvider.get(), this.inMemoryItinsProvider.get(), this.lxNotificationGeneratorProvider.get(), this.flightNotificationGeneratorProvider.get(), this.carNotificationsGeneratorProvider.get(), this.hotelNotificationGeneratorProvider.get(), this.featureSourceProvider.get());
    }
}
