package com.expedia.bookings.dagger;

import com.expedia.bookings.notification.INotificationUtils;
import com.expedia.bookings.notification.NotificationSettingsAndTrackingUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideNotificationUtils$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10989x8d2b0806 implements InterfaceC86007c<INotificationUtils> {
    private final InterfaceC83974a<NotificationSettingsAndTrackingUtils> implProvider;
    private final NotificationModule module;

    public C10989x8d2b0806(NotificationModule notificationModule, InterfaceC83974a<NotificationSettingsAndTrackingUtils> interfaceC83974a) {
        this.module = notificationModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10989x8d2b0806 create(NotificationModule notificationModule, InterfaceC83974a<NotificationSettingsAndTrackingUtils> interfaceC83974a) {
        return new C10989x8d2b0806(notificationModule, interfaceC83974a);
    }

    public static INotificationUtils provideNotificationUtils$project_travelocityRelease(NotificationModule notificationModule, NotificationSettingsAndTrackingUtils notificationSettingsAndTrackingUtils) {
        return (INotificationUtils) C86010f.m270122e(notificationModule.provideNotificationUtils$project_travelocityRelease(notificationSettingsAndTrackingUtils));
    }

    @Override // xt3.InterfaceC83974a
    public INotificationUtils get() {
        return provideNotificationUtils$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
