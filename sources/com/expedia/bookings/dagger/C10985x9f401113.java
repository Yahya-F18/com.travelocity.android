package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.carnival.NoOpPushNotificationsBySalesforceProvider;
import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvideNoOpPushNotificationsBySalesforceProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10985x9f401113 implements InterfaceC86007c<PushNotificationsBySalesforceSource> {
    private final InterfaceC83974a<NoOpPushNotificationsBySalesforceProvider> implProvider;
    private final NotificationModule module;

    public C10985x9f401113(NotificationModule notificationModule, InterfaceC83974a<NoOpPushNotificationsBySalesforceProvider> interfaceC83974a) {
        this.module = notificationModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10985x9f401113 create(NotificationModule notificationModule, InterfaceC83974a<NoOpPushNotificationsBySalesforceProvider> interfaceC83974a) {
        return new C10985x9f401113(notificationModule, interfaceC83974a);
    }

    /* renamed from: provideNoOpPushNotificationsBySalesforceProvider$project_travelocityRelease */
    public static PushNotificationsBySalesforceSource m40797xbace6cff(NotificationModule notificationModule, NoOpPushNotificationsBySalesforceProvider noOpPushNotificationsBySalesforceProvider) {
        return (PushNotificationsBySalesforceSource) C86010f.m270122e(notificationModule.m40792xbace6cff(noOpPushNotificationsBySalesforceProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsBySalesforceSource get() {
        return m40797xbace6cff(this.module, this.implProvider.get());
    }
}
