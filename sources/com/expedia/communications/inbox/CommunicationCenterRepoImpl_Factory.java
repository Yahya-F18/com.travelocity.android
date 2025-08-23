package com.expedia.communications.inbox;

import com.expedia.communications.CommunicationCenterService;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterRepoImpl_Factory implements InterfaceC86007c<CommunicationCenterRepoImpl> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> communicationCenterTrackingProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<CommunicationCenterService> serviceProvider;

    public CommunicationCenterRepoImpl_Factory(InterfaceC83974a<CommunicationCenterService> interfaceC83974a, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a2, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4) {
        this.serviceProvider = interfaceC83974a;
        this.bucketingUtilProvider = interfaceC83974a2;
        this.communicationCenterTrackingProvider = interfaceC83974a3;
        this.ioScopeProvider = interfaceC83974a4;
    }

    public static CommunicationCenterRepoImpl_Factory create(InterfaceC83974a<CommunicationCenterService> interfaceC83974a, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a2, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4) {
        return new CommunicationCenterRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CommunicationCenterRepoImpl newInstance(CommunicationCenterService communicationCenterService, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, CommunicationCenterTracking communicationCenterTracking, InterfaceC84103o0 interfaceC84103o0) {
        return new CommunicationCenterRepoImpl(communicationCenterService, communicationCenterBucketingUtil, communicationCenterTracking, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterRepoImpl get() {
        return newInstance(this.serviceProvider.get(), this.bucketingUtilProvider.get(), this.communicationCenterTrackingProvider.get(), this.ioScopeProvider.get());
    }
}
