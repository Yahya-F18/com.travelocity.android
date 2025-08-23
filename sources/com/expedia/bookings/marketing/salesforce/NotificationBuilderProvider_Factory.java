package com.expedia.bookings.marketing.salesforce;

import com.expedia.bookings.marketing.salesforce.notificationStrategies.DefaultNotificationStrategy;
import com.expedia.bookings.marketing.salesforce.notificationStrategies.PriceAlertsNotificationStrategy;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NotificationBuilderProvider_Factory implements InterfaceC86007c<NotificationBuilderProvider> {
    private final InterfaceC83974a<DefaultNotificationStrategy> defaultNotificationStrategyProvider;
    private final InterfaceC83974a<PriceAlertsNotificationStrategy> priceAlertsNotificationStrategyProvider;

    public NotificationBuilderProvider_Factory(InterfaceC83974a<DefaultNotificationStrategy> interfaceC83974a, InterfaceC83974a<PriceAlertsNotificationStrategy> interfaceC83974a2) {
        this.defaultNotificationStrategyProvider = interfaceC83974a;
        this.priceAlertsNotificationStrategyProvider = interfaceC83974a2;
    }

    public static NotificationBuilderProvider_Factory create(InterfaceC83974a<DefaultNotificationStrategy> interfaceC83974a, InterfaceC83974a<PriceAlertsNotificationStrategy> interfaceC83974a2) {
        return new NotificationBuilderProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NotificationBuilderProvider newInstance(DefaultNotificationStrategy defaultNotificationStrategy, PriceAlertsNotificationStrategy priceAlertsNotificationStrategy) {
        return new NotificationBuilderProvider(defaultNotificationStrategy, priceAlertsNotificationStrategy);
    }

    @Override // xt3.InterfaceC83974a
    public NotificationBuilderProvider get() {
        return newInstance(this.defaultNotificationStrategyProvider.get(), this.priceAlertsNotificationStrategyProvider.get());
    }
}
