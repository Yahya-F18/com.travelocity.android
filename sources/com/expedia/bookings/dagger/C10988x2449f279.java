package com.expedia.bookings.dagger;

import com.expedia.bookings.notification.NotificationTimeUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideNotificationTimeUtils$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10988x2449f279 implements InterfaceC86007c<NotificationTimeUtils> {
    private final NotificationModule module;

    public C10988x2449f279(NotificationModule notificationModule) {
        this.module = notificationModule;
    }

    public static C10988x2449f279 create(NotificationModule notificationModule) {
        return new C10988x2449f279(notificationModule);
    }

    public static NotificationTimeUtils provideNotificationTimeUtils$project_travelocityRelease(NotificationModule notificationModule) {
        return (NotificationTimeUtils) C86010f.m270122e(notificationModule.provideNotificationTimeUtils$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public NotificationTimeUtils get() {
        return provideNotificationTimeUtils$project_travelocityRelease(this.module);
    }
}
