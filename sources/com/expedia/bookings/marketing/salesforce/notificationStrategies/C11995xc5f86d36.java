package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import com.expedia.bookings.marketing.salesforce.notificationStrategies.PriceAlertsNotificationStrategy;
import mr3.InterfaceC53110b;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;

/* renamed from: com.expedia.bookings.marketing.salesforce.notificationStrategies.PriceAlertsNotificationStrategy_NotificationActionTrackingReceiver_MembersInjector */
/* loaded from: classes4.dex */
public final class C11995xc5f86d36 implements InterfaceC53110b<PriceAlertsNotificationStrategy.NotificationActionTrackingReceiver> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public C11995xc5f86d36(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<PriceAlertsNotificationStrategy.NotificationActionTrackingReceiver> create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new C11995xc5f86d36(interfaceC83974a);
    }

    public static void injectTracking(PriceAlertsNotificationStrategy.NotificationActionTrackingReceiver notificationActionTrackingReceiver, InterfaceC74590v interfaceC74590v) {
        notificationActionTrackingReceiver.tracking = interfaceC74590v;
    }

    public void injectMembers(PriceAlertsNotificationStrategy.NotificationActionTrackingReceiver notificationActionTrackingReceiver) {
        injectTracking(notificationActionTrackingReceiver, this.trackingProvider.get());
    }
}
