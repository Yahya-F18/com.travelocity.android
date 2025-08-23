package com.expedia.productdetails.presentation.toolbar;

import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SocialShareToolbarActionViewModel_Factory implements InterfaceC86007c<SocialShareToolbarActionViewModel> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;

    public SocialShareToolbarActionViewModel_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        this.endpointProvider = interfaceC83974a;
    }

    public static SocialShareToolbarActionViewModel_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a) {
        return new SocialShareToolbarActionViewModel_Factory(interfaceC83974a);
    }

    public static SocialShareToolbarActionViewModel newInstance(EndpointProviderInterface endpointProviderInterface) {
        return new SocialShareToolbarActionViewModel(endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public SocialShareToolbarActionViewModel get() {
        return newInstance(this.endpointProvider.get());
    }
}
