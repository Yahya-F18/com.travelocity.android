package com.expedia.bookings.dagger;

import com.expedia.bookings.services.ITNSServices;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideTNSServices$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10997xff87bb37 implements InterfaceC86007c<ITNSServices> {
    private final NotificationModule module;

    public C10997xff87bb37(NotificationModule notificationModule) {
        this.module = notificationModule;
    }

    public static C10997xff87bb37 create(NotificationModule notificationModule) {
        return new C10997xff87bb37(notificationModule);
    }

    public static ITNSServices provideTNSServices$project_travelocityRelease(NotificationModule notificationModule) {
        return (ITNSServices) C86010f.m270122e(notificationModule.provideTNSServices$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public ITNSServices get() {
        return provideTNSServices$project_travelocityRelease(this.module);
    }
}
