package com.expedia.bookings.dagger;

import android.app.AlarmManager;
import android.app.NotificationManager;
import com.expedia.bookings.notification.INotificationManager;
import com.expedia.bookings.notification.NotificationIntentUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideNotificationManager$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10986xb25da902 implements InterfaceC86007c<INotificationManager> {
    private final InterfaceC83974a<AlarmManager> alarmManagerProvider;
    private final NotificationModule module;
    private final InterfaceC83974a<NotificationIntentUtils> notificationIntentUtilsProvider;
    private final InterfaceC83974a<NotificationManager> notificationManagerProvider;

    public C10986xb25da902(NotificationModule notificationModule, InterfaceC83974a<NotificationIntentUtils> interfaceC83974a, InterfaceC83974a<AlarmManager> interfaceC83974a2, InterfaceC83974a<NotificationManager> interfaceC83974a3) {
        this.module = notificationModule;
        this.notificationIntentUtilsProvider = interfaceC83974a;
        this.alarmManagerProvider = interfaceC83974a2;
        this.notificationManagerProvider = interfaceC83974a3;
    }

    public static C10986xb25da902 create(NotificationModule notificationModule, InterfaceC83974a<NotificationIntentUtils> interfaceC83974a, InterfaceC83974a<AlarmManager> interfaceC83974a2, InterfaceC83974a<NotificationManager> interfaceC83974a3) {
        return new C10986xb25da902(notificationModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static INotificationManager provideNotificationManager$project_travelocityRelease(NotificationModule notificationModule, NotificationIntentUtils notificationIntentUtils, AlarmManager alarmManager, NotificationManager notificationManager) {
        return (INotificationManager) C86010f.m270122e(notificationModule.provideNotificationManager$project_travelocityRelease(notificationIntentUtils, alarmManager, notificationManager));
    }

    @Override // xt3.InterfaceC83974a
    public INotificationManager get() {
        return provideNotificationManager$project_travelocityRelease(this.module, this.notificationIntentUtilsProvider.get(), this.alarmManagerProvider.get(), this.notificationManagerProvider.get());
    }
}
