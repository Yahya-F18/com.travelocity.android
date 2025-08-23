package com.expedia.analytics.legacy.carnival;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CarnivalTracking_Factory implements InterfaceC86007c<CarnivalTracking> {
    private final InterfaceC83974a<PushProviderAttributeTracker> pushProviderAttributeTrackerProvider;

    public CarnivalTracking_Factory(InterfaceC83974a<PushProviderAttributeTracker> interfaceC83974a) {
        this.pushProviderAttributeTrackerProvider = interfaceC83974a;
    }

    public static CarnivalTracking_Factory create(InterfaceC83974a<PushProviderAttributeTracker> interfaceC83974a) {
        return new CarnivalTracking_Factory(interfaceC83974a);
    }

    public static CarnivalTracking newInstance(PushProviderAttributeTracker pushProviderAttributeTracker) {
        return new CarnivalTracking(pushProviderAttributeTracker);
    }

    @Override // xt3.InterfaceC83974a
    public CarnivalTracking get() {
        return newInstance(this.pushProviderAttributeTrackerProvider.get());
    }
}
