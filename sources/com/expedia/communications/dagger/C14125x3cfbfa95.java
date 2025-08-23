package com.expedia.communications.dagger;

import com.expedia.communications.util.CommunicationCenterActionHandlerImpl;
import ur1.InterfaceC76256c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterActionHandlerImpl$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14125x3cfbfa95 implements InterfaceC86007c<InterfaceC76256c> {
    private final InterfaceC83974a<CommunicationCenterActionHandlerImpl> implProvider;
    private final CommunicationsModule module;

    public C14125x3cfbfa95(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterActionHandlerImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14125x3cfbfa95 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterActionHandlerImpl> interfaceC83974a) {
        return new C14125x3cfbfa95(communicationsModule, interfaceC83974a);
    }

    /* renamed from: provideCommunicationCenterActionHandlerImpl$communications_release */
    public static InterfaceC76256c m42907xf8c1e0df(CommunicationsModule communicationsModule, CommunicationCenterActionHandlerImpl communicationCenterActionHandlerImpl) {
        return (InterfaceC76256c) C86010f.m270122e(communicationsModule.m42903xf8c1e0df(communicationCenterActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76256c get() {
        return m42907xf8c1e0df(this.module, this.implProvider.get());
    }
}
