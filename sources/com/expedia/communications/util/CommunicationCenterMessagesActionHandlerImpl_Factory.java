package com.expedia.communications.util;

import com.expedia.PaymentsHandler;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.communications.factory.ConversationDetailUrlFactory;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterMessagesActionHandlerImpl_Factory implements InterfaceC86007c<CommunicationCenterMessagesActionHandlerImpl> {
    private final InterfaceC83974a<ConversationDetailUrlFactory> conversationDetailUrlFactoryProvider;
    private final InterfaceC83974a<DeepLinkActionHandler> deeplinkHandlerProvider;
    private final InterfaceC83974a<IntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<PaymentsHandler> paymentsHandlerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;

    public CommunicationCenterMessagesActionHandlerImpl_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<ConversationDetailUrlFactory> interfaceC83974a3, InterfaceC83974a<PaymentsHandler> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<IntentFactory> interfaceC83974a6) {
        this.navUtilsWrapperProvider = interfaceC83974a;
        this.deeplinkHandlerProvider = interfaceC83974a2;
        this.conversationDetailUrlFactoryProvider = interfaceC83974a3;
        this.paymentsHandlerProvider = interfaceC83974a4;
        this.rumTrackableProvider = interfaceC83974a5;
        this.intentFactoryProvider = interfaceC83974a6;
    }

    public static CommunicationCenterMessagesActionHandlerImpl_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a2, InterfaceC83974a<ConversationDetailUrlFactory> interfaceC83974a3, InterfaceC83974a<PaymentsHandler> interfaceC83974a4, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a5, InterfaceC83974a<IntentFactory> interfaceC83974a6) {
        return new CommunicationCenterMessagesActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CommunicationCenterMessagesActionHandlerImpl newInstance(INavUtilsWrapper iNavUtilsWrapper, DeepLinkActionHandler deepLinkActionHandler, ConversationDetailUrlFactory conversationDetailUrlFactory, PaymentsHandler paymentsHandler, InterfaceC72640c0 interfaceC72640c0, IntentFactory intentFactory) {
        return new CommunicationCenterMessagesActionHandlerImpl(iNavUtilsWrapper, deepLinkActionHandler, conversationDetailUrlFactory, paymentsHandler, interfaceC72640c0, intentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterMessagesActionHandlerImpl get() {
        return newInstance(this.navUtilsWrapperProvider.get(), this.deeplinkHandlerProvider.get(), this.conversationDetailUrlFactoryProvider.get(), this.paymentsHandlerProvider.get(), this.rumTrackableProvider.get(), this.intentFactoryProvider.get());
    }
}
