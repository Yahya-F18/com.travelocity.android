package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.carnival.PushProviderAttributeTracker;
import com.expedia.analytics.legacy.carnival.PushProviderAttributeTrackerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.NotificationModule_ProvidePushProviderAttributeTracker$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10993x2e259dd9 implements InterfaceC86007c<PushProviderAttributeTracker> {
    private final InterfaceC83974a<PushProviderAttributeTrackerImpl> implProvider;
    private final NotificationModule module;

    public C10993x2e259dd9(NotificationModule notificationModule, InterfaceC83974a<PushProviderAttributeTrackerImpl> interfaceC83974a) {
        this.module = notificationModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10993x2e259dd9 create(NotificationModule notificationModule, InterfaceC83974a<PushProviderAttributeTrackerImpl> interfaceC83974a) {
        return new C10993x2e259dd9(notificationModule, interfaceC83974a);
    }

    public static PushProviderAttributeTracker providePushProviderAttributeTracker$project_travelocityRelease(NotificationModule notificationModule, PushProviderAttributeTrackerImpl pushProviderAttributeTrackerImpl) {
        return (PushProviderAttributeTracker) C86010f.m270122e(notificationModule.providePushProviderAttributeTracker$project_travelocityRelease(pushProviderAttributeTrackerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PushProviderAttributeTracker get() {
        return providePushProviderAttributeTracker$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
