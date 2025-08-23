package com.expedia.bookings.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideBrandScheme$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10981x9e83294c implements InterfaceC86007c<String> {
    private final NotificationModule module;

    public C10981x9e83294c(NotificationModule notificationModule) {
        this.module = notificationModule;
    }

    public static C10981x9e83294c create(NotificationModule notificationModule) {
        return new C10981x9e83294c(notificationModule);
    }

    public static String provideBrandScheme$project_travelocityRelease(NotificationModule notificationModule) {
        return (String) C86010f.m270122e(notificationModule.provideBrandScheme$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideBrandScheme$project_travelocityRelease(this.module);
    }
}
