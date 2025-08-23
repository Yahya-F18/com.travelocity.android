package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel;
import com.expedia.bookings.notification.INotificationManager;
import com.expedia.bookings.notification.LocalNotificationGenerator;
import com.expedia.bookings.notification.NotificationScheduler;
import com.expedia.bookings.notification.TnsCourierProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.ITNSServices;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideNotificationScheduler$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10987x224db790 implements InterfaceC86007c<NotificationScheduler> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<InMemoryItins> inMemoryItinsProvider;
    private final InterfaceC83974a<LocalNotificationGenerator> localNotificationGeneratorProvider;
    private final NotificationModule module;
    private final InterfaceC83974a<INotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<StorageSource> storageSourceProvider;
    private final InterfaceC83974a<TnsCourierProvider> tnsCourierProvider;
    private final InterfaceC83974a<ITNSServices> tnsServicesProvider;
    private final InterfaceC83974a<TripSyncStateModel> tripSyncStateModelProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public C10987x224db790(NotificationModule notificationModule, InterfaceC83974a<INotificationManager> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<ITNSServices> interfaceC83974a3, InterfaceC83974a<InMemoryItins> interfaceC83974a4, InterfaceC83974a<LocalNotificationGenerator> interfaceC83974a5, InterfaceC83974a<TripSyncStateModel> interfaceC83974a6, InterfaceC83974a<TnsCourierProvider> interfaceC83974a7, InterfaceC83974a<StorageSource> interfaceC83974a8, InterfaceC83974a<PointOfSaleSource> interfaceC83974a9, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a10) {
        this.module = notificationModule;
        this.notificationManagerProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.tnsServicesProvider = interfaceC83974a3;
        this.inMemoryItinsProvider = interfaceC83974a4;
        this.localNotificationGeneratorProvider = interfaceC83974a5;
        this.tripSyncStateModelProvider = interfaceC83974a6;
        this.tnsCourierProvider = interfaceC83974a7;
        this.storageSourceProvider = interfaceC83974a8;
        this.posSourceProvider = interfaceC83974a9;
        this.deviceUserAgentIdProvider = interfaceC83974a10;
    }

    public static C10987x224db790 create(NotificationModule notificationModule, InterfaceC83974a<INotificationManager> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<ITNSServices> interfaceC83974a3, InterfaceC83974a<InMemoryItins> interfaceC83974a4, InterfaceC83974a<LocalNotificationGenerator> interfaceC83974a5, InterfaceC83974a<TripSyncStateModel> interfaceC83974a6, InterfaceC83974a<TnsCourierProvider> interfaceC83974a7, InterfaceC83974a<StorageSource> interfaceC83974a8, InterfaceC83974a<PointOfSaleSource> interfaceC83974a9, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a10) {
        return new C10987x224db790(notificationModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static NotificationScheduler provideNotificationScheduler$project_travelocityRelease(NotificationModule notificationModule, INotificationManager iNotificationManager, IUserStateManager iUserStateManager, ITNSServices iTNSServices, InMemoryItins inMemoryItins, LocalNotificationGenerator localNotificationGenerator, TripSyncStateModel tripSyncStateModel, TnsCourierProvider tnsCourierProvider, StorageSource storageSource, PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return (NotificationScheduler) C86010f.m270122e(notificationModule.provideNotificationScheduler$project_travelocityRelease(iNotificationManager, iUserStateManager, iTNSServices, inMemoryItins, localNotificationGenerator, tripSyncStateModel, tnsCourierProvider, storageSource, pointOfSaleSource, deviceUserAgentIdProvider));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationScheduler get() {
        return provideNotificationScheduler$project_travelocityRelease(this.module, this.notificationManagerProvider.get(), this.userStateManagerProvider.get(), this.tnsServicesProvider.get(), this.inMemoryItinsProvider.get(), this.localNotificationGeneratorProvider.get(), this.tripSyncStateModelProvider.get(), this.tnsCourierProvider.get(), this.storageSourceProvider.get(), this.posSourceProvider.get(), this.deviceUserAgentIdProvider.get());
    }
}
