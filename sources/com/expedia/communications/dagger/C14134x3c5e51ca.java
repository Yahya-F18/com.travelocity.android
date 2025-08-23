package com.expedia.communications.dagger;

import com.expedia.communications.p109vm.InboxViewModel;
import com.expedia.communications.p109vm.InboxViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideInboxViewModel$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14134x3c5e51ca implements InterfaceC86007c<InboxViewModel> {
    private final InterfaceC83974a<InboxViewModelImpl> implProvider;
    private final CommunicationsModule module;

    public C14134x3c5e51ca(CommunicationsModule communicationsModule, InterfaceC83974a<InboxViewModelImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14134x3c5e51ca create(CommunicationsModule communicationsModule, InterfaceC83974a<InboxViewModelImpl> interfaceC83974a) {
        return new C14134x3c5e51ca(communicationsModule, interfaceC83974a);
    }

    public static InboxViewModel provideInboxViewModel$communications_release(CommunicationsModule communicationsModule, InboxViewModelImpl inboxViewModelImpl) {
        return (InboxViewModel) C86010f.m270122e(communicationsModule.provideInboxViewModel$communications_release(inboxViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InboxViewModel get() {
        return provideInboxViewModel$communications_release(this.module, this.implProvider.get());
    }
}
