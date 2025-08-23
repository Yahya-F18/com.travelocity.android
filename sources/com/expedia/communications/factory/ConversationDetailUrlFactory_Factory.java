package com.expedia.communications.factory;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ConversationDetailUrlFactory_Factory implements InterfaceC86007c<ConversationDetailUrlFactory> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public ConversationDetailUrlFactory_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static ConversationDetailUrlFactory_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new ConversationDetailUrlFactory_Factory(interfaceC83974a);
    }

    public static ConversationDetailUrlFactory newInstance(EndpointProviderInterface endpointProviderInterface) {
        return new ConversationDetailUrlFactory(endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public ConversationDetailUrlFactory get() {
        return newInstance(this.endpointProvider.get());
    }
}
