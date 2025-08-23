package com.expedia.bookings.dagger;

import android.app.NotificationManager;
import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideAndroidNotificationManager$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10980xa109d025 implements InterfaceC86007c<NotificationManager> {
    private final InterfaceC83974a<Context> contextProvider;
    private final NotificationModule module;

    public C10980xa109d025(NotificationModule notificationModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = notificationModule;
        this.contextProvider = interfaceC83974a;
    }

    public static C10980xa109d025 create(NotificationModule notificationModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new C10980xa109d025(notificationModule, interfaceC83974a);
    }

    public static NotificationManager provideAndroidNotificationManager$project_travelocityRelease(NotificationModule notificationModule, Context context) {
        return (NotificationManager) C86010f.m270122e(notificationModule.provideAndroidNotificationManager$project_travelocityRelease(context));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationManager get() {
        return provideAndroidNotificationManager$project_travelocityRelease(this.module, this.contextProvider.get());
    }
}
