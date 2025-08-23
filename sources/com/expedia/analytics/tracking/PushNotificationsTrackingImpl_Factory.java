package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PushNotificationsTrackingImpl_Factory implements InterfaceC86007c<PushNotificationsTrackingImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;

    public PushNotificationsTrackingImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        this.appAnalyticsProvider = interfaceC83974a;
    }

    public static PushNotificationsTrackingImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a) {
        return new PushNotificationsTrackingImpl_Factory(interfaceC83974a);
    }

    public static PushNotificationsTrackingImpl newInstance(AppAnalytics appAnalytics) {
        return new PushNotificationsTrackingImpl(appAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsTrackingImpl get() {
        return newInstance(this.appAnalyticsProvider.get());
    }
}
