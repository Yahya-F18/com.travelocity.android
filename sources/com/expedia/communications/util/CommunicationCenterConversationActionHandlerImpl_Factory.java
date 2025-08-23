package com.expedia.communications.util;

import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterConversationActionHandlerImpl_Factory implements InterfaceC86007c<CommunicationCenterConversationActionHandlerImpl> {
    private final InterfaceC83974a<DeepLinkActionHandler> deeplinkHandlerProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> trackingProvider;

    public CommunicationCenterConversationActionHandlerImpl_Factory(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a2) {
        this.deeplinkHandlerProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
    }

    public static CommunicationCenterConversationActionHandlerImpl_Factory create(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a2) {
        return new CommunicationCenterConversationActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CommunicationCenterConversationActionHandlerImpl newInstance(DeepLinkActionHandler deepLinkActionHandler, CommunicationCenterTracking communicationCenterTracking) {
        return new CommunicationCenterConversationActionHandlerImpl(deepLinkActionHandler, communicationCenterTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterConversationActionHandlerImpl get() {
        return newInstance(this.deeplinkHandlerProvider.get(), this.trackingProvider.get());
    }
}
