package com.expedia.communications.dagger;

import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.communications.util.CommunicationCenterConversationActionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideCommunicationCenterConversationActionHandler$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14127xd65b65d2 implements InterfaceC86007c<CommunicationCenterConversationActionHandler> {
    private final InterfaceC83974a<CommunicationCenterConversationActionHandlerImpl> implProvider;
    private final CommunicationsModule module;

    public C14127xd65b65d2(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterConversationActionHandlerImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14127xd65b65d2 create(CommunicationsModule communicationsModule, InterfaceC83974a<CommunicationCenterConversationActionHandlerImpl> interfaceC83974a) {
        return new C14127xd65b65d2(communicationsModule, interfaceC83974a);
    }

    /* renamed from: provideCommunicationCenterConversationActionHandler$communications_release */
    public static CommunicationCenterConversationActionHandler m42909x33ba2642(CommunicationsModule communicationsModule, CommunicationCenterConversationActionHandlerImpl communicationCenterConversationActionHandlerImpl) {
        return (CommunicationCenterConversationActionHandler) C86010f.m270122e(communicationsModule.m42905x33ba2642(communicationCenterConversationActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterConversationActionHandler get() {
        return m42909x33ba2642(this.module, this.implProvider.get());
    }
}
