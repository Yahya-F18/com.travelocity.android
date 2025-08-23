package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.carnival.NoOpPushNotificationsBySalesforceProvider;
import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.marketing.salesforce.PushNotificationsBySalesforceProvider;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvidePushNotificationsBySalesforceProvider$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10992x832b1675 implements InterfaceC86007c<PushNotificationsBySalesforceSource> {
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigurationProvider;
    private final NotificationModule module;
    private final InterfaceC83974a<NoOpPushNotificationsBySalesforceProvider> noOpPushNotificationsBySalesforceProvider;
    private final InterfaceC83974a<PushNotificationsBySalesforceProvider> pushNotificationsBySalesforceProvider;

    public C10992x832b1675(NotificationModule notificationModule, InterfaceC83974a<PushNotificationsBySalesforceProvider> interfaceC83974a, InterfaceC83974a<NoOpPushNotificationsBySalesforceProvider> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a3) {
        this.module = notificationModule;
        this.pushNotificationsBySalesforceProvider = interfaceC83974a;
        this.noOpPushNotificationsBySalesforceProvider = interfaceC83974a2;
        this.featureConfigurationProvider = interfaceC83974a3;
    }

    public static C10992x832b1675 create(NotificationModule notificationModule, InterfaceC83974a<PushNotificationsBySalesforceProvider> interfaceC83974a, InterfaceC83974a<NoOpPushNotificationsBySalesforceProvider> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a3) {
        return new C10992x832b1675(notificationModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    /* renamed from: providePushNotificationsBySalesforceProvider$project_travelocityRelease */
    public static PushNotificationsBySalesforceSource m40800x64ad95dd(NotificationModule notificationModule, PushNotificationsBySalesforceProvider pushNotificationsBySalesforceProvider, NoOpPushNotificationsBySalesforceProvider noOpPushNotificationsBySalesforceProvider, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface) {
        return (PushNotificationsBySalesforceSource) C86010f.m270122e(notificationModule.m40795x64ad95dd(pushNotificationsBySalesforceProvider, noOpPushNotificationsBySalesforceProvider, baseFeatureConfigurationInterface));
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsBySalesforceSource get() {
        return m40800x64ad95dd(this.module, this.pushNotificationsBySalesforceProvider.get(), this.noOpPushNotificationsBySalesforceProvider.get(), this.featureConfigurationProvider.get());
    }
}
