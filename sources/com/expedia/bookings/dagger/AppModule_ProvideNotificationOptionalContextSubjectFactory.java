package com.expedia.bookings.dagger;

import md0.NotificationOptionalContextInput;
import vt3.C78331a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideNotificationOptionalContextSubjectFactory implements InterfaceC86007c<C78331a<NotificationOptionalContextInput>> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideNotificationOptionalContextSubjectFactory INSTANCE = new AppModule_ProvideNotificationOptionalContextSubjectFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideNotificationOptionalContextSubjectFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static C78331a<NotificationOptionalContextInput> provideNotificationOptionalContextSubject() {
        return (C78331a) C86010f.m270122e(AppModule.INSTANCE.provideNotificationOptionalContextSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78331a<NotificationOptionalContextInput> get() {
        return provideNotificationOptionalContextSubject();
    }
}
