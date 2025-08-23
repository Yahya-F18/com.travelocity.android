package com.expedia.communications.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterTrackingImpl_Factory implements InterfaceC86007c<CommunicationCenterTrackingImpl> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;

    public CommunicationCenterTrackingImpl_Factory(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a2) {
        this.appAnalyticsProvider = interfaceC83974a;
        this.bucketingUtilProvider = interfaceC83974a2;
    }

    public static CommunicationCenterTrackingImpl_Factory create(InterfaceC83974a<AppAnalytics> interfaceC83974a, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a2) {
        return new CommunicationCenterTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CommunicationCenterTrackingImpl newInstance(AppAnalytics appAnalytics, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new CommunicationCenterTrackingImpl(appAnalytics, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterTrackingImpl get() {
        return newInstance(this.appAnalyticsProvider.get(), this.bucketingUtilProvider.get());
    }
}
