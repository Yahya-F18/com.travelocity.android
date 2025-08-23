package com.expedia.communications.dagger;

import com.expedia.communications.util.CommunicationCenterAppContextProvider;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterAppContextSource$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14126x7b72f02a implements InterfaceC86007c<CommunicationCenterAppContextSource> {
    private final InterfaceC83974a<CommunicationCenterAppContextProvider> implProvider;
    private final CommunicationsModule module;

    public C14126x7b72f02a(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterAppContextProvider> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14126x7b72f02a create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterAppContextProvider> interfaceC83974a) {
        return new C14126x7b72f02a(communicationsModule, interfaceC83974a);
    }

    /* renamed from: provideCommunicationCenterAppContextSource$communications_release */
    public static CommunicationCenterAppContextSource m42908x8f37b56(CommunicationsModule communicationsModule, CommunicationCenterAppContextProvider communicationCenterAppContextProvider) {
        return (CommunicationCenterAppContextSource) C86010f.m270122e(communicationsModule.m42904x8f37b56(communicationCenterAppContextProvider));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterAppContextSource get() {
        return m42908x8f37b56(this.module, this.implProvider.get());
    }
}
