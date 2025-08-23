package com.expedia.communications;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterServiceImpl_Factory implements InterfaceC86007c<CommunicationCenterServiceImpl> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;

    public CommunicationCenterServiceImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<C43325c> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.bucketingUtilProvider = interfaceC83974a3;
    }

    public static CommunicationCenterServiceImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<C43325c> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3) {
        return new CommunicationCenterServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CommunicationCenterServiceImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, C43325c c43325c, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new CommunicationCenterServiceImpl(bexApiContextInputProvider, c43325c, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterServiceImpl get() {
        return newInstance(this.contextProvider.get(), this.clientProvider.get(), this.bucketingUtilProvider.get());
    }
}
