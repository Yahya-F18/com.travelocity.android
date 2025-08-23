package com.expedia.communications.dagger;

import com.expedia.communications.CommunicationCenterResponseConverter;
import com.expedia.communications.CommunicationCenterResponseConverterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterResponseConverter$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14129x227f1740 implements InterfaceC86007c<CommunicationCenterResponseConverter> {
    private final InterfaceC83974a<CommunicationCenterResponseConverterImpl> implProvider;
    private final CommunicationsModule module;

    public C14129x227f1740(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterResponseConverterImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14129x227f1740 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterResponseConverterImpl> interfaceC83974a) {
        return new C14129x227f1740(communicationsModule, interfaceC83974a);
    }

    /* renamed from: provideCommunicationCenterResponseConverter$communications_release */
    public static CommunicationCenterResponseConverter m42910xb78cde94(CommunicationsModule communicationsModule, CommunicationCenterResponseConverterImpl communicationCenterResponseConverterImpl) {
        return (CommunicationCenterResponseConverter) C86010f.m270122e(communicationsModule.m42906xb78cde94(communicationCenterResponseConverterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterResponseConverter get() {
        return m42910xb78cde94(this.module, this.implProvider.get());
    }
}
