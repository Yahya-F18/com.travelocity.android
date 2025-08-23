package com.expedia.analytics.dagger;

import com.expedia.analytics.tracking.PushNotificationsTracking;
import com.expedia.analytics.tracking.PushNotificationsTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsModule_ProvidesPushNotificationsTrackingFactory implements InterfaceC86007c<PushNotificationsTracking> {
    private final InterfaceC83974a<PushNotificationsTrackingImpl> implProvider;
    private final AnalyticsModule module;

    public AnalyticsModule_ProvidesPushNotificationsTrackingFactory(AnalyticsModule analyticsModule, InterfaceC83974a<PushNotificationsTrackingImpl> interfaceC83974a) {
        this.module = analyticsModule;
        this.implProvider = interfaceC83974a;
    }

    public static AnalyticsModule_ProvidesPushNotificationsTrackingFactory create(AnalyticsModule analyticsModule, InterfaceC83974a<PushNotificationsTrackingImpl> interfaceC83974a) {
        return new AnalyticsModule_ProvidesPushNotificationsTrackingFactory(analyticsModule, interfaceC83974a);
    }

    public static PushNotificationsTracking providesPushNotificationsTracking(AnalyticsModule analyticsModule, PushNotificationsTrackingImpl pushNotificationsTrackingImpl) {
        return (PushNotificationsTracking) C86010f.m270122e(analyticsModule.providesPushNotificationsTracking(pushNotificationsTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PushNotificationsTracking get() {
        return providesPushNotificationsTracking(this.module, this.implProvider.get());
    }
}
