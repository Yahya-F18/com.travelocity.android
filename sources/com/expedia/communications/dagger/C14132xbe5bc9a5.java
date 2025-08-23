package com.expedia.communications.dagger;

import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import com.expedia.communications.p109vm.CommunicationCenterViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterViewModel$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14132xbe5bc9a5 implements InterfaceC86007c<CommunicationCenterViewModel> {
    private final InterfaceC83974a<CommunicationCenterViewModelImpl> implProvider;
    private final CommunicationsModule module;

    public C14132xbe5bc9a5(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterViewModelImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14132xbe5bc9a5 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterViewModelImpl> interfaceC83974a) {
        return new C14132xbe5bc9a5(communicationsModule, interfaceC83974a);
    }

    public static CommunicationCenterViewModel provideCommunicationCenterViewModel$communications_release(CommunicationsModule communicationsModule, CommunicationCenterViewModelImpl communicationCenterViewModelImpl) {
        return (CommunicationCenterViewModel) C86010f.m270122e(communicationsModule.provideCommunicationCenterViewModel$communications_release(communicationCenterViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterViewModel get() {
        return provideCommunicationCenterViewModel$communications_release(this.module, this.implProvider.get());
    }
}
