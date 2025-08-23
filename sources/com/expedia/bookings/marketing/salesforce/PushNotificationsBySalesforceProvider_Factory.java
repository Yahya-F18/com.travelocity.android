package com.expedia.bookings.marketing.salesforce;

import android.content.Context;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PushNotificationsBySalesforceProvider_Factory implements InterfaceC86007c<PushNotificationsBySalesforceProvider> {
    private final InterfaceC83974a<Context> appContextProvider;
    private final InterfaceC83974a<Boolean> isDebugBuildProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<NotificationBuilderProvider> notificationBuilderProvider;

    public PushNotificationsBySalesforceProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<Boolean> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<NotificationBuilderProvider> interfaceC83974a4) {
        this.appContextProvider = interfaceC83974a;
        this.isDebugBuildProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
        this.notificationBuilderProvider = interfaceC83974a4;
    }

    public static PushNotificationsBySalesforceProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<Boolean> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<NotificationBuilderProvider> interfaceC83974a4) {
        return new PushNotificationsBySalesforceProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PushNotificationsBySalesforceProvider newInstance(Context context, boolean z14, SystemEventLogger systemEventLogger, NotificationBuilderProvider notificationBuilderProvider) {
        return new PushNotificationsBySalesforceProvider(context, z14, systemEventLogger, notificationBuilderProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsBySalesforceProvider get() {
        return newInstance(this.appContextProvider.get(), this.isDebugBuildProvider.get().booleanValue(), this.loggerProvider.get(), this.notificationBuilderProvider.get());
    }
}
