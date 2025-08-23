package com.expedia.bookings.dagger;

import com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProvider;
import com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideForegroundNotificationProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10983x4fa50931 implements InterfaceC86007c<ForegroundNotificationProvider> {
    private final InterfaceC83974a<ForegroundNotificationProviderImpl> implProvider;
    private final NotificationModule module;

    public C10983x4fa50931(NotificationModule notificationModule, InterfaceC83974a<ForegroundNotificationProviderImpl> interfaceC83974a) {
        this.module = notificationModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10983x4fa50931 create(NotificationModule notificationModule, InterfaceC83974a<ForegroundNotificationProviderImpl> interfaceC83974a) {
        return new C10983x4fa50931(notificationModule, interfaceC83974a);
    }

    public static ForegroundNotificationProvider provideForegroundNotificationProvider$project_travelocityRelease(NotificationModule notificationModule, ForegroundNotificationProviderImpl foregroundNotificationProviderImpl) {
        return (ForegroundNotificationProvider) C86010f.m270122e(notificationModule.provideForegroundNotificationProvider$project_travelocityRelease(foregroundNotificationProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ForegroundNotificationProvider get() {
        return provideForegroundNotificationProvider$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
