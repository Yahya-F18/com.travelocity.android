package com.expedia.profile.communicationpref;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.utils.UrlUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ChannelFormActionHandler_Factory implements InterfaceC86007c<ChannelFormActionHandler> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<UrlUtil> urlUtilProvider;

    public ChannelFormActionHandler_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<UrlUtil> interfaceC83974a2) {
        this.endPointProvider = interfaceC83974a;
        this.urlUtilProvider = interfaceC83974a2;
    }

    public static ChannelFormActionHandler_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<UrlUtil> interfaceC83974a2) {
        return new ChannelFormActionHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ChannelFormActionHandler newInstance(EndpointProviderInterface endpointProviderInterface, UrlUtil urlUtil) {
        return new ChannelFormActionHandler(endpointProviderInterface, urlUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ChannelFormActionHandler get() {
        return newInstance(this.endPointProvider.get(), this.urlUtilProvider.get());
    }
}
