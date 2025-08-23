package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import com.expedia.bookings.marketing.salesforce.SalesforceContentIntentBuilder;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PriceAlertsNotificationStrategy_Factory implements InterfaceC86007c<PriceAlertsNotificationStrategy> {
    private final InterfaceC83974a<BaseNotificationBuilderProvider> baseNotificationBuilderProvider;
    private final InterfaceC83974a<SalesforceContentIntentBuilder> contentIntentBuilderProvider;
    private final InterfaceC83974a<NotificationManagerWrapper> notificationManagerWrapperProvider;
    private final InterfaceC83974a<C20383s> picassoProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PriceAlertsNotificationStrategy_Factory(InterfaceC83974a<SalesforceContentIntentBuilder> interfaceC83974a, InterfaceC83974a<BaseNotificationBuilderProvider> interfaceC83974a2, InterfaceC83974a<NotificationManagerWrapper> interfaceC83974a3, InterfaceC83974a<C20383s> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        this.contentIntentBuilderProvider = interfaceC83974a;
        this.baseNotificationBuilderProvider = interfaceC83974a2;
        this.notificationManagerWrapperProvider = interfaceC83974a3;
        this.picassoProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
    }

    public static PriceAlertsNotificationStrategy_Factory create(InterfaceC83974a<SalesforceContentIntentBuilder> interfaceC83974a, InterfaceC83974a<BaseNotificationBuilderProvider> interfaceC83974a2, InterfaceC83974a<NotificationManagerWrapper> interfaceC83974a3, InterfaceC83974a<C20383s> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        return new PriceAlertsNotificationStrategy_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static PriceAlertsNotificationStrategy newInstance(SalesforceContentIntentBuilder salesforceContentIntentBuilder, BaseNotificationBuilderProvider baseNotificationBuilderProvider, NotificationManagerWrapper notificationManagerWrapper, C20383s c20383s, TnLEvaluator tnLEvaluator) {
        return new PriceAlertsNotificationStrategy(salesforceContentIntentBuilder, baseNotificationBuilderProvider, notificationManagerWrapper, c20383s, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PriceAlertsNotificationStrategy get() {
        return newInstance(this.contentIntentBuilderProvider.get(), this.baseNotificationBuilderProvider.get(), this.notificationManagerWrapperProvider.get(), this.picassoProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
