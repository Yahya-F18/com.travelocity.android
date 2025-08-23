package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.NotificationTrackingUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideNotificationTrackingUtilsFactory implements InterfaceC86007c<NotificationTrackingUtils> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideNotificationTrackingUtilsFactory INSTANCE = new AppModule_ProvideNotificationTrackingUtilsFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideNotificationTrackingUtilsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationTrackingUtils provideNotificationTrackingUtils() {
        return (NotificationTrackingUtils) C86010f.m270122e(AppModule.INSTANCE.provideNotificationTrackingUtils());
    }

    @Override // xt3.InterfaceC83974a
    public NotificationTrackingUtils get() {
        return provideNotificationTrackingUtils();
    }
}
