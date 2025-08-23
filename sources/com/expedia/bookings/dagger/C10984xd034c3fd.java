package com.expedia.bookings.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideMediaUrl$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10984xd034c3fd implements InterfaceC86007c<String> {
    private final NotificationModule module;

    public C10984xd034c3fd(NotificationModule notificationModule) {
        this.module = notificationModule;
    }

    public static C10984xd034c3fd create(NotificationModule notificationModule) {
        return new C10984xd034c3fd(notificationModule);
    }

    public static String provideMediaUrl$project_travelocityRelease(NotificationModule notificationModule) {
        return (String) C86010f.m270122e(notificationModule.provideMediaUrl$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideMediaUrl$project_travelocityRelease(this.module);
    }
}
