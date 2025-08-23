package com.expedia.bookings.dagger;

import com.expedia.bookings.notification.NotificationBuilder;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideNotificationBuilderFactory implements InterfaceC86007c<NotificationBuilder> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideNotificationBuilderFactory INSTANCE = new AppModule_ProvideNotificationBuilderFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideNotificationBuilderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationBuilder provideNotificationBuilder() {
        return (NotificationBuilder) C86010f.m270122e(AppModule.INSTANCE.provideNotificationBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public NotificationBuilder get() {
        return provideNotificationBuilder();
    }
}
