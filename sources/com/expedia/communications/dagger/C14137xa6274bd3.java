package com.expedia.communications.dagger;

import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvidesCommunicationCenterBucketingUtilFactory */
/* loaded from: classes5.dex */
public final class C14137xa6274bd3 implements InterfaceC86007c<CommunicationCenterBucketingUtil> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtilImpl> implProvider;
    private final CommunicationsModule module;

    public C14137xa6274bd3(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterBucketingUtilImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14137xa6274bd3 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterBucketingUtilImpl> interfaceC83974a) {
        return new C14137xa6274bd3(communicationsModule, interfaceC83974a);
    }

    public static CommunicationCenterBucketingUtil providesCommunicationCenterBucketingUtil(CommunicationsModule communicationsModule, CommunicationCenterBucketingUtilImpl communicationCenterBucketingUtilImpl) {
        return (CommunicationCenterBucketingUtil) C86010f.m270122e(communicationsModule.providesCommunicationCenterBucketingUtil(communicationCenterBucketingUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterBucketingUtil get() {
        return providesCommunicationCenterBucketingUtil(this.module, this.implProvider.get());
    }
}
