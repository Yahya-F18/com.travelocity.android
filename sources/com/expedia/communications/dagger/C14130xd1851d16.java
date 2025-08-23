package com.expedia.communications.dagger;

import com.expedia.communications.CommunicationCenterService;
import com.expedia.communications.CommunicationCenterServiceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterService$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14130xd1851d16 implements InterfaceC86007c<CommunicationCenterService> {
    private final InterfaceC83974a<CommunicationCenterServiceImpl> implProvider;
    private final CommunicationsModule module;

    public C14130xd1851d16(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterServiceImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14130xd1851d16 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterServiceImpl> interfaceC83974a) {
        return new C14130xd1851d16(communicationsModule, interfaceC83974a);
    }

    public static CommunicationCenterService provideCommunicationCenterService$communications_release(CommunicationsModule communicationsModule, CommunicationCenterServiceImpl communicationCenterServiceImpl) {
        return (CommunicationCenterService) C86010f.m270122e(communicationsModule.provideCommunicationCenterService$communications_release(communicationCenterServiceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterService get() {
        return provideCommunicationCenterService$communications_release(this.module, this.implProvider.get());
    }
}
