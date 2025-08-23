package com.expedia.bookings.p076di;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BexUrlModule_ProvidesHotelShortlyUrlFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public BexUrlModule_ProvidesHotelShortlyUrlFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static BexUrlModule_ProvidesHotelShortlyUrlFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new BexUrlModule_ProvidesHotelShortlyUrlFactory(interfaceC83974a);
    }

    public static String providesHotelShortlyUrl(EndpointProviderInterface endpointProviderInterface) {
        return (String) C86010f.m270122e(BexUrlModule.INSTANCE.providesHotelShortlyUrl(endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesHotelShortlyUrl(this.endpointProvider.get());
    }
}
