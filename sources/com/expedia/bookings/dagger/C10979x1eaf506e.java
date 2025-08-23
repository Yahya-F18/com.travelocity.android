package com.expedia.bookings.dagger;

import android.app.AlarmManager;
import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideAlarmManager$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10979x1eaf506e implements InterfaceC86007c<AlarmManager> {
    private final InterfaceC83974a<Context> contextProvider;
    private final NotificationModule module;

    public C10979x1eaf506e(NotificationModule notificationModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = notificationModule;
        this.contextProvider = interfaceC83974a;
    }

    public static C10979x1eaf506e create(NotificationModule notificationModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new C10979x1eaf506e(notificationModule, interfaceC83974a);
    }

    public static AlarmManager provideAlarmManager$project_travelocityRelease(NotificationModule notificationModule, Context context) {
        return (AlarmManager) C86010f.m270122e(notificationModule.provideAlarmManager$project_travelocityRelease(context));
    }

    @Override // xt3.InterfaceC83974a
    public AlarmManager get() {
        return provideAlarmManager$project_travelocityRelease(this.module, this.contextProvider.get());
    }
}
