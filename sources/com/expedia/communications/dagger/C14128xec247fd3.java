package com.expedia.communications.dagger;

import com.expedia.communications.inbox.CommunicationCenterRepo;
import com.expedia.communications.inbox.CommunicationCenterRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterRepo$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14128xec247fd3 implements InterfaceC86007c<CommunicationCenterRepo> {
    private final InterfaceC83974a<CommunicationCenterRepoImpl> implProvider;
    private final CommunicationsModule module;

    public C14128xec247fd3(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterRepoImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14128xec247fd3 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterRepoImpl> interfaceC83974a) {
        return new C14128xec247fd3(communicationsModule, interfaceC83974a);
    }

    public static CommunicationCenterRepo provideCommunicationCenterRepo$communications_release(CommunicationsModule communicationsModule, CommunicationCenterRepoImpl communicationCenterRepoImpl) {
        return (CommunicationCenterRepo) C86010f.m270122e(communicationsModule.provideCommunicationCenterRepo$communications_release(communicationCenterRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterRepo get() {
        return provideCommunicationCenterRepo$communications_release(this.module, this.implProvider.get());
    }
}
