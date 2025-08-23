package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.notification.IFlightRegistrationHandler;
import com.expedia.bookings.notification.TnsCourierProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.ITNSServices;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideFlightRegistrationService$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10982xe618462c implements InterfaceC86007c<IFlightRegistrationHandler> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;
    private final NotificationModule module;
    private final InterfaceC83974a<PointOfSaleSource> posProvider;
    private final InterfaceC83974a<TnsCourierProvider> tnsCourierProvider;
    private final InterfaceC83974a<ITNSServices> tnsServicesProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public C10982xe618462c(NotificationModule notificationModule, InterfaceC83974a<ITNSServices> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a3, InterfaceC83974a<TnsCourierProvider> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a6) {
        this.module = notificationModule;
        this.tnsServicesProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.firebaseTokenKeeperProvider = interfaceC83974a3;
        this.tnsCourierProvider = interfaceC83974a4;
        this.posProvider = interfaceC83974a5;
        this.deviceUserAgentIdProvider = interfaceC83974a6;
    }

    public static C10982xe618462c create(NotificationModule notificationModule, InterfaceC83974a<ITNSServices> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a3, InterfaceC83974a<TnsCourierProvider> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a6) {
        return new C10982xe618462c(notificationModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static IFlightRegistrationHandler provideFlightRegistrationService$project_travelocityRelease(NotificationModule notificationModule, ITNSServices iTNSServices, IUserStateManager iUserStateManager, FirebaseTokenKeeper firebaseTokenKeeper, TnsCourierProvider tnsCourierProvider, PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return (IFlightRegistrationHandler) C86010f.m270122e(notificationModule.provideFlightRegistrationService$project_travelocityRelease(iTNSServices, iUserStateManager, firebaseTokenKeeper, tnsCourierProvider, pointOfSaleSource, deviceUserAgentIdProvider));
    }

    @Override // xt3.InterfaceC83974a
    public IFlightRegistrationHandler get() {
        return provideFlightRegistrationService$project_travelocityRelease(this.module, this.tnsServicesProvider.get(), this.userStateManagerProvider.get(), this.firebaseTokenKeeperProvider.get(), this.tnsCourierProvider.get(), this.posProvider.get(), this.deviceUserAgentIdProvider.get());
    }
}
