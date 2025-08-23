package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.utils.LobNavigationHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GlobalNavActionHandlerImpl_Factory implements InterfaceC86007c<GlobalNavActionHandlerImpl> {
    private final InterfaceC83974a<LobNavigationHelper> lobNavigationHelperProvider;

    public GlobalNavActionHandlerImpl_Factory(InterfaceC83974a<LobNavigationHelper> interfaceC83974a) {
        this.lobNavigationHelperProvider = interfaceC83974a;
    }

    public static GlobalNavActionHandlerImpl_Factory create(InterfaceC83974a<LobNavigationHelper> interfaceC83974a) {
        return new GlobalNavActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static GlobalNavActionHandlerImpl newInstance(LobNavigationHelper lobNavigationHelper) {
        return new GlobalNavActionHandlerImpl(lobNavigationHelper);
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavActionHandlerImpl get() {
        return newInstance(this.lobNavigationHelperProvider.get());
    }
}
