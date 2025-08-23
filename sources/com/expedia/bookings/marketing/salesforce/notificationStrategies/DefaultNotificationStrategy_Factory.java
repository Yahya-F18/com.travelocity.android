package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DefaultNotificationStrategy_Factory implements InterfaceC86007c<DefaultNotificationStrategy> {
    private final InterfaceC83974a<BaseNotificationBuilderProvider> baseNotificationBuilderProvider;

    public DefaultNotificationStrategy_Factory(InterfaceC83974a<BaseNotificationBuilderProvider> interfaceC83974a) {
        this.baseNotificationBuilderProvider = interfaceC83974a;
    }

    public static DefaultNotificationStrategy_Factory create(InterfaceC83974a<BaseNotificationBuilderProvider> interfaceC83974a) {
        return new DefaultNotificationStrategy_Factory(interfaceC83974a);
    }

    public static DefaultNotificationStrategy newInstance(BaseNotificationBuilderProvider baseNotificationBuilderProvider) {
        return new DefaultNotificationStrategy(baseNotificationBuilderProvider);
    }

    @Override // xt3.InterfaceC83974a
    public DefaultNotificationStrategy get() {
        return newInstance(this.baseNotificationBuilderProvider.get());
    }
}
