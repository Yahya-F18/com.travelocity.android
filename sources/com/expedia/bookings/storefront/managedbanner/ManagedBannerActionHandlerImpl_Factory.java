package com.expedia.bookings.storefront.managedbanner;

import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ManagedBannerActionHandlerImpl_Factory implements InterfaceC86007c<ManagedBannerActionHandlerImpl> {
    private final InterfaceC83974a<DeepLinkActionHandler> deepLinkActionHandlerProvider;

    public ManagedBannerActionHandlerImpl_Factory(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a) {
        this.deepLinkActionHandlerProvider = interfaceC83974a;
    }

    public static ManagedBannerActionHandlerImpl_Factory create(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a) {
        return new ManagedBannerActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static ManagedBannerActionHandlerImpl newInstance(DeepLinkActionHandler deepLinkActionHandler) {
        return new ManagedBannerActionHandlerImpl(deepLinkActionHandler);
    }

    @Override // xt3.InterfaceC83974a
    public ManagedBannerActionHandlerImpl get() {
        return newInstance(this.deepLinkActionHandlerProvider.get());
    }
}
